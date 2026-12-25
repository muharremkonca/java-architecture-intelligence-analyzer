# Java Architecture Intelligence Analyzer

A deterministic Java code intelligence tool that analyzes source code and turns its structure into architecture-level information.

The project starts with **JavaParser-based static analysis**. It aims to build a reliable, evidence-backed representation of a Java codebase before adding optional AI capabilities. The goal is to help developers and architecture teams understand dependencies, identify structural risks, and provide AI agents with useful project context.

> The project is under active development. The initial milestones focus on a small, testable analysis core.

## Why this project?

Understanding a mature Java application is often harder than understanding an individual class. Important architectural knowledge is distributed across packages, imports, interfaces, implementations, and dependencies.

This project explores a practical pipeline:

1. Parse Java source code.
2. Extract structural information.
3. Resolve relationships between project types.
4. Build dependency and package graphs.
5. Evaluate configurable architecture rules.
6. Export structured, traceable architecture context.
7. Optionally make that context available to AI workflows.

The analyzer is intended to complement—not replace—build tools, tests, code review, and human architectural decisions.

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
          +---------+---------+
          |         |         |
          v         v         v
       Resolver   Dependency  Metrics
                    graph
          |         |         |
          +---------+---------+
                    |
                    v
             Rule evaluation
                    |
                    v
              Report model
                    |
          +---------+----------+
          |                    |
          v                    v
      JSON reports       AI-ready context
                              |
                         Spring AI
                         (optional)
```

## Planned capabilities

- **Source discovery and parsing** — discover Java files and extract packages, imports, classes, interfaces, enums, records, annotations, methods, and source locations.
- **Symbol resolution** — distinguish project-owned types from JDK and external dependencies.
- **Dependency analysis** — build type-level and package-level dependency graphs.
- **Architecture rules** — detect cyclic dependencies, unwanted coupling, and configurable layer violations.
- **Metrics and reports** — export machine-readable JSON and visual Graphviz representations.
- **AI-ready context** — provide grounded architecture information to AI assistants and agents, with evidence pointing back to source locations.
- **Optional AI integration** — explore Spring AI without making the deterministic analysis core depend on an LLM.

## Technology

- Java 25
- Maven
- JavaParser
- Jackson
- JUnit 5
- Spring AI (planned optional integration)

Exact dependency versions and implementation details will evolve as the project is built and validated.

## Getting started

Prerequisites:

- JDK 25
- Maven 3.9+

Build and run tests:

```bash
mvn clean test
```

The command-line interface and sample analysis project will be added in the initial implementation milestones.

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

Early-stage project. Features are introduced incrementally; consult the roadmap and repository history for implementation progress.

## License

License information will be added when the project license is selected.
