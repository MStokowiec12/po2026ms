package main.java.agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow;
    Sprzeglo sprzeglo;
    public SkrzyniaBiegow(String model, String producent){
        super(model, producent);
    }
    void zwiekszBieg(){
        if (aktualnyBieg < iloscBiegow && sprzeglo.stanSprzegla){
            aktualnyBieg ++;
        }
    }
    void zmniejszBieg(){
        if (aktualnyBieg > 1 && sprzeglo.stanSprzegla){
            aktualnyBieg --;
        }
    }
}
