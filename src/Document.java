
import java.util.ArrayList;
import java.util.List;

public class Document {

    private final List<DocumentElement> elements = new ArrayList<>();

    public void add(DocumentElement element) {
        elements.add(element);
    }

    public String export(DocumentVisitor visitor) {

        for (DocumentElement element : elements) {
            element.accept(visitor);
        }

        return visitor.getResult();
    }
}
