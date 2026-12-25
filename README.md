# Java Architecture Intelligence Analyzer

A deterministic Java code intelligence tool that analyzes source code and turns its structure into architecture-level information.

The project starts with **JavaParser-based static analysis**. It builds a reliable, evidence-backed representation of a Java codebase before adding optional AI capabilities. The goal is to help developers and architecture teams understand dependencies, identify structural risks, and provide AI agents with useful project context.

> The project is under active development. The first milestone provides source discovery, AST parsing, a compact analysis model, and JSON output.

## Why this project?

Understanding a mature Java application is often harder than understanding an individual class. Architectural knowledge is distributed across packages, imports, interfaces, implementations, and dependencies.

The analyzer is being developed as a practical pipeline:

1. Parse Java source code.
2. Extract structural information.
3. Resolve relationships between project types.
4. Build dependency and package graphs.
5. Evaluate configurable architecture rules.
6. Export structured, traceable architecture context.
7. Optionally make that context available to AI workflows.

## Architecture

```text
Java source code
      |
      v
  JavaParser
      |
      v
Source analysis model
      |
      +----------> Dependency graph
      |
      +----------> Architecture rules
      |
      v
 Report model
      |
      +----------> JSON / Graphviz
      |
      +----------> AI-ready context (optional Spring AI)
```

## Current capabilities

- Recursively discovers Java source files.
- Parses source using JavaParser.
- Extracts top-level classes, interfaces, enums, annotations, and records.
- Captures package names, imports, method signatures, file paths, and declaration line numbers.
- Produces a structured project analysis model.
- Exports the analysis as formatted JSON through a command-line entry point.
- Includes tests for source discovery, type extraction, empty directories, and invalid input.

## Technology

- Java 25
- Maven
- JavaParser
- Jackson
- JUnit 5
- Spring AI (planned as an optional integration)

## Getting started

Prerequisites:

- JDK 25
- Maven 3.9+

Run tests:

```bash
mvn clean test
```

Build the project:

```bash
mvn clean package
```

Run the CLI with Maven's dependency classpath available:

```bash
mvn exec:java -Dexec.mainClass=io.github.muharremkonca.analyzer.cli.AnalyzerApplication -Dexec.args="/path/to/java-sources"
```

The command prints a JSON document containing the source root, source-file count, parsed-type count, and extracted type details.

## Roadmap

| Milestone | Scope |
| --- | --- |
| 0.1 | Maven foundation, source discovery, AST parsing, analysis model, JSON output |
| 0.2 | Symbol resolution and type/package dependency graphs |
| 0.3 | Architecture rules, cycle detection, and coupling metrics |
| 0.4 | Graphviz export and a representative enterprise sample |
| 0.5 | Evidence-backed AI context and optional Spring AI integration |

## Design principles

- **Deterministic first:** core analysis must work without an LLM.
- **Evidence over assumptions:** findings should be traceable to source files and locations.
- **Incremental adoption:** analyze a source tree without requiring a major build or runtime change.
- **Separation of concerns:** parsing, resolution, graph construction, rules, reporting, and AI integration remain separate components.
- **Testable by design:** each milestone adds focused tests and keeps the project buildable.

## Intended use cases

- Exploring unfamiliar or legacy Java applications.
- Understanding package and module dependencies before modernization.
- Identifying dependency cycles and architecture rule violations.
- Preparing a codebase for modularization or service extraction.
- Supplying AI coding agents with structured, source-grounded architecture context.

## Status

Milestone 0.1 implementation is committed. The next milestone focuses on symbol resolution and dependency graph construction.

## License

License information will be added when the project license is selected.
