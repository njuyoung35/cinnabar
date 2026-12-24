# Agent Instructions

## Entry Points

- README.md — project purpose, current state and entry point
- docs/milestones.md — capability roadmap; not an implementation contract
- CONTRIBUTING.md — contribution protocol
- docs/repository-engineering.md — verification, tooling, labels and governance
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

## TX Convention

- A GitHub Issue #n is TX-n. The Issue is the canonical execution contract:
  intent, scope, constraints, acceptance criteria and references.
- TX numbers are Issue numbers. They need not be contiguous; gaps are valid.
  Pull Request numbers are not TX identifiers.
- Issues may be authored by the maintainer or with ChatGPT. DSH and other
  executors implement and verify within the agreed scope.
- Follow the submission path stated in the Issue. Do not create a PR, push,
  merge, close an Issue or release without explicit maintainer authorization.
- There is no separate TX counter and no mandatory `docs/tx/` journal. Add a
  durable standalone contract only when the Issue/PR trace cannot capture the
  required work.

## Verification

- Run `mise exec -- just doctor` and `mise exec -- just check`.
- `mise exec -- just test`, `just run` and `just repl` are available for
  narrower checks.
- Report actual outcomes, skips and limitations.
- Do not claim tests passed without executing them.

## Submission

- Describe what changed, why, verification, deviations/blockers and open
  questions in the PR or execution report.
- Use Issues and PRs as the primary TX/change trace; `docs/tx/` is optional.
- Record significant adopted decisions in `docs/adr/`.
- Do not push, merge, close an Issue or release without authorization.
