package agh.po.symulator;

public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzyniabiegow;
    private Sprzeglo sprzeglo;
    private Pozycja aktualnaPozycja;

    public Samochod(Silnik silnik1, SkrzyniaBiegow skrzyniabiegow1, Sprzeglo sprzeglo1, Pozycja aktualnaPozycja1) {
        this.silnik = silnik1;
        this.skrzyniabiegow = skrzyniabiegow1;
        this.sprzeglo = sprzeglo1;
        this.aktualnaPozycja = aktualnaPozycja1;
    }

    public Silnik getSilnik() { return silnik; }
    public SkrzyniaBiegow getSkrzyniaBiegow() { return skrzyniabiegow; }
    public Sprzeglo getSprzeglo() { return sprzeglo; }
    public Pozycja getAktualnaPozycja() { return aktualnaPozycja; }

    public void wlacz() { silnik.uruchom(); }
    public void wylacz() { silnik.zatrzymaj(); }
    public boolean isWlaczony() { return silnik.getObroty() > 0; }

    public double getPredkosc() {
        if (!isWlaczony() || sprzeglo.isStanSprzegla() || skrzyniabiegow.getAktualnyBieg() == 0) {
            return 0.0;
        }
        return Math.round(silnik.getObroty() * skrzyniabiegow.getAktualnyBieg() * 0.004 * 10.0) / 10.0;
    }

    public void wyswietlStan() {
        System.out.println("Obroty silnika: " + silnik.obroty);
        System.out.println("Aktualny bieg: " + skrzyniabiegow.aktualnyBieg);
        System.out.println("Sprzeglo wcisniete: " + sprzeglo.stanSprzegla);
    }

    @Override
    public String toString() {
        return silnik.getProducent() + " " + silnik.getModel();
    }
}