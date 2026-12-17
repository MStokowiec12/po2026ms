package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    int aktualnyBieg;
    int iloscBiegow;
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0; // luz
    }

    public void zwiekszBieg() {
        if (!sprzeglo.isStanSprzegla()) {
            throw new IllegalStateException("Najpierw wciśnij sprzęgło, żeby zwiększyć bieg!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() {
        if (!sprzeglo.isStanSprzegla()) {
            throw new IllegalStateException("Najpierw wciśnij sprzęgło, żeby zmniejszyć bieg!");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
        }
    }

    public int getAktualnyBieg() { return aktualnyBieg; }
    public int getIloscBiegow() { return iloscBiegow; }
}
