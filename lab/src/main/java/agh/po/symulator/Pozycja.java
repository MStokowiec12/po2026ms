package main.java.agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;
    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }
    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }
    public void przemiesc(double dt, double V, Pozycja cel) {
        double roznicaX = cel.x - this.x;
        double roznicaY = cel.y -this.y;
        double odleglosc = Math.sqrt(roznicaX * roznicaX + roznicaY * roznicaY);
        double przebytaDroga = V * dt;

        if (przebytaDroga >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
            return;
        }
        double dx = przebytaDroga * (roznicaX / odleglosc);
        double dy = przebytaDroga * (roznicaY / odleglosc);
        aktualizujPozycje(dx, dy);
    }
    public Double getX() { return x; }
    public Double getY() { return y; }
}
