public class TooYoungForAdoptionException extends Exception {
    // Konstruktor przyjmuje imię i wiek kota
    public TooYoungForAdoptionException(String name, int age) {
        // Przekazujemy sformatowany tekst do klasy bazowej Exception.
        // Dzięki temu wywołanie .getMessage() automatycznie zwróci ten napis.
        super(String.format("Cat %s is only %d years old and is too young for adoption!", name, age));
    }
    //Exception jest checked a RuntimeExceptiob unchecked.
}
