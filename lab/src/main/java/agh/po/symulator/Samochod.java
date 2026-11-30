package main.java.agh.po.symulator;

public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzyniabiegow;
    private Sprzeglo sprzeglo;
    private Pozycja aktualnaPozycja;

    public Samochod(Silnik silnik1, SkrzyniaBiegow skrzyniabiegow1, Sprzeglo sprzeglo1, Pozycja aktualnaPozycja1){
        this.silnik = silnik1;
        this.skrzyniabiegow = skrzyniabiegow1;
        this.sprzeglo = sprzeglo1;
        this.aktualnaPozycja = aktualnaPozycja1;
    }

    public Pozycja getAktualnaPozycja() {
        return aktualnaPozycja;
    }
    void wlacz(){
        silnik.uruchom();
    }
    void wylacz(){
        silnik.zatrzymaj();
    }

    public void wyswietlStan() {
        System.out.println("Obroty silnika: " + silnik.obroty);
        System.out.println("Aktualny bieg: " + skrzyniabiegow.aktualnyBieg);
        System.out.println("Sprzeglo wcisniete: " + sprzeglo.stanSprzegla);
    }
}
