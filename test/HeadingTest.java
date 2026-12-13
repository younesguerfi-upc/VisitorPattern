
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HeadingTest {

    @Test
    void shouldExportHeadingAsHtml() {
        Heading heading = new Heading("Hello World", 1);

        HTMLExportVisitor visitor = new HTMLExportVisitor();
        heading.accept(visitor);

        assertEquals("<h1>Hello World</h1>", visitor.getResult());
    }

    @Test
    void shouldExportHeadingAsMarkdown() {
        Heading heading = new Heading("Hello World", 1);

        MarkdownExportVisitor visitor = new MarkdownExportVisitor();
        heading.accept(visitor);

        assertEquals("# Hello World", visitor.getResult());
    }

    @Test
    void shouldExportLevel6HeadingAsHtml() {
        Heading heading = new Heading("Small Heading", 6);

        HTMLExportVisitor visitor = new HTMLExportVisitor();
        heading.accept(visitor);

        assertEquals("<h6>Small Heading</h6>", visitor.getResult());
    }

    @Test
    void shouldExportLevel6HeadingAsMarkdown() {
        Heading heading = new Heading("Small Heading", 6);

        MarkdownExportVisitor visitor = new MarkdownExportVisitor();
        heading.accept(visitor);

        assertEquals("###### Small Heading", visitor.getResult());
    }

}
