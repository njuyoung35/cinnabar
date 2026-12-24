# Contributing

## Principles

- Keep changes small, coherent and reviewable.
- Prefer established tools and conventions.
- Separate exploratory proposals, implementation, verification and adoption.
- Follow the same protocol for human and agent contributors.

## Development Modes

### Bootstrap

Cinnabar has not recorded activation of governed development; bootstrap
authority remains with the maintainer. The maintainer may make direct changes
during initial setup. Bootstrap does not by itself activate governed
development.

### Governed Development

When the maintainer explicitly activates governed development, record that
decision in `docs/repository-engineering.md`. Thereafter:

1. Define a bounded task in a GitHub Issue.
2. Work in an independent branch or worktree.
3. Implement within scope and run applicable verification.
4. Submit the result through the path the maintainer specified, normally a PR
   linked to the Issue, with actual results.
5. Address review; merge only after maintainer approval.

## Issue-based TX Convention

- A GitHub Issue #n is TX-n. The Issue is the canonical task contract: intent,
  scope, constraints, acceptance criteria and references.
- TX numbers are Issue numbers. They need not be contiguous; gaps are valid.
  Pull Request numbers are not TX identifiers.
- ChatGPT may author Issues; the maintainer may edit or direct them. DSH and
  other executors implement and verify within the agreed scope and report
  evidence against the Issue.
- The Issue states the submission path. DSH does not create a PR, push, merge
  or close the Issue unless the maintainer explicitly directs it.
- There is no separate TX counter and no mandatory `docs/tx/` journal. When a
  PR is used, it records implementation, verification, deviations and review.
  Use a durable standalone contract only for substantial, offline,
  cross-repository or externally consumed work that Issue/PR history cannot
  capture.

## Decisions

Record significant **adopted** decisions in `docs/adr/`. Discussion and
routine implementation choices need no ADR.

## Consumer Feedback

Report generalizable repo-base behavior upstream with the source repository,
template snapshot revision, affected component and observed outcome. Changes
are proposals, not automatic synchronizations.

## Commits

Prefer Conventional Commits: `feat:`, `fix:`, `refactor:`, `docs:`,
`test:`, `build:`, `ci:`, `chore:`. Reference the TX/Issue where applicable,
for example `feat: ... (TX-3)`.

## Verification

Use `mise exec -- just doctor` for toolchain checks and
`mise exec -- just check` for repository validation and project tests.
`mise exec -- just test`, `just run` and `just repl` are available for
narrower checks. Report failures and skipped checks accurately.

## Adoption

A proposed change is not an adopted decision. Maintainers own final approval.
