package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        // 1. Utworzenie komponentów i obiektu klasy Samochod
        Silnik silnik = new Silnik("Mazda", "mx-5", 7500);
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Aisin", "Manual 6", 6, sprzeglo);
        Pozycja pozycja = new Pozycja(0, 0);

        Samochod samochod = new Samochod(silnik, skrzynia, sprzeglo, pozycja);

        // 2. Włączenie silnika
        samochod.wlacz();

        // 3. Zwiększanie i zmniejszanie biegów (wymaga wciśniętego sprzęgła)
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg(); // bieg 1
        skrzynia.zwiekszBieg(); // bieg 2
        skrzynia.zwiekszBieg(); // bieg 3
        skrzynia.zmniejszBieg(); // bieg 2
        sprzeglo.zwolnij();

        // 4. Wyświetlenie aktualnego stanu samochodu
        samochod.wyswietlStan();
    }
}