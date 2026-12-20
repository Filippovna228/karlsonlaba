import java.util.Objects;

public class House extends Location {

    private String ownerName;

    public House(String ownerName) {
        super("домик на крыше");
        this.ownerName = ownerName;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        House other = (House) obj;
        return Objects.equals(ownerName, other.ownerName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), ownerName);
    }

    @Override
    public String toString() {
        return getName() + ", хозяин: " + ownerName;
    }
}