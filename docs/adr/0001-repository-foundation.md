# ADR 0001: Repository Foundation

- Status: Accepted

## Context

Projects require a consistent development and collaboration
foundation without introducing a large governance framework
or unnecessary generated artifacts.

Human and AI contributors should be able to collaborate
through existing, mature repository mechanisms.

## Decision

Adopt repo-base as a reusable repository foundation.

Use:

- Git for versioned changes.
- mise for development tools.
- just for project operations.
- GitHub Issues and Pull Requests for collaboration.
- GitHub Actions for automation.
- Renovate for dependency maintenance.
- ADRs for significant adopted decisions.

Use GitHub Template Repository as the initial consumption
mechanism.

Allow direct maintainer changes during bootstrap.

Defer domain-specific governance and managed template updates.

## Alternatives

- Custom repository management framework.
- Spec-driven development framework.
- Managed template engine from the beginning.
- Independent setup for every project.

## Consequences

- Consumers receive inspectable, ordinary repository files.
- Generated repositories remain independent.
- Template improvements are not automatically propagated.
- Domain-specific contracts must be established by consumers.
- Additional automation requires explicit adoption.

## Amendment

Governed development was activated in repo-base by explicit maintainer
approval on 2026-12-24 (Issue #3). Bootstrap mode is complete.
