# Contributing

## Principles

- Keep changes small, coherent and reviewable.
- Prefer established tools and conventions.
- Separate exploratory proposals, implementation, verification and adoption.
- Follow the same protocol for human and agent contributors.

## Development Modes

### Bootstrap

Cinnabar is currently in bootstrap mode. The maintainer may make direct
changes during initial setup. This does not activate governed development
automatically.

### Governed Development

When the maintainer explicitly activates governed development, record that
decision in `docs/repository-engineering.md`. Thereafter:

1. Define a bounded task in a GitHub Issue.
2. Work in an independent branch or worktree.
3. Implement within scope and run applicable verification.
4. Submit a PR linked to the Issue, with actual results.
5. Address review; merge only after maintainer approval.

## Lightweight TX Trace

A GitHub Issue may serve as the task contract: intent, scope, constraints,
acceptance criteria and references. The corresponding PR records implementation,
verification, deviations and review. A separate `docs/tx/` file is not required
for each task. Create a durable standalone contract only for substantial,
offline, cross-repository or externally consumed work that needs one.

## Decisions

Record significant **adopted** decisions in `docs/adr/`. Discussion and
routine implementation choices need no ADR.

## Consumer Feedback

Report generalizable repo-base behavior upstream with the source repository,
template snapshot revision, affected component and observed outcome. Changes
are proposals, not automatic synchronizations.

## Commits

Prefer Conventional Commits: `feat:`, `fix:`, `refactor:`, `docs:`,
`test:`, `build:`, `ci:`, `chore:`.

## Verification

Use `mise exec -- just doctor` for toolchain checks and
`mise exec -- just check` for repository validation and project tests.
Report failures and skipped checks accurately.

## Adoption

A proposed change is not an adopted decision. Maintainers own final approval.
