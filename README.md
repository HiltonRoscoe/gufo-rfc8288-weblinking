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
src/test/java                    FoundationalGateTest
ci/upstream.lock                 sibling repositories at branch main
```
