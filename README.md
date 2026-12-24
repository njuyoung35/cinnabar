# repo-base

A reusable foundation for software repositories.

Executable configurations, documented conventions,
and composable automation.

## Purpose

Provide a minimal, inspectable, and reusable repository
foundation for human and AI contributors.

The foundation is snapshot-first and flat. It has no dependency on
bedrock or a specific agent harness.

## Template Initialization

Use this repository as a GitHub template, or copy its files into an
existing project when their dependencies are understood.

1. Record the source snapshot and the exact revision you adopted:

   ```text
   Source: https://github.com/njuyoung35/repo-base
   Revision: <commit SHA>
   ```

2. Review and replace repository-specific content:
   - `README.md` (this file)
   - `CHANGELOG.md`
   - `docs/adr/0001-repository-foundation.md`
   - repo-base references and activation status in `docs/repository-engineering.md`

3. Install mise, then verify the declared toolchain:

   ```sh
   mise install
   mise exec -- just doctor
   mise exec -- just check
   ```

4. Provision the canonical labels. GitHub template repositories copy
   files, not labels. Authenticate the GitHub CLI, then run:

   ```sh
   mise exec -- gh label create area:docs --color ededed --description "Documentation and repository guidance"
   mise exec -- gh label create area:tooling --color ededed --description "Development tooling and repository configuration"
   mise exec -- gh label create area:automation --color ededed --description "CI, workflows, and dependency automation"
   mise exec -- gh label create area:governance --color ededed --description "Contribution protocol, decisions, and repository governance"
   ```

   The same labels can be created in the repository settings UI.
   Labeling applies to same-repository PRs only; fork PRs are skipped
   because their token is read-only.

5. Review settings that GitHub templates do not copy: Actions
   permissions and policies, secrets, rulesets, wiki settings, and the
   Renovate app or runner.

6. Add language-specific tooling and verification. Governed development
   remains in bootstrap mode until the maintainer explicitly approves
   and records activation in `docs/repository-engineering.md`.

## Feedback

Consumer projects can report defects or propose improvements at
<https://github.com/njuyoung35/repo-base/issues/new/choose>. Include the
source repository, snapshot revision, affected component, and observed
behavior. Feedback is a proposal; adoption remains a maintainer decision.

## Documentation

- [Repository Engineering](docs/repository-engineering.md)
- [Contributing](CONTRIBUTING.md)
- [Architecture Decisions](docs/adr/)
- [Changelog](CHANGELOG.md)
