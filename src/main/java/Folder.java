import java.util.ArrayList;
import java.util.List;

public class Folder implements FileComponent {

    private final String name;
    private final List<File> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(File component) {
        children.add(component);
    }

    public void remove(File component) {
        children.remove(component);
    }

    public String toString() {
        StringBuilder string = new StringBuilder(name);
        for (File c : children) {
            string.append("\n").append(c.toString());
        }
        return string.toString();
    }
}
