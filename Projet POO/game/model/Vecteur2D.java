package game.model;

public class Vecteur2D {
    public double x, y;

    public Vecteur2D(double x, double y) { this.x = x; this.y = y; }

    public Vecteur2D add(Vecteur2D o) { return new Vecteur2D(this.x + o.x, this.y + o.y); }
    public Vecteur2D mul(double k) { return new Vecteur2D(this.x * k, this.y * k); }
}


