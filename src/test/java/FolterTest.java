import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FolterTest {

    @Test
    public void deveCriarArquivoDentroDaPasta() {
        Folder f = new Folder("pasta1");
        f.add(new File("arquivo1"));
        assertEquals("pasta1\n- arquivo1", f.toString());
    }
}