package taskmanager.model;

public class Tag {

    private String name;

    public Tag(String name) {
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
