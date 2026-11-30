package main.java.agh.po.symulator;

public class Silnik extends Komponent {
    int maxObroty;
    int obroty;

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        obroty = 800;
        System.out.println("Silnik uruchomiony.");
        System.out.println("Obroty = " + obroty);
    }

    public void zatrzymaj() {
        obroty = 0;
        System.out.println("Silnik zatrzymany.");
        System.out.println("Obroty = " + obroty);
    }

    public void zwiekszObroty() {
        if (obroty == 0) {
            System.out.println("Nie mozna zwiekszyc obrotow - silnik jest wylaczony.");
            return;
        }
        obroty += 100;
        if (obroty > maxObroty) {
            obroty = maxObroty;
        }
        System.out.println("Obroty = " + obroty);
    }

    public void zmniejszObroty() {
        if (obroty == 0) {
            System.out.println("Nie mozna zmniejszyc obrotow - silnik jest wylaczony.");
            return;
        }
        obroty -= 100;
        if (obroty < 800) {
            obroty = 800;
        }
        System.out.println("Obroty = " + obroty);
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}