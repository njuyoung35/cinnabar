# Contributing

## Principles

- Keep changes small, coherent and reviewable.
- Prefer established tools and conventions.
- Separate exploratory proposals, implementation, verification and adoption.
- Follow the same protocol for human and agent contributors.

## Canonical Locations

- TX contracts and PR adoption workflow: this file.
- Development-mode status, tooling, verification and labels:
  [docs/repository-engineering.md](docs/repository-engineering.md).
- Agent-specific instructions: [AGENTS.md](AGENTS.md).
- Roadmap and TX adoption status: [docs/milestones.md](docs/milestones.md).
- PR body shape: [.github/pull_request_template.md](.github/pull_request_template.md).
- Operational commands: [README.md](README.md) and [justfile](justfile).

## TX Contracts

- A GitHub Issue #n is TX-n. The Issue is the canonical execution contract:
  intent, scope, constraints, acceptance criteria and references.
- TX numbers are Issue numbers. They need not be contiguous; gaps are valid.
  Pull Request numbers are not TX identifiers.
- A PR is an adoption request, not a separate TX. There is no separate TX
  counter and no mandatory `docs/tx/` journal. Add a durable standalone contract
  only when the Issue/PR trace cannot capture the required work.
- ChatGPT may author Issues; the maintainer may edit or direct them.
- DSH and other executors implement and verify within the agreed scope.
- A TX that depends on another TX starts from `main` after the prerequisite PR
  is merged; do not build on an unmerged TX branch.

## PR Adoption Workflow

1. Read the Issue and its latest comments; the Issue is the contract.
2. Work on a TX-specific branch from `main`, for example
   `tx/tx-n-<short-slug>`.
3. Implement within scope and run applicable verification.
4. Commit using Conventional Commits, reference the TX, and push the TX branch.
5. Post an Execution Report as a comment on the Issue: what changed, why,
   verification evidence, deviations, blockers and remaining decisions.
6. Open a PR against `main` that references the canonical Issue and execution
   report, summarizes the changes and verification, and avoids duplicating the
   full contract. Reuse the existing PR on retries.

## Roles and Authority

- ChatGPT reviews proposed changes; the human maintainer alone authorizes and
  performs the merge.
- DSH does not merge, push directly to `main`, force-push, use automated merge,
  release or close Issues.
- A human merge may close a linked Issue via GitHub closing keywords only when
  closure is explicitly intended.
- A proposed change is not adopted until the maintainer merges it.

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
