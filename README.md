# gUFO-Web Linking

A gUFO specification ontology of RFC 8288, Web Linking, October 2017. Namespace `https://hiltonroscoe.com/ns/gufo/linking#`. Turtle prefix `linking`.

The ontology is licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The pinned specification text in `references/` remains under its own copyright.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary.

Layout follows `gufo-spec-archetype` at its default branch. Upstream checkouts are named by branch in `ci/upstream.lock`. Callers of `gufo-ci` use `@main`. No upstream is pinned to a commit.

## Edition

RFC 8288, Web Linking, M. Nottingham, October 2017. It obsoletes RFC 5988. The pinned text is `references/rfc8288.txt`. The gate re-extracts that file and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`.

The clause map is `docs/clause-map.md`. It records every incorporated document before the axioms. Extension relation types use `uri:URI`. Context and target identifiers use `iri:IRI`. An hreflang value uses `bcp47:LanguageTag`. Other normative references are citations.

## Gate

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`.

Definitions in the Turtle are original wording. `linking:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

## Event-B

Read with `skills/eventb-spec-reading/SKILL.md` against RFC 8288, October 2017, in `references/rfc8288.txt`. The closure document for a clause whose `cov:addressedBy` term is a class or property in `ontology/foundational.ttl` is `https://hiltonroscoe.com/ns/gufo/linking#`. That document imports gUFO, markup, the IRI ontology, the URI ontology, and `https://hiltonroscoe.com/ns/gufo/bcp47#grammar`. An individual declared only in `ontology/foundational-abox.ttl` is not a closure document. A clause with no class is not given the spine so that a carrier can be named.

`gufo-markup` on main keeps the middle ontology in OWL. This module imports markup and does not restate that reading. `gufo-rfc3986-uri` on main has no machine for section 5. `gufo-rfc3987-iri` on main has no machine for the IRI-to-URI mapping. `gufo-bcp47-langtags` on main discharges a non-initial wildcard in `eventb/wildcard-ignore/`. The hreflang value is `bcp47:LanguageTag`, the attribute is not that tag, and that machine is not restated.

A parser ignores a repeated `rel`, `media`, `title`, `title*`, or `type` parameter. Each of those is its own development, because the parameter name is part of the enabling condition and the spine declares no parser event that would make the later ones refinements of the first. The directories are `eventb/rel-repeat/`, `eventb/media-repeat/`, `eventb/title-repeat/`, `eventb/title-star-repeat/`, and `eventb/type-repeat/`. Position and phase are machine state. They are not gUFO classes. A later hreflang is not ignored.

Resolving a relative target or anchor is the RFC 3986 section 5 algorithm. The checker reports `not Event-B text at '∖'` for the buffer update, so that sentence is recorded and is not a flag. The registry is `eventb/coverage.ttl`. It imports the Event-B coverage vocabulary and does not import the spine. The reasoned modules do not name that vocabulary. Ontology wording stays CC BY 4.0. `ci/upstream.lock` is unchanged, and the `gufo-ci` callers stay on main.

## Layout

```
references/rfc8288.txt           pinned edition
ontology/foundational.ttl        Phase 1 spine
ontology/foundational-abox.ttl   Phase 1 examples and citations
ontology/clauses.ttl             leaf manifest
ontology/coverage.ttl            one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv          requirement rows from that extraction
cq/foundational-cq.ttl           competency questions
docs/clause-map.md               clause to phase map
eventb/                          Camille developments and the coverage registry
src/test/java                    FoundationalGateTest
ci/upstream.lock                 sibling repositories at branch main
```
