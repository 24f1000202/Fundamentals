import java.io.ByteArrayInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;

public class XmlDemo {

    public static void main(String[] args) throws Exception {
        // xml uses tags to mark each piece of data
        String xml = "<plant><name>Tulsi</name><waterLevel>70</waterLevel></plant>";

        // the parser turns the xml text into a document tree
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new ByteArrayInputStream(xml.getBytes()));

        System.out.println("Name: " + readTag(document, "name"));
        System.out.println("Water: " + readTag(document, "waterLevel"));
    }

    private static String readTag(Document document, String tagName) {
        return document.getElementsByTagName(tagName).item(0).getTextContent();
    }
}
/* output
java XmlDemo
Name: Tulsi
Water: 70
*/