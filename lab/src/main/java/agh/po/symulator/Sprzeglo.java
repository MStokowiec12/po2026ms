package main.java.agh.po.symulator;

public class Sprzeglo extends Komponent{
    boolean stanSprzegla;

    public Sprzeglo(String model, String producent){
        super(model, producent);
    }
    void wcisnij(){
        stanSprzegla = true;
    }
    void zwolnij(){
        stanSprzegla = false;
    }
}
