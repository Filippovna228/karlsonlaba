import java.util.Objects;

public abstract class Character {

    private String name;
    private Mood mood;
    private Location location;

    public Character(String name) {
        this.name = name;
        mood = new CalmMood();
        location = new NearMalysh();
    }

    public String getName() {
        return name;
    }

    public void speak(String text) {
        System.out.println(name + ": " + text);
    }

    public void changeMood(Mood mood) {
        this.mood = mood;
    }

    public void changeLocation(Location location) {
        this.location = location;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Character other = (Character) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name + ", " + mood.getDescription()
                + ", " + location.getName();
    }
}