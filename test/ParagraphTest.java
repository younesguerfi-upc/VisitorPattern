
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParagraphTest {

    @Test
    void shouldExportParagraphAsHtml() {
        Paragraph paragraph = new Paragraph("This is a test paragraph.");

        HTMLExportVisitor visitor = new HTMLExportVisitor();
        paragraph.accept(visitor);

        assertEquals(
                "<p>This is a test paragraph.</p>",
                visitor.getResult()
        );
    }

    @Test
    void shouldExportParagraphAsMarkdown() {
        Paragraph paragraph = new Paragraph("This is a test paragraph.");

        MarkdownExportVisitor visitor = new MarkdownExportVisitor();
        paragraph.accept(visitor);

        assertEquals(
                "This is a test paragraph.",
                visitor.getResult()
        );
    }
}
