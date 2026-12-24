# Agent Instructions

## Entry Points

- README.md — project purpose, current state and entry point
- docs/milestones.md — capability roadmap and TX adoption status; not an implementation contract
- CONTRIBUTING.md — canonical TX contract and PR adoption workflow
- docs/repository-engineering.md — development-mode record, verification, tooling and labels
- docs/adr/ — significant adopted decisions
- .github/ISSUE_TEMPLATE/ — bounded tasks and experiments
- .github/pull_request_template.md — adoption request evidence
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

## TX Workflow

- The canonical TX contract, PR adoption workflow and merge authority are in
  `CONTRIBUTING.md`. Follow that protocol for every assigned Issue.
- Agent-specific constraints: do not merge, push directly to `main`,
  force-push, close Issues, release or start M1 without explicit maintainer
  authorization.

## Verification

- Run `mise exec -- just doctor` and `mise exec -- just check`.
- `mise exec -- just test`, `just run` and `just repl` are available for
  narrower checks.
- Report actual outcomes, skips and limitations.
- Do not claim tests passed without executing them.

## Submission

- Report actual changes, verification, deviations/blockers and open questions
  in the Execution Report and PR.
- Use Issues and PRs as the primary TX/change trace; `docs/tx/` is optional.
- Record significant adopted decisions in `docs/adr/`.
