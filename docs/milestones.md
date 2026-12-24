# Milestones

Cinnabar is an experimental design-data workbench. It studies design systems as
inspectable data, supports progressively formalized models, and turns research
questions into small executable experiments.

Milestones describe capabilities, not release dates or exhaustive architectures.
A milestone is adopted through reviewed evidence; future scopes may change.

Status terms used in this file:

- **Proposed** — capability or task stated, but not implemented.
- **Implemented** — change exists in the repository.
- **Verified** — required checks have been observed passing.
- **Adopted** — accepted by the maintainer; milestone exit is a separate
  decision.

M1–M5 are capability goals. No TX numbers are assigned to them and none is
active.

## M0 — Executable Foundation (current)

**Goal:** A small, reproducible Clojure workspace with observable behavior.

**Task trace:**

- [TX-1 — Cinnabar foundation](https://github.com/njuyoung35/cinnabar/issues/1)
  — implemented, verified in CI and adopted in
  [PR #2](https://github.com/njuyoung35/cinnabar/pull/2).
- [TX-3 — M0 consolidation](https://github.com/njuyoung35/cinnabar/issues/3)
  — implemented, verified in CI and adopted in
  [PR #5](https://github.com/njuyoung35/cinnabar/pull/5).
- [TX-4 — PR-based human adoption workflow](https://github.com/njuyoung35/cinnabar/issues/4)
  — implemented and locally verified; not yet adopted.

- [x] Replace template-only project identity with Cinnabar-specific guidance.
- [x] Configure a Java/JVM and Clojure CLI toolchain via mise.
- [x] Create a minimal Clojure namespace and a runnable test.
- [x] Extend `just doctor` and `just check` so CI runs the Clojure test.
- [ ] Provision repository labels and establish a low-overhead Issue/PR workflow.
  Area labels are provisioned and the PR-based TX adoption workflow is
  documented; work-kind labels remain proposed.
- [ ] Keep a concrete path for adopting the existing design-token extraction prototype.
  M1 is deferred; the integration decision remains open.

**Exit:** A fresh checkout can install the declared tools, execute Clojure code,
run tests with one check command, and present this roadmap.

**M0 exit status:** not adopted. The maintainer owns the exit decision.

## M1 — Data Ingestion and Entity Inspector

**Status:** deferred; no TX assigned.

**Goal:** Make real design-system records queryable and visible.

- Integrate the separately developed Primer, Carbon and Radix extraction prototype,
  preserving source provenance, context, identity and reference resolution.
- Validate a representative EDN subset with automated tests.
- Provide basic catalog exploration and an entity/fact inspector, initially via
  REPL/CLI if a UI adds more cost than value.
- Distinguish source facts, normalized facts and adopted interpretations.

**Exit:** Demonstrate real upstream data → normalized records → query → readable
inspection, with source links and reproducible output.

## M2 — Relations, Vocabulary, and Context

**Goal:** Explore relationships without assuming a universal ontology.

- Introduce typed relations and vocabulary where concrete queries demand them.
- Examine EAV/Datalog, alternative indexes and context-dependent interpretation.
- Inspect source references, aliases, provenance and comparisons.
- Separate asserted, derived, experimental and metaphorical relationships.

**Exit:** Trace a meaningful cross-record query and its supporting evidence.

## M3 — Color and Generative Experiments

**Goal:** Convert design theory into reproducible calculations and visual tests.

- Experiment with color spaces, transformations, palettes and contrast constraints.
- Compare upstream token systems against normalized computational models.
- Record assumptions, counterexamples and perceptual limitations.

**Exit:** At least one reusable computation and a reproducible visual/quantitative
experiment grounded in actual design data.

## M4 — Composition and Workbench

**Goal:** Inspect and compose models through purposeful views.

- Introduce a minimal interactive workbench when its tasks are clear.
- Compare mappings, themes, scales, recipes and derivation pipelines.
- Keep semantic models independent from any chosen rendering framework.
- Treat behavior, structure, layout and motion as separate optional domains.

**Exit:** A user can inspect and compare an actual composition and explain
how it was derived, without editing the upstream source.

## M5 — Adoption, Interoperability, and Governance

**Goal:** Make useful results reusable without binding Cinnabar to QuickSilver.

- Export versioned or reproducibly generated models.
- Define explicit source-to-adopted mappings and compatibility boundaries.
- Evaluate integration with QuickSilver as a consumer, not a prerequisite.
- Document proven patterns that may belong in repo-base.

**Exit:** One independent consumer can reuse an artifact and trace its origin.

## Operating Principles

- Research and implementation are both legitimate work products.
- `docs/milestones.md` retains the long-range capability map and TX adoption
  status.
- TX and PR adoption rules are canonical in
  [CONTRIBUTING.md](../CONTRIBUTING.md).
- Significant *adopted* decisions can be recorded in `docs/adr/`.
- Keep identifiers and provenance stable while allowing descriptions to evolve.
- Defer frameworks, storage engines, UI stacks and large schemas until a concrete
  experiment demonstrates their need.
- Agents propose and validate changes; maintainers decide adoption.
