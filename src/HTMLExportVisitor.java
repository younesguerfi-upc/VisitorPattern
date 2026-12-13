
public class HTMLExportVisitor implements DocumentVisitor {

    private final StringBuilder result = new StringBuilder();

    private void appendElement(String html) {
        if (result.length() > 0) {
            result.append("\n");
        }
        result.append(html);
    }

    @Override
    public void visit(Heading heading) {
        int level = heading.getLevel();

        appendElement(
                "<h" + level + ">" +
                        heading.getText() +
                        "</h" + level + ">"
        );
    }

    @Override
    public void visit(Paragraph paragraph) {
        appendElement(
                "<p>" + paragraph.getText() + "</p>"
        );
    }

    @Override
    public void visit(Image image) {
        appendElement(
                "<img src=\"" + image.getUrl() +
                        "\" alt=\"" + image.getAltText() + "\">"
        );
    }

    @Override
    public void visit(BulletList bulletList) {
        StringBuilder html = new StringBuilder();

        html.append("<ul>\n");

        for (String item : bulletList.getItems()) {
            html.append("  <li>")
                    .append(item)
                    .append("</li>\n");
        }

        html.append("</ul>");

        appendElement(html.toString());
    }

    public String getResult() {
        String output = result.toString();
        result.setLength(0);
        return output;
    }
}
