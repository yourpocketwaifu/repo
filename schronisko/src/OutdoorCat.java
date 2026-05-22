import java.util.Locale;

public class OutdoorCat extends Cat{
    private boolean chipped;

    public OutdoorCat(int age, String name, boolean chipped) {
        super(age, name);
        this.chipped = chipped;
    }

    @Override
    public String description() {
        if (chipped) {
            return String.format(Locale.ENGLISH, "Our outdoor cat %s is %d years old and is chipped", getName(), getAge());
        } else {
            return String.format(Locale.ENGLISH, "Our outdoor cat %s is %d years old and is not chipped", getName(), getAge());
        }
    }
}
