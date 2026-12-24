# Agent Instructions

## Entry Points

- README.md — project purpose and entry point
- CONTRIBUTING.md — contribution protocol
- docs/repository-engineering.md — conventions, verification, and consumption
- docs/adr/ — adopted design decisions
- .github/ISSUE_TEMPLATE/ — bounded task definition
- .github/pull_request_template.md — change submission
- mise.toml — development environment
- justfile — standard operations

## Execution

- Inspect the current repository state before making changes.
- Use the declared toolchain and existing project commands.
- Prefer existing files and local patches over new abstractions.
- Preserve unrelated changes.
- Do not introduce dependencies, artifact types, or automation
  without a concrete reason.

## Scope

- Treat the assigned task as the change boundary.
- Do not silently expand the task.
- Request clarification when requirements or boundaries conflict.

## Verification

- Run `mise exec -- just doctor` and `mise exec -- just check`.
- Report actual results, including skipped or failed checks.
- Do not claim verification that was not performed.

## Submission

Report:

- What changed.
- Why it changed.
- What was verified.
- What remains unresolved.

Follow CONTRIBUTING.md for the governed-development protocol, commit
and PR conventions.
Do not push, merge, or release without authorization.
