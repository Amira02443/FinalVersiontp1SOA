package musique;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.io.File;
import org.junit.jupiter.api.Test;
public class AppTest {

    @Test
    public void testXMLFileExists() {
        File xmlFile = new File("src/main/res/musique.xml");
        assertTrue(xmlFile.exists(), "Le fichier musique.xml doit exister");
    }

    @Test
    public void testXSDFileExists() {
        File xsdFile = new File("src/main/res/musique.xsd");
        assertTrue(xsdFile.exists(), "Le fichier musique.xsd doit exister");
    }
}
