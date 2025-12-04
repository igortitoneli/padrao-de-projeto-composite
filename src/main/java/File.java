public class File implements FileComponent {
    private final String name;

    public File(String name) {
        this.name = name;
    }

    public String toString() {
        return "- " + name;
    }
}