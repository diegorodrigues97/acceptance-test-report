# Acceptance Test Report

A Java/Spring library for generating acceptance test documentation based on JUnit test executions.

## Overview

This library provides an easy way to automatically generate documentation from your unit and integration tests. It works by intercepting the execution of JUnit test cases. If a test is annotated with `@AcceptanceTest`, the library captures its metadata (such as execution status, description, and more) to generate comprehensive documentation later.

The generated documentation consists of Markdown files, which are automatically saved into a `/docs` directory created at the root of the application using this library.

## Features (Work in Progress)

- **JUnit Integration**: Seamlessly intercepts test executions to gather results.
- **Custom Annotation**: Uses the `@AcceptanceTest` annotation to mark which specific test cases should be included in the final documentation.
- **Markdown Generation**: Outputs the captured test information as Markdown files in the `/docs` directory (file structure and hierarchy are currently being defined).

## How it works

1. Add the `@AcceptanceTest` annotation to your relevant test methods.
2. Run your JUnit tests as you normally would.
3. The library intercepts the test execution and collects data for all annotated tests.
4. Markdown files containing the acceptance test report will be generated in the `/docs` directory.

*(More details on installation, configuration, and usage will be added as the library development progresses.)*

## Current Status

This project is currently under active development. The hierarchical structure of the generated Markdown files and additional features are still being designed and implemented.
