
public class MarkdownExportVisitor implements DocumentVisitor {

    private final StringBuilder result = new StringBuilder();

    private void appendElement(String markdown) {
        if (result.length() > 0) {
            result.append("\n\n");
        }
        result.append(markdown);
    }

    @Override
    public void visit(Heading heading) {
        String hashes = "#".repeat(heading.getLevel());

        appendElement(
                hashes + " " + heading.getText()
        );
    }

    @Override
    public void visit(Paragraph paragraph) {
        appendElement(paragraph.getText());
    }

    @Override
    public void visit(Image image) {
        appendElement(
                "![" + image.getAltText() +
                        "](" + image.getUrl() + ")"
        );
    }

    @Override
    public void visit(BulletList bulletList) {
        StringBuilder markdown = new StringBuilder();

        for (String item : bulletList.getItems()) {
            if (markdown.length() > 0) {
                markdown.append("\n");
            }

            markdown.append("- ").append(item);
        }

        if (markdown.length() > 0) {
            appendElement(markdown.toString());
        }
    }

    public String getResult() {
        String output = result.toString();
        result.setLength(0);
        return output;
    }
}
