package com.hiltonroscoe.gufo.rfc8288weblinking;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 1. The spine holds the link, its resources, relation types, target
 * attributes, the header grammar, and relation registration.
 * The catalog {@code cq/foundational-cq.ttl} is the question list the gate runs.
 * A pinned edition in {@code references/} is re-extracted and compared with
 * {@code ontology/extracted-manifest.txt} and {@code ontology/provisions.tsv}.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/linking#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String URI = "https://hiltonroscoe.com/ns/gufo/uri#";
    private static final String IRI = "https://hiltonroscoe.com/ns/gufo/iri#";
    private static final String BCP47 = "https://hiltonroscoe.com/ns/gufo/bcp47#";
    private static final String BCP47_GRAMMAR = "https://hiltonroscoe.com/ns/gufo/bcp47#grammar";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("original")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        assertEquals(Set.of(
                NS + "Link",
                NS + "WebResource",
                NS + "LinkRelationType",
                NS + "RegisteredRelationType",
                NS + "ExtensionRelationType",
                NS + "RelationRegistration",
                NS + "TargetAttribute",
                NS + "HreflangAttribute",
                NS + "MediaAttribute",
                NS + "TitleAttribute",
                NS + "TitleStarAttribute",
                NS + "TypeAttribute",
                NS + "ExtensionTargetAttribute",
                NS + "RevParameter",
                NS + "LinkHeaderSyntax"), domainClasses(files));

        for (var relative : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/clauses.ttl",
                "ontology/coverage.ttl",
                "cq/foundational-cq.ttl")) {
            var text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains("linking:Document"), relative);
        }
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var catalog = ROOT.resolve("cq/foundational-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.containsAll(List.of(
                "imports-gufo",
                "imports-markup",
                "imports-iri",
                "imports-uri",
                "imports-bcp47-grammar",
                "link-is-relator",
                "extension-type-is-uri",
                "context-iri-is-iri",
                "grammar-is-formal-language",
                "hreflang-value-is-language-tag",
                "registered-disjoint-from-uri",
                "extension-beyond-ascii-is-inconsistent",
                "link-is-not-an-object",
                "two-relation-types-are-inconsistent")), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path parent = ROOT.resolve("..").normalize();
        Path markup = parent.resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl");
        Path uri = parent.resolve("gufo-rfc3986-uri").resolve("ontology").resolve("foundational.ttl");
        Path iri = parent.resolve("gufo-rfc3987-iri").resolve("ontology").resolve("foundational.ttl");
        Path bcp47 = parent.resolve("gufo-bcp47-langtags").resolve("ontology").resolve("foundational.ttl");
        Path grammar = parent.resolve("gufo-bcp47-langtags").resolve("ontology").resolve("grammar.ttl");
        assertTrue(Files.isRegularFile(markup), "sibling ontology is required and was not found: " + markup);
        assertTrue(Files.isRegularFile(uri), "sibling ontology is required and was not found: " + uri);
        assertTrue(Files.isRegularFile(iri), "sibling ontology is required and was not found: " + iri);
        assertTrue(Files.isRegularFile(bcp47), "sibling ontology is required and was not found: " + bcp47);
        assertTrue(Files.isRegularFile(grammar), "sibling ontology is required and was not found: " + grammar);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(URI, uri),
                new SupportOntology(IRI, iri),
                new SupportOntology(BCP47, bcp47),
                new SupportOntology(BCP47_GRAMMAR, grammar)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static Set<String> domainClasses(List<Path> files) {
        var found = new HashSet<String>();
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    found.add(resource.getURI());
                }
            }
        }
        return found;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
