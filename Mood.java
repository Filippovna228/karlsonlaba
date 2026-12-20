import java.util.Objects;

public abstract class Mood {

    private String description;

    public Mood(String description) {
        this.description = description;
    }

    public abstract String getDescription();

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Mood other = (Mood) obj;
        return description.equals(other.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description);
    }

    @Override
    public String toString() {
        return description;
    }
}