
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ImageTest {

    @Test
    void shouldExportImageAsHtml() {
        Image image = new Image(
                "images/photo.png",
                "A beautiful photo"
        );

        HTMLExportVisitor visitor = new HTMLExportVisitor();
        image.accept(visitor);

        assertEquals(
                "<img src=\"images/photo.png\" alt=\"A beautiful photo\">",
                visitor.getResult()
        );
    }

    @Test
    void shouldExportImageAsMarkdown() {
        Image image = new Image(
                "images/photo.png",
                "A beautiful photo"
        );

        MarkdownExportVisitor visitor = new MarkdownExportVisitor();
        image.accept(visitor);

        assertEquals(
                "![A beautiful photo](images/photo.png)",
                visitor.getResult()
        );
    }
}
