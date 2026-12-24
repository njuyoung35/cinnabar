# Repository Engineering

## Purpose

Optimize the repository as a unit of software development,
collaboration, verification, and long-term maintenance.

Repository Engineering is distinct from the domain engineering
of the software contained in the repository.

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
repo-base manages project-level tool declarations, operations,
collaboration, verification, and maintenance.

Generated projects must remain usable without bedrock or a specific
agent harness.

## Component Inventory

| Component | Artifact | Intent |
|---|---|---|
| Git | .git/ | Versioned changes and history |
| mise | mise.toml | Development toolchain |
| just | justfile | Stable operation interface |
| GitHub CLI | mise.toml | Remote collaboration operations |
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

Bootstrap mode permitted direct maintainer changes during initial
construction.

Governed development uses bounded Issues, independent branches or
worktrees, Pull Requests, verification, and approval. It is active in
repo-base as of 2026-12-24, approved by the maintainer in Issue #3.

A generated repository starts in bootstrap mode until its maintainer
explicitly approves and records activation in this document.

## Verification

- `mise exec -- just doctor` checks the declared toolchain and reports
  missing or mismatched project tools.
- `mise exec -- just check` runs `just --fmt --check` and `actionlint`.
- CI runs `mise install`, then `just doctor` and `just check` for pushes
  to `main`, pull requests, and manual dispatch.

Current checks do not validate Issue Forms, the PR template,
`renovate.json`, labeler matching semantics, documentation links, or
consumer-specific tests. Only `just setup` (`mise install`) mutates the
development environment; `doctor` and `check` are diagnostic.

## Pull Request Labeling

`.github/labeler.yml` defines path-based labels; `.github/workflows/labeler.yml`
applies them on `pull_request`. Only same-repository PRs run the workflow;
fork PRs are skipped because their token is read-only. `pull_request_target`
and privileged Actions event policies are not used.

Permissions are `contents: read` and `pull-requests: write`. The
canonical labels are provisioned in repo-base and must be provisioned
by consumers: `area:docs`, `area:tooling`, `area:automation`,
`area:governance`.

## Consumption

GitHub Template Repository is the primary consumption mechanism.
Consumers own generated repositories independently; partial adoption
through direct copying is supported when dependencies are understood.
Automatic synchronization and template migrations are not supported.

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
repository, snapshot revision, affected component, and observed behavior.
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
| Issue Forms | GitHub repository | Structures bounded Issues |
| CI | Push, PR, manual dispatch | Installs tools and runs doctor and check |
| Labeler | Same-repository PR event | Updates PR labels |
| Renovate | App installation or runner | Creates dependency proposals |

## Deferred Components

- CODEOWNERS and domain-specific ownership
- Contribution Point enforcement
- Repository rulesets
- Language-specific verification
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
