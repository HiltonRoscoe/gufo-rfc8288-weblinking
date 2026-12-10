# Clause map: RFC 8288 Web Linking

Edition: RFC 8288, Web Linking, M. Nottingham, October 2017. Obsoletes RFC 5988 (October 2010). Pinned text: `references/rfc8288.txt`. Namespace `https://hiltonroscoe.com/ns/gufo/linking#`, prefix `linking`. One phase, P1, in `ontology/foundational.ttl`.

gUFO and markup are spine imports. They are not reference-table rows. The catalog dependency is `gufo-rfc3986-uri`. The rows below also import the IRI ontology and the BCP 47 grammar, because the specification uses those constructs.

## Reference rows

| Document | Edition | Decision |
| --- | --- | --- |
| gUFO | bundled | Spine import. Not a row. |
| markup | `https://hiltonroscoe.com/ns/gufo/markup#` | Spine import. Not a row. Publication and formal language stay there. |
| RFC 3986 | January 2005, modeled by `https://hiltonroscoe.com/ns/gufo/uri#` | T5. An extension relation type is an absolute URI. `linking:ExtensionRelationType` subclasses `uri:URI`. No second URI class. |
| RFC 3987 | January 2005, modeled by `https://hiltonroscoe.com/ns/gufo/iri#` | T5. Context and target identifiers are IRIs. `hasContextIri` and `hasTargetIri` range over `iri:IRI`. They are not subclasses of `uri:URI`. No second IRI class. |
| RFC 5646 and RFC 4647 | September 2009 and September 2006, modeled by `https://hiltonroscoe.com/ns/gufo/bcp47#grammar` | T5. The hreflang value is `bcp47:LanguageTag`. `HreflangAttribute` is the attribute, not the tag. |
| RFC 5234 | January 2008 | T4. The Link header grammar is this specification's formal language, written in ABNF. Not an import of `https://hiltonroscoe.com/ns/gufo/abnf#`. |
| RFC 2119, RFC 8174 | March 1997, May 2017 (BCP 14) | T4. Keyword convention. Citation. |
| RFC 3864 | September 2004 (BCP 90) | T4. Citation. |
| RFC 6838 | January 2013 (BCP 13) | T4. Citation. No media-type class in this namespace. |
| RFC 7230, RFC 7231 | June 2014 | T4. Citation. No HTTP class in this namespace. |
| RFC 8126 | June 2017 (BCP 26) | T4. Citation. Expert review is the same registration class. |
| RFC 8187 | September 2017 | T4. Citation. Title-star uses that encoding. The encoding is not a class. |
| CSS Media Queries | W3C Recommendation, 19 June 2012 | T4. Citation. The media attribute is not a media-query class. |
| HTML5 | W3C Recommendation, 28 October 2014, modeled by `https://hiltonroscoe.com/ns/gufo/html#` | T4. Informative serialisation note. A web link is the connection, not an HTML element. Not an import and not `alignsWith`. |
| RFC 4287 | December 2005 | T4. Informative. Not a second relation-type class. |
| RFC 5988 | October 2010 | T4. Obsoleted predecessor. Not a second link class. Not `markup:amends`. |
| RFC 2046, RFC 2818, RFC 6265 | informative | T4. Citation. |

No shared owner (grove, xdm, xpath-functions, serialization) is incorporated. No citation-record module: every import's modeled edition matches the edition this specification cites.

## Reading of the link

A link is a typed connection between two resources. `linking:Link` is a Kind of `gufo:Relator`. `linking:WebResource` is a Kind of `gufo:FunctionalComplex`. The link mediates one context resource and one target resource. It has one context IRI, one target IRI, and one relation type.

A header field that yields no context does not form a link. Several `rel` tokens are several links. `rev` is a deprecated parameter and is not the relation type.

Registered relation types are tokens, disjoint from `uri:URI`. Extension relation types are absolute URIs. Target attributes are Kinds or SubKinds of `gufo:IntrinsicMode`. They inhere in the link. They are not qualities. `media`, `title`, `title*`, and `type` occur at most once. `hreflang` may repeat, and its value is a language tag.

The Link header grammar is `linking:LinkHeaderSyntax`, a narrowing of `markup:FormalLanguage`. Character-level parsing, case folding, and IRI-to-URI conversion stay in comments.

## Leaves

| Clause | Status | Addressed by |
| --- | --- | --- |
| 1 Introduction | encoded | `linking:rfc8288` |
| 1.1 Notational Conventions | recorded | BCP 14 convention. The included ABNF rules stay with their documents. |
| 1.2 Conformance and Error Handling | recorded | RFC 7230 section 2.5. No ontology models that edition. |
| 2 Links | encoded | `linking:Link` |
| 2.1 Link Relation Types | encoded | `linking:LinkRelationType` |
| 2.1.1 Registered Relation Types | encoded | `linking:RegisteredRelationType` |
| 2.1.1.1 Registering Link Relation Types | encoded | `linking:RelationRegistration` |
| 2.1.1.2 Registration Request Processing | encoded | `linking:RelationRegistration` |
| 2.1.2 Extension Relation Types | encoded | `linking:ExtensionRelationType` |
| 2.2 Target Attributes | encoded | `linking:TargetAttribute` |
| 3 Link Serialisation in HTTP Headers | encoded | `linking:LinkHeaderSyntax` |
| 3.1 Link Target | encoded | `linking:hasTargetIri` |
| 3.2 Link Context | encoded | `linking:hasContextIri` |
| 3.3 Relation Type | encoded | `linking:hasRelationType` |
| 3.4 Target Attributes | encoded | `linking:hasTargetAttribute` |
| 3.4.1 Serialisation-Defined Attributes | encoded | `linking:HreflangAttribute` and the other four serialisation subkinds |
| 3.4.2 Extension Attributes | encoded | `linking:ExtensionTargetAttribute` |
| 3.5 Link Header Field Examples | encoded | `linking:sampleLink` |
| 4.1 Link HTTP Header Field Registration | encoded | `linking:linkHeaderGrammar` |
| 4.2 Link Relation Type Registry | encoded | `linking:RelationRegistration` |
| 4.3 Link Relation Application Data Registry | recorded | A removal notice. No construct of the link model. |
| 5 Security Considerations | recorded | Warnings name no new constraint on the relator. |
| 6 Internationalisation Considerations | recorded | The IRI-to-URI mapping is a character correspondence. |
| 7.1 Normative References | encoded | citation individuals, including `linking:rfc2119` |
| 7.2 Informative References | encoded | `linking:rfc5988` |
| A Notes on Other Link Serialisations | recorded | Notes. The HTML and Atom citations carry the two sub-notes. |
| A.1 Link Serialisation in HTML | encoded | `linking:html5` |
| A.2 Link Serialisation in Atom | encoded | `linking:rfc4287` |
| B Algorithms for Parsing Link Header Fields | recorded | Advisory character-level walks. The body wins on disagreement. |
| B.1 Parsing a Header Set for Links | recorded | Character-level walk. |
| B.2 Parsing a Link Field Value | recorded | Character-level walk. |
| B.3 Parsing Parameters | recorded | Character-level walk. |
| B.4 Parsing a Quoted String | recorded | Character-level walk. |
| C Changes from RFC 5988 | encoded | `linking:rfc5988` |

Section 4 and section 7 are headings. They are not leaves. Appendix headings are not extracted as sections; they are claimed here because the pinned text contains them.
