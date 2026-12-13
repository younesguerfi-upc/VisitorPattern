
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentTest {

    @Test
    void shouldExportCompleteDocumentAsHtml() {
        Document document = new Document();

        document.add(new Heading("My Document", 1));
        document.add(new Paragraph("Welcome to my document."));
        document.add(new Image("photo.png", "A photo"));
        document.add(new BulletList(List.of("Java", "Python")));

        HTMLExportVisitor visitor = new HTMLExportVisitor();

        String expected =
                "<h1>My Document</h1>\n" +
                        "<p>Welcome to my document.</p>\n" +
                        "<img src=\"photo.png\" alt=\"A photo\">\n" +
                        "<ul>\n" +
                        "  <li>Java</li>\n" +
                        "  <li>Python</li>\n" +
                        "</ul>";

        assertEquals(expected, document.export(visitor));
    }

    @Test
    void shouldExportCompleteDocumentAsMarkdown() {
        Document document = new Document();

        document.add(new Heading("My Document", 1));
        document.add(new Paragraph("Welcome to my document."));
        document.add(new Image("photo.png", "A photo"));
        document.add(new BulletList(List.of("Java", "Python")));

        MarkdownExportVisitor visitor = new MarkdownExportVisitor();

        String expected =
                "# My Document\n\n" +
                        "Welcome to my document.\n\n" +
                        "![A photo](photo.png)\n\n" +
                        "- Java\n" +
                        "- Python";

        assertEquals(expected, document.export(visitor));
    }

    @Test
    void shouldReturnEmptyStringForEmptyDocument() {
        Document document = new Document();

        HTMLExportVisitor visitor = new HTMLExportVisitor();

        assertEquals("", document.export(visitor));
    }

    @Test
    void shouldSupportRepeatedHtmlExports() {
        Document document = new Document();

        document.add(new Heading("Repeated Test", 1));
        document.add(new Paragraph("Testing repeated exports."));

        HTMLExportVisitor visitor = new HTMLExportVisitor();

        String expected =
                "<h1>Repeated Test</h1>\n" +
                        "<p>Testing repeated exports.</p>";

        // First export
        assertEquals(expected, document.export(visitor));

        // Second export using the same visitor
        assertEquals(expected, document.export(visitor));
    }

    @Test
    void shouldSupportHtmlMarkdownHtmlExports() {
        Document document = new Document();

        document.add(new Heading("Visitor Pattern", 1));
        document.add(new Paragraph("Visitors export documents."));

        HTMLExportVisitor htmlVisitor = new HTMLExportVisitor();
        MarkdownExportVisitor markdownVisitor = new MarkdownExportVisitor();

        String expectedHtml =
                "<h1>Visitor Pattern</h1>\n" +
                        "<p>Visitors export documents.</p>";

        String expectedMarkdown =
                "# Visitor Pattern\n\n" +
                        "Visitors export documents.";

        // First HTML export
        assertEquals(expectedHtml, document.export(htmlVisitor));

        // Markdown export
        assertEquals(expectedMarkdown, document.export(markdownVisitor));

        // HTML export again
        assertEquals(expectedHtml, document.export(htmlVisitor));
    }

}
