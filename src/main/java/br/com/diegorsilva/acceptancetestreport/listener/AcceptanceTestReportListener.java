package br.com.diegorsilva.acceptancetestreport.listener;

import br.com.diegorsilva.acceptancetestreport.annotation.AcceptanceTest;
import br.com.diegorsilva.acceptancetestreport.dto.TestResultDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.support.descriptor.MethodSource;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.platform.engine.TestExecutionResult.Status;

public class AcceptanceTestReportListener implements TestExecutionListener {

    private final Set<TestResultDTO> acceptanceReportData = new HashSet<>();

    @Override
    public void executionFinished(TestIdentifier testIdentifier, TestExecutionResult testExecutionResult) {
        if (testIdentifier.isTest() && testIdentifier.getSource().isPresent()
                && testIdentifier.getSource().get() instanceof MethodSource) {

            MethodSource methodSource = (MethodSource) testIdentifier.getSource().get();

            try {
                Class<?> testClass = Class.forName(methodSource.getClassName());
                Method method = Arrays.stream(testClass.getDeclaredMethods())
                        .filter(m -> m.getName().equals(methodSource.getMethodName()))
                        .findFirst()
                        .orElse(null);

                if (method == null) {
                    return;
                }

                if(method.isAnnotationPresent(AcceptanceTest.class)
                        || testClass.isAnnotationPresent(AcceptanceTest.class)) {

                    String displayName = method.isAnnotationPresent(AcceptanceTest.class)
                            ? method.getAnnotation(DisplayName.class).value()
                            : method.getName();

                    Status status = testExecutionResult.getStatus();

                    Set<String> junitTags = this.extractJunitTags(method, testClass);

                    this.acceptanceReportData.add(TestResultDTO.builder()
                            .className(testClass.getName())
                            .displayName(displayName)
                            .status(status)
                            .junitTags(junitTags)
                            .build());
                }

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }

        }
    }

    @Override
    public void testPlanExecutionFinished(TestPlan testPlan) {
        if (this.acceptanceReportData.isEmpty()) {
            return;
        }
    }

    private Set<String> extractJunitTags(Method method, Class<?> testClass) {
        Set<String> junitTags = new HashSet<>();

        if (method.isAnnotationPresent(Tag.class)) {
            junitTags.add(method.getAnnotation(Tag.class).value());
        }

        if (method.isAnnotationPresent(Tags.class)) {
            Arrays.asList(method.getAnnotation(Tags.class).value()).forEach(tag -> junitTags.add(tag.value()));
        }

        if (testClass.isAnnotationPresent(Tag.class)) {
            junitTags.add(testClass.getAnnotation(Tag.class).value());
        }

        if (testClass.isAnnotationPresent(Tags.class)) {
            Arrays.asList(testClass.getAnnotation(Tags.class).value()).forEach(tag -> junitTags.add(tag.value()));
        }

        return junitTags;
    }
}
