# Contributing

## Principles

- Keep changes small, coherent, and reviewable.
- Prefer established tools and conventions.
- Separate proposals, implementation, verification, and adoption.
- Preserve the project's adopted contracts and decisions.
- Apply the same contribution rules to humans and AI agents.

## Development Modes

### Bootstrap

During initial repository setup, maintainers may make direct
changes and commits.

The contribution protocol does not need to govern its own
initial construction.

### Governed Development

Governed development is active in repo-base as of 2026-12-24,
approved by the maintainer in Issue #3. Activation requires explicit
maintainer approval recorded in docs/repository-engineering.md. A
generated repository starts in bootstrap mode.

The governed development protocol:

1. Define a bounded task in a GitHub Issue.
2. Work in an independent branch or worktree.
3. Keep changes within the agreed scope.
4. Run applicable verification.
5. Submit a Pull Request linked to the Issue.
6. Address review feedback.
7. Merge only after the required approval.

## Scope Changes

When a task requires changes outside its agreed scope,
stop and request clarification or propose a separate task.

## Decisions

Record significant adopted decisions in docs/adr/.

Exploratory discussions and ordinary implementation choices
do not require an ADR.

## Consumer Feedback

Consumer projects using a repo-base snapshot may propose improvements
through the same Issue and Pull Request protocol in repo-base. Include
the source repository, the exact snapshot revision, the affected
component, and the observed behavior. Feedback is a proposal, not an
automatic synchronization request.

## Commits

Use coherent commits with descriptive messages.

Conventional Commits are preferred:

- feat:
- fix:
- refactor:
- docs:
- test:
- build:
- ci:
- chore:

## Verification

Use the operations exposed by justfile. `mise exec -- just doctor`
checks the declared development toolchain; `mise exec -- just check`
runs the current repository checks. See docs/repository-engineering.md
for current coverage and limitations.

Report failures and limitations explicitly.

## Adoption

A submitted change is a proposal, not an adopted decision.
Final adoption follows the project's approval policy.
