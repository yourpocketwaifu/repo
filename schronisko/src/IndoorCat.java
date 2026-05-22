import java.util.Locale;

public class IndoorCat extends Cat{
    private String favouriteSpot;

    public IndoorCat(int age, String name, String favouriteSpot) {
        super(age, name);
        this.favouriteSpot = favouriteSpot;
    }

    @Override
    public String description() {
        return String.format(Locale.ENGLISH, "Our indoor cat %s is %d years old and this cutie's favourite spot is %s", getName(), getAge(), this.favouriteSpot);
    }
}
