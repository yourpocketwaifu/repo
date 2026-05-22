import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;

public class Main {
    public static void main(String[] args) throws IOException {

                // ═══════════════════════════════════════
                // 1. Tworzenie kotów ręcznie
                // ═══════════════════════════════════════
                System.out.println("=== Tworzenie kotów ===");
                Cat waclaw = new IndoorCat(18, "Wacław", "kanapa");
                Cat maluch = new IndoorCat(1, "Słodziak", "poduszka");
                Cat burek = new OutdoorCat(7, "Burek", false);
                System.out.println(waclaw);
                System.out.println(maluch);
                System.out.println(burek);

                // ═══════════════════════════════════════
                // 2. Wczytywanie z CSV
                // ═══════════════════════════════════════
                System.out.println("\n=== Koty z pliku CSV ===");
                List<Cat> catsFromFile = Cat.fromCsv("cats.csv");
                catsFromFile.forEach(System.out::println);

                // ═══════════════════════════════════════
                // 3. Schronisko — dodawanie kotów
                // ═══════════════════════════════════════
                System.out.println("\n=== Schronisko ===");
                Shelter shelter = new Shelter("Kocia Przystań");
                shelter.loadFromCsv("cats.csv");
                shelter.addCat(waclaw);
                System.out.println(shelter);

                // ═══════════════════════════════════════
                // 4. Sortowanie
                // ═══════════════════════════════════════
                System.out.println("=== Posortowane po wieku (od najmłodszego) ===");
                shelter.getSortedByAge().forEach(System.out::println);

                System.out.println("\n=== Posortowane po imieniu ===");
                shelter.getSortedByName().forEach(System.out::println);

                // ═══════════════════════════════════════
                // 5. Koty starsze niż X lat
                // ═══════════════════════════════════════
                System.out.println("\n=== Koty starsze niż 5 lat ===");
                shelter.getCatsOlderThan(5).forEach(System.out::println);

                System.out.println("\n=== Najstarszy kot ===");
                System.out.println(shelter.getOldestCat());

                // ═══════════════════════════════════════
                // 6. Adopcja — udana
                // ═══════════════════════════════════════
                System.out.println("\n=== Adopcja ===");
                try {
                    shelter.adopt(burek, "Anna Kowalska");
                    System.out.println("Adoptowano: " + burek.getName());
                } catch (TooYoungForAdoptionException e) {
                    System.err.println("MEOW ERROR: " + e.getMessage());
                }

                // ═══════════════════════════════════════
                // 7. Adopcja — nieudana (za młody)
                // ═══════════════════════════════════════
                System.out.println("\n=== Próba adopcji za młodego kota ===");
                try {
                    shelter.adopt(maluch, "Jan Nowak");
                    System.out.println("Adoptowano: " + maluch.getName());
                } catch (TooYoungForAdoptionException e) {
                    System.err.println("MEOW ERROR: " + e.getMessage());
                }

                // ═══════════════════════════════════════
                // 8. Lista adopcji
                // ═══════════════════════════════════════
                System.out.println("\n=== Lista adopcji ===");
                for (Shelter.AdoptionRecord record : shelter.getAdoptions()) {
                    System.out.println(record.cat.getName() + " -> " + record.adopterName + " (" + record.date + ")");
                }

                // ═══════════════════════════════════════
                // 9. Zapis raportu do pliku
                // ═══════════════════════════════════════
                System.out.println("\n=== Zapis raportu do pliku report.txt ===");
                shelter.saveReport("report.txt");
                System.out.println("Raport zapisany!");
        //MOJ MAIN
//        Cat cat = new IndoorCat(18, "Wacław", "kanapa");
//        System.out.println(cat.description());
//
//        List<Cat> cats = Cat.fromCsv("cats.csv");
//        System.out.println("--- Koty z pliku CSV ---");
//        cats.forEach(c -> System.out.println(c.description()));
//
//        Cat maluch = new IndoorCat(0, "Słodziak", "poduszka");
//        try {
//            maluch.checkAdoptionAge();
//        } catch (TooYoungForAdoptionException e) {
//            // Wywołanie e.getMessage() wypisze sformatowany tekst
//            System.err.println("ME0W ERR0R: " + e.getMessage());
//        }
//
//        Shelter shelter = new Shelter("Kitty Paradise");
//        shelter.addCat(cat);
//        System.out.println(shelter);
//        shelter.loadFromCsv("cats.csv");
//        System.out.println(shelter);
//
//        System.out.println(shelter.getCatsOlderThan(5).get(1).description());
    }
}
