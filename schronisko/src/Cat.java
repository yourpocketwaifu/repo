import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public abstract class Cat implements Comparable<Cat>{
    //implements interfejs jakiś tam
    //po co jest interfejs12:30Claude responded: Comparable to interfejs który mówi Javie "te obiekty umieją się porównywać".Comparable to interfejs który mówi Javie "te obiekty umieją się porównywać".
    //Bez niego Collections.sort() nie wie jak posortować listę kotów — co ma porównać? Imię? Wiek? Wagę? Java nie zgaduje.
    //Gdy piszesz implements Comparable<Cat> i dodajesz compareTo(), mówisz Javie konkretnie: "porównuj koty po wieku". Teraz Collections.sort() wie co robić.
    private String name;
    private int age;

    public Cat(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public abstract String description();

    private static Cat fromCsvLine(String line) {
        // Dzielimy linię na kolumny.
        String[] columns = line.split(",");

        // Zabezpieczenie na wypadek uszkodzonej linii w pliku.
        if (columns.length < 4) {
            throw new IllegalArgumentException("Niepoprawny format linii CSV: " + line);
        }

        // Mapujemy kolumny zgodnie z plikiem. Trim przycina białe znaki ze stringa, jak spacje, taby itd.
        String name = columns[0].trim();
        //Integer.parseInt(String s): zamienia tekst na prawdziwą liczbę całkowitą.
        int age = Integer.parseInt(columns[1]);
        String type = columns[2].trim();
        String extra = columns[3].trim();

        // Na podstawie kolumny "type" (indeks 2) decydujemy, co stworzyć.
        if (type.equalsIgnoreCase("indoor")) {
            return new IndoorCat(age, name, extra);
        } else if (type.equalsIgnoreCase("outdoor")) {
            boolean chipped = Boolean.parseBoolean(columns[3]);
            return new OutdoorCat(age, name, chipped);
        } else {
            throw new IllegalArgumentException("Nieznany typ kota: " + type);
        }
    }

    public static List<Cat> fromCsv(String path) throws IOException {
        List<Cat> cats = new ArrayList<>();
        // 'try-with-resources' automatycznie zamknie plik, nawet jeśli wystąpi błąd
        try (BufferedReader file = new BufferedReader(new FileReader(path))){
            String line;

            // 1. Omijamy pierwszą linię (nagłówek: name,age,type,extra)
            file.readLine();

            // 2. Czytamy plik linia po linii, aż do samego końca (null)
            while ((line = file.readLine()) != null) {

                // Zabezpieczenie: jeśli w pliku jest pusta linia, pomijamy ją
                if (line.isBlank()){
                    continue;
                }

                try {
                    // 3. Przekształcamy linię tekstu na obiekt kota
                    Cat newCat = Cat.fromCsvLine(line);

                    // 4. Dodajemy gotowego kota do naszej listy
                    cats.add(newCat);
                } catch (Exception e) {
                    System.err.println("ME0W ERR0R - Pomięto uszkodzoną linię: " + e.getMessage());
                }
            }// Tutaj plik zostanie automatycznie zamknięty
        }
        // 5. Zwracamy pełną listę wczytanych kotów
        return cats;
    }

    public void checkAdoptionAge() throws TooYoungForAdoptionException {
        // Jeśli kot ma mniej niż rok (0 lat), rzucamy wyjątek
        if (this.age < 1) {
            throw new TooYoungForAdoptionException(this.name, this.age);
        }
        System.out.println(this.name + " gotowy do adopcji!");
    }

    public void checkAdoptionAge(int minAge) throws TooYoungForAdoptionException {
        if (this.age < minAge) {
            throw new TooYoungForAdoptionException(this.name, this.age);
        }
        System.out.println(this.name + " gotowy do adopcji!");
    }

    @Override
    public int compareTo(Cat other) {
        return this.age - other.age;
    }

    @Override
    public String toString() {
        return description(); // zamiast name + ", " + age + " lat"
    }
}
