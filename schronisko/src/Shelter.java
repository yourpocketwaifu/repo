import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;

public class Shelter {
    private String name;
    private List<Cat> cats;
    private List<AdoptionRecord> adoptions;

    public Shelter(String name) {
        this.name = name;
        this.cats = new ArrayList<>();
        this.adoptions = new ArrayList<>();
    }

    public void addCat(Cat cat) {
        this.cats.add(cat);
    }

    // Wczytuje koty z pliku i dodaje je wszystkie do naszej schroniskowej listy
    public void loadFromCsv(String path) {
        try {
            // Wywołujemy naszą publiczną, statyczną metodę z klasy Cat
            List<Cat> loadedCats = Cat.fromCsv(path);
            this.cats.addAll(loadedCats);
        } catch (IOException e) {
            System.err.println("Błąd podczas wczytywania schroniska z pliku CSV: " + e.getMessage());
        }
    }

    // Zwraca listę kotów starszych niż podany wiek
    public List<Cat> getCatsOlderThan(int age) {
        List<Cat> olderCats = new ArrayList<>();
        for (Cat cat : this.cats) {
            if (cat.getAge() > age) {
                olderCats.add(cat);
            }
        }
        return olderCats;
    }

    // Zwraca najstarszego kota lub null, jeśli lista jest pusta
    public Cat getOldestCat() {
        if (this.cats.isEmpty()) {
            return null;
        }

        // Zakładamy na początku, że pierwszy kot z listy jest najstarszy
        Cat oldest = this.cats.get(0);

        // Przeszukujemy resztę listy w poszukiwaniu starszego kota
        for (Cat currentCat : this.cats) {
            if (currentCat.getAge() > oldest.getAge()) {
                oldest = currentCat;
            }
        }

        return oldest;
    }
    //posortowane listy
    public List<Cat> getSortedByAge() {
        List<Cat> sorted = new ArrayList<>(cats);
        Collections.sort(sorted); // używa compareTo z Cat
        return sorted;
    }

    public List<Cat> getSortedByName() {
        List<Cat> sorted = new ArrayList<>(cats);
        sorted.sort(Comparator.comparing(Cat::getName));
        return sorted;
    }
    @Override
    public String toString() {
        String cats = "";
        for (Cat cat : this.cats) {
            cats += cat.description() + "\n";
        }
        return String.format(Locale.ENGLISH,"Shelter: %s and its kitties: \n %s", this.name, cats);
    }
//    @Override to druga wersja ze string builderem
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append("Shelter: ").append(name).append(" and its kitties:\n");
//        for (Cat cat : this.cats) {
//            sb.append(cat.description()).append("\n");
//        }
//        return sb.toString();
//    }
    //klasa w klasie
    public class AdoptionRecord {
        public final Cat cat;
        public final String adopterName;
        public final LocalDate date;

        public AdoptionRecord(Cat cat, String adopterName, LocalDate date) {
            this.cat = cat;
            this.adopterName = adopterName;
            this.date = date;
        }
    }

    public void adopt(Cat cat, String adopterName) throws TooYoungForAdoptionException {
        cat.checkAdoptionAge(2);                           // rzuca wyjątek jeśli za młody
        cats.remove(cat);                                  // usuwa z schroniska
        adoptions.add(new AdoptionRecord(cat, adopterName, LocalDate.now())); // tworzy rekord
    }
    public List<AdoptionRecord> getAdoptions() {
        return adoptions;
    }

    public void saveReport(String path) {

        // try-with-resources — PrintWriter zostanie automatycznie zamknięty po wyjściu z bloku
        // Files.newBufferedWriter tworzy plik pod podaną ścieżką (lub nadpisuje jeśli istnieje)
        // Path.of(path) zamienia String na obiekt Path którego wymaga newBufferedWriter
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Path.of(path)))) {

            // pw.println() działa jak System.out.println() tylko że pisze do pliku zamiast konsoli
            pw.println("Schronisko: " + name);
            pw.println("Liczba kotów: " + cats.size());
            pw.println("---");

            // getSortedByAge() zwraca kopię listy posortowaną od najmłodszego
            // Collections.reverse() odwraca tę kopię — teraz jest od najstarszego
            // działamy na kopii więc oryginalna lista cats w schronisku zostaje niezmieniona
            List<Cat> sorted = getSortedByAge();
            Collections.reverse(sorted);

            for (Cat cat : sorted) {
                pw.println(cat.description()); // description() jest polimorficzne —
                // IndoorCat wypisze swój opis, OutdoorCat swój
            }

            pw.println("---");
            pw.println("Adopcje: " + adoptions.size());

            for (AdoptionRecord record : adoptions) {
                // record.date.toString() automatycznie formatuje LocalDate jako "2026-05-21"
                pw.println(record.cat.getName() + " -> " + record.adopterName + " (" + record.date + ")");
            }

        } catch (IOException e) {
            // IOException może wystąpić np. gdy ścieżka nie istnieje lub brak uprawnień do zapisu
            System.err.println("Błąd zapisu raportu: " + e.getMessage());
        }
    }
}
