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
mise exec -- just test
mise exec -- just run
mise exec -- just repl
```

The toolchain is declared in `mise.toml`. `just check` validates `justfile`
formatting, lints GitHub Actions and runs the Clojure tests. `just test` runs
the tests alone, `just run` executes the minimal entry point, and `just repl`
starts a Clojure REPL with the project paths.

Non-interactive REPL smoke check:

```sh
printf "(require '[cinnabar.core :as c])\n(println (c/describe))\n" | mise exec -- clojure -M
```

A fresh checkout needs network access on first use to download the declared
tools and Clojure dependencies.

## Collaboration

See [CONTRIBUTING.md](CONTRIBUTING.md) for the canonical TX contract and PR
adoption workflow, and [repository engineering](docs/repository-engineering.md)
for development-mode status, tooling, verification and labels. Significant
adopted decisions live in [docs/adr](docs/adr/).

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
