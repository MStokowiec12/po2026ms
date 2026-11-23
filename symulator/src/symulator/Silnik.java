package symulator;

public class Silnik extends Komponent{
    int maxObroty;
    int obroty;

    public Silnik( String producent, String model, Integer maxObroty){
        this.maxObroty = maxObroty;
        super(producent, model);
    }
    int uruchom(){
        obroty = 1500;
        return obroty;
    }
    int zatrzymaj(){
        obroty = 0;
        return obroty;
    }
}
