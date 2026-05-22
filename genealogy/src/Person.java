import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Person {
    private String name;
    private String surname;
    private LocalDate birthday;
    private Set<Person> children = new HashSet<>();

    public Person(String surname, String name, LocalDate birthday) {
        this.surname = surname;
        this.name = name;
        this.birthday = birthday;
    }

    public Person(String surname, String name, LocalDate birthday, Set<Person> children) {
        this.surname = surname;
        this.name = name;
        this.birthday = birthday;
        this.children = children;
    }

    //add samo zwraca boolean
    public boolean adopt(Person child) {
        return this.children.add(child);
    }

    public Person getYoungestChild() {
        if (this.children.isEmpty()) {
            return null;
        }
        Person youngestChild = null;
        for (Person child : children) {
            if (youngestChild == null || child.birthday.isAfter(youngestChild.birthday)) {
                youngestChild = child;
            }
        }
        return youngestChild;
    }

    @Override
    public String toString() {
        return "Person{" +
                "birthday=" + birthday +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", children=" + children +
                '}';
    }
}
