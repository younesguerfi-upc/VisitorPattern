
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BulletListTest {

    @Test
    void shouldExportMultipleItemsAsHtml() {
        BulletList bulletList = new BulletList(
                List.of("Apple", "Banana", "Orange")
        );

        HTMLExportVisitor visitor = new HTMLExportVisitor();
        bulletList.accept(visitor);

        String expected =
                "<ul>\n" +
                        "  <li>Apple</li>\n" +
                        "  <li>Banana</li>\n" +
                        "  <li>Orange</li>\n" +
                        "</ul>";

        assertEquals(expected, visitor.getResult());
    }

    @Test
    void shouldExportEmptyListAsHtml() {
        BulletList bulletList = new BulletList(List.of());

        HTMLExportVisitor visitor = new HTMLExportVisitor();
        bulletList.accept(visitor);

        assertEquals("<ul>\n</ul>", visitor.getResult());
    }

    @Test
    void shouldExportMultipleItemsAsMarkdown() {
        BulletList bulletList = new BulletList(
                List.of("Apple", "Banana", "Orange")
        );

        MarkdownExportVisitor visitor = new MarkdownExportVisitor();
        bulletList.accept(visitor);

        String expected =
                "- Apple\n" +
                        "- Banana\n" +
                        "- Orange";

        assertEquals(expected, visitor.getResult());
    }

    @Test
    void shouldExportEmptyListAsMarkdown() {
        BulletList bulletList = new BulletList(List.of());

        MarkdownExportVisitor visitor = new MarkdownExportVisitor();
        bulletList.accept(visitor);

        assertEquals("", visitor.getResult());
    }
}
