# Cinnabar

Cinnabar is a research-oriented **design-data workbench**. It treats design
systems as sources of inspectable facts, transformations, relationships and
experiments—not as UI libraries that must be adopted wholesale.

Initial interests include token extraction, vocabulary and identity,
context-dependent interpretation, color computation, provenance,
interactive inspectors and compositional design.

## Current State

**M0 — Executable Foundation.** The first implementation is intentionally
a minimal Clojure/JVM project. It is not yet a GUI, design-token database,
or QuickSilver integration.

See [milestones](docs/milestones.md) for the evolving research trajectory.

## Getting Started

Requires [mise](https://mise.jdx.dev/) and Git.

```sh
mise install
mise exec -- just doctor
mise exec -- just check
mise exec -- just run
```

The toolchain is declared in `mise.toml`. `just check` performs formatting
validation for `justfile`, GitHub Actions linting and Clojure tests.

## Collaboration

- GitHub Issues hold scoped questions, experiments and implementation tasks.
- GitHub PRs hold proposed changes, verification results and review.
- Accepted decisions of lasting importance live in `docs/adr/`.
- A separate `docs/tx/` journal is **not** mandatory when Issue/PR history
  already establishes a sufficient audit trail.
- Maintainers approve adoption; agents do not push, merge or release without
  authorization.

See [CONTRIBUTING.md](CONTRIBUTING.md) and
[repository engineering](docs/repository-engineering.md).

## Prior Research

A separate prototype has extracted and normalized substantial subsets of
Primer, Carbon and Radix design tokens into EDN with provenance. That
prototype is **not yet part of this repository**. M1 will decide how to
integrate and verify it.

## Project Boundaries

- Cinnabar owns its design-data experiments.
- QuickSilver is a potential future consumer, not a dependency.
- repo-base supplies a reusable repository foundation.
- bedrock may provision personal host environments but is not required here.
