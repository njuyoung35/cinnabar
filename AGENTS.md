# Agent Instructions

## Entry Points

- README.md — project purpose, current state and entry point
- docs/milestones.md — capability roadmap; not an implementation contract
- CONTRIBUTING.md — contribution protocol
- docs/repository-engineering.md — verification, tooling and governance
- docs/adr/ — significant adopted decisions
- .github/ISSUE_TEMPLATE/ — bounded tasks and experiments
- .github/pull_request_template.md — proposed change evidence
- mise.toml — declared toolchain
- justfile — standard operations

## Execution

- Inspect the current repository state before making changes.
- Work within the assigned Issue or explicitly bounded task.
- Use declared tools and existing commands.
- Prefer small executable experiments over speculative architecture.
- Preserve unrelated changes and actual source provenance.
- Do not introduce dependencies, artifact types or automation without reason.

## Scope

- Keep work limited to the agreed Issue/PR scope.
- Questions and research results may remain unresolved without forcing code.
- Formalize relationships progressively; do not mistake analogy for a verified
  relation or assume a canonical ontology.

## Verification

- Run `mise exec -- just doctor` and `mise exec -- just check`.
- Report actual outcomes, skips and limitations.
- Do not claim tests passed without executing them.

## Submission

- Describe what changed, why, verification and open questions in the PR.
- Use Issues and PRs as the primary TX/change trace; `docs/tx/` is optional.
- Record significant adopted decisions in `docs/adr/`.
- Do not push, merge or release without authorization.
