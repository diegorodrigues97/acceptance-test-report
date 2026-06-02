package br.com.diegorsilva.acceptancetestreport.dto;

import lombok.Builder;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

import static org.junit.platform.engine.TestExecutionResult.Status;

@Data
@Builder
public class TestResultDTO {
    private String className;
    private String displayName;
    private Status status;
    private Set<String> junitTags = new HashSet<>();
}
