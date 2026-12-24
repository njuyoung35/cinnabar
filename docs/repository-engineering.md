# Repository Engineering

## Purpose

Optimize the repository as a unit of software development,
collaboration, verification, and long-term maintenance.

Repository Engineering is distinct from the domain engineering
of the software contained in the repository.

## Cinnabar Scope

Cinnabar adopted repo-base as its project foundation (ADR 0001). This
document records Cinnabar's own engineering policy. repo-base remains an
upstream source of reusable mechanisms and is not a runtime dependency.
Changes to Cinnabar policy are owned by this repository and are not
automatically synchronized with repo-base.

## Principles

- Prefer mature, independent tools over custom frameworks.
- Preserve clear boundaries between concerns.
- Keep the artifact footprint small and predictable.
- Prefer local, reviewable patches.
- Keep humans and AI agents on a common contribution protocol.
- Automate deterministic problems before delegating them to AI.
- Separate change proposals from adoption authority.
- Extract reusable patterns from actual experience.

## Ecosystem Boundary

bedrock manages personal computing environments and host-level setup.
repo-base supplies reusable project-level declarations, operations,
collaboration, verification and maintenance. Cinnabar owns its
project-specific policy, tools, source and data.

Generated projects must remain usable without bedrock or a specific
agent harness.

## Component Inventory

| Component | Artifact | Intent |
|---|---|---|
| Git | .git/ | Versioned changes and history |
| mise | mise.toml | Development toolchain |
| just | justfile | Stable operation interface |
| GitHub CLI | mise.toml | Remote collaboration operations |
| Clojure project | deps.edn, src/, test/ | Minimal namespace, test runner and project aliases |
| TX contract | GitHub Issues | Bounded task intent, scope and acceptance |
| Roadmap | docs/milestones.md | Capability milestones and linked TXs |
| EditorConfig | .editorconfig | Basic editing consistency |
| Agent instructions | AGENTS.md | Agent entry point |
| Contribution protocol | CONTRIBUTING.md | Shared collaboration rules |
| Issue Forms | .github/ISSUE_TEMPLATE/ | Bounded task definition |
| PR template | .github/pull_request_template.md | Change submission |
| Labeler | .github/labeler.yml, .github/workflows/labeler.yml | PR label definitions and same-repository application |
| CI | .github/workflows/ci.yml | Toolchain and repository verification |
| Renovate | renovate.json | Dependency maintenance |
| ADR | docs/adr/ | Adopted decisions |
| Changelog | CHANGELOG.md | Consumer-visible evolution |

## Development Modes

Bootstrap mode permits direct maintainer changes during initial
construction.

Governed development uses bounded Issues, independent branches or
worktrees, Pull Requests, verification and approval. It is active in
repo-base as of 2026-12-24, approved by the maintainer in repo-base
Issue #3. That activation does not automatically apply to Cinnabar.

No governed-development activation for Cinnabar is recorded in this document.
The Issue-based TX convention applies to assigned work and does not by itself
activate governed development. The maintainer's explicit instruction in the
Issue controls submission, push, PR creation, merge and closure.

## TX Convention

- A GitHub Issue #n is TX-n. The Issue is the canonical execution contract.
- TX numbers are Issue numbers; they need not be contiguous. PR numbers are
  not TX identifiers.
- ChatGPT may author Issues; DSH and other executors implement and verify
  within the Issue scope. The Issue states the submission path, and a PR is
  not mandatory unless the maintainer directs one.
- There is no separate TX counter or mandatory `docs/tx/` journal.

## Clojure Development

The declared workflow is:

- `mise install` (`just setup`) installs tools from `mise.toml`.
- `mise exec -- just doctor` verifies Git, mise, the declared project tools,
  just, gh, actionlint, Java and the Clojure CLI.
- `mise exec -- just check` validates `justfile` formatting, lints GitHub
  Actions and runs the Clojure tests.
- `mise exec -- just test` runs the Clojure tests alone.
- `mise exec -- just run` executes the minimal `cinnabar.core` entry point.
- `mise exec -- just repl` starts a Clojure REPL with the project paths.

The project uses only the Clojure CLI and `clojure.test`; no additional test
or build framework is required at M0. `deps.edn` declares the project paths and
the `:test` alias. Local Clojure/JVM caches and editor state are excluded in
`.gitignore`.

## Verification

- `mise exec -- just doctor` checks the declared toolchain and fails when a
  project tool is missing or mismatched.
- `mise exec -- just check` runs `just --fmt --check`, `actionlint` and
  `clojure -M:test`.
- CI installs the declared tools and runs `just doctor` and `just check` for
  pushes to `main`, pull requests and manual dispatch.

