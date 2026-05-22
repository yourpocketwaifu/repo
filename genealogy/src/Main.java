import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        Person person = new Person("Oliwia", "Ostrowska", LocalDate.of(2026, 5, 21));
        Person person2 = new Person("Jakub", "Ziółkowski", LocalDate.of(2006, 5, 21));

        boolean result = person.adopt(person2);
        System.out.println(result);
        System.out.println(person);
        person.getYoungestChild();

    }
}
