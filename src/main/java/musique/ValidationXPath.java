package musique;

import java.io.InputStream;
import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class ValidationXPath {

    public static void main(String[] args) {
        // Load XSD file for validation
        InputStream xsdStream = ValidationXPath.class.getClassLoader()
            .getResourceAsStream("musique.xsd");

        // Load XML file for validation (first time)
        InputStream xmlStream = ValidationXPath.class.getClassLoader()
            .getResourceAsStream("musique.xml");

        // Validation XML/XSD
        try {
            if (xsdStream == null) {
                throw new IllegalArgumentException("musique.xsd not found in resources!");
            }
            
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Validator validator = factory.newSchema(new StreamSource(xsdStream)).newValidator();
            
            if (xmlStream == null) {
                throw new IllegalArgumentException("musique.xml not found in resources!");
            }
            
            validator.validate(new StreamSource(xmlStream));
            System.out.println("Validation XML/XSD : OK");
        } catch (Exception e) {
            System.out.println("Erreur validation XML/XSD : " + e.getMessage());
        }

        // Interrogation XPath - RELOAD the XML stream (streams can only be read once)
        try {
            // IMPORTANT: Reload the XML stream for XPath processing
            xmlStream = ValidationXPath.class.getClassLoader()
                .getResourceAsStream("musique.xml");
            
            if (xmlStream == null) {
                throw new IllegalArgumentException("musique.xml not found in resources!");
            }
            
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            var doc = db.parse(xmlStream);

            XPath xpath = XPathFactory.newInstance().newXPath();
            String expression = "/musique/chanson/titre";
            NodeList nodes = (NodeList) xpath.evaluate(expression, doc, XPathConstants.NODESET);

            System.out.println("Titres des chansons :");
            for (int i = 0; i < nodes.getLength(); i++) {
                System.out.println("- " + nodes.item(i).getTextContent());
            }
        } catch (Exception e) {
            System.out.println("Erreur XPath : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