Current checks do not validate Issue Forms, the pull request template,
`renovate.json`, labeler matching semantics, documentation links or
consumer-specific tests. `doctor` and `check` are diagnostic; only `just setup`
(`mise install`) mutates the development environment. The first Clojure
invocation downloads declared dependencies into the local Maven cache.

### TX-3 verification record (2026-12-24)

Recorded while implementing TX-3 with mise 2026.12.14, just 1.60.0, gh
2.108.0, actionlint 1.7.12, Temurin 25.0.5.1+2 and Clojure 1.12.4.1582:

- `mise exec -- just doctor` — passed.
- `mise exec -- just check` — passed; 1 test, 2 assertions, 0 failures,
  0 errors.
- `mise exec -- just test` — passed.
- `mise exec -- just run` — printed
  `#:project{:name "Cinnabar", :intent :design-data-workbench, :status :experimental}`.
- A REPL `require` and `cinnabar.core/describe` evaluation via
  `clojure -M` printed the same map.
- A fresh clone of the TX-3 commit passed the same gates.

This is historical evidence; rerun the commands for the current state.

## Labels and Pull Request Labeling

`.github/labeler.yml` defines path-based labels; `.github/workflows/labeler.yml`
applies them on `pull_request`. Only same-repository PRs run the workflow;
fork PRs are skipped because their token is read-only. `pull_request_target`
and privileged Actions event policies are not used.

Permissions are `contents: read` and `pull-requests: write`. The labeler can
apply existing labels but cannot create new ones.

As of TX-3, the provisioned area labels are `area:automation`,
`area:clojure`, `area:docs`, `area:governance` and `area:tooling`.
`.github/labeler.yml` references only those area labels. The `area:data` rule
added in PR #2 was not backed by a provisioned label and has been removed until
a `resources/` path and the label exist. Other repository labels are the
standard GitHub labels and existing generic labels; they are not used by the
labeler.

The following work-kind labels are proposed as a vocabulary orthogonal to
`area:*`:

| Label | Intent |
|---|---|
| `kind:research` | Research questions, evidence gathering and investigation |
| `kind:experiment` | Executable experiments and prototypes under evaluation |
| `kind:design` | Design proposals, models and architecture exploration |
| `kind:implementation` | Implementation of an agreed capability |
| `kind:governance` | Repository workflow, collaboration and decision policy |

Work-kind labels are applied deliberately and are not inferred from changed
paths, so they are not part of `.github/labeler.yml`. They were not provisioned
during TX-3; provisioning requires an authenticated maintainer.

## Repo-base Consumption

repo-base is consumed as a GitHub template snapshot. Cinnabar owns this
repository independently; repo-base changes are not propagated automatically.

### Snapshot Provenance

Consumers should record the source repository and exact revision used:

```text
Source: https://github.com/njuyoung35/repo-base
Revision: <commit SHA>
```

Later changes in repo-base are not propagated automatically.

### Consumer Feedback

Consumers report defects, improvements, and experience-driven proposals
through GitHub Issues or Pull Requests in repo-base. Include the source
repository, snapshot revision, affected component and observed behavior.
Feedback is a proposal; adoption remains a maintainer decision.

## Operational Boundaries

- mise manages declared development tools.
- just exposes project operations.
- Git manages tracked changes.
- GitHub manages remote collaboration objects.
- GitHub Actions executes configured workflows.
- Renovate proposes dependency changes.
- Agents perform bounded semantic work.
- Maintainers determine adoption.

No component is intended to replace the responsibilities of another
component.

## Adoption and Side Effects

| Component | Activation | Effects |
|---|---|---|
| mise | mise install | Installs declared tools |
| just | Explicit invocation | Executes the selected recipe |
| Clojure CLI | `just test` / `just check` / `just run` | Resolves project dependencies and executes code |
| Issue Forms | GitHub repository | Structures bounded Issues |
| CI | Push, PR, manual dispatch | Installs tools and runs doctor and check |
| Labeler | Same-repository PR event | Updates PR labels |
| Renovate | App installation or runner | Creates dependency proposals |

## Deferred Components

- CODEOWNERS and domain-specific ownership
- Contribution Point enforcement
- Repository rulesets
- Additional Clojure tooling such as a formatter, linter or coverage until a
  concrete need is demonstrated
- Fork PR labeling without a privileged event policy
- Release automation
- Managed template updates
- Autonomous agent dispatch

Adopt these components only when their purpose and operational
requirements are understood.

## Evolution

Record significant repository engineering decisions as ADRs.

Prefer changes to existing artifacts over introducing new
artifact types.

Preserve the distinction between reusable mechanisms and
project-specific policies.
