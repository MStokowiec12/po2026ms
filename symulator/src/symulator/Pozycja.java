package symulator;

public class Pozycja {
    private double x;
    private double y;
    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }
    public void aktualizujPozycje(double deltaX, double deltaY){
        this.x += deltaX;
        this.y += deltaY;
    }
    public Double getX(){
        return x;
    }
    public Double getY(){
        return y;
    }
}
