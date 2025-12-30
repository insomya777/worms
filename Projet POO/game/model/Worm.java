package game.model;

public class Worm {
    private final int id;
    private int hp;
    private Vecteur2D pos;
    private Vecteur2D vel;

    public Worm(int id, Vecteur2D pos) {
        this.id = id;
        this.pos = pos;
        this.vel = new Vecteur2D(0, 0);
        this.hp = 100;
    }

    public int getId() { return id; }
    public int getHp() { return hp; }
    public Vecteur2D getPos() { return pos; }
    public Vecteur2D getVel() { return vel; }

    public void setVel(Vecteur2D v) { this.vel = v; }
    public void setPos(Vecteur2D p) { this.pos = p; }

    public boolean isDead() { return hp <= 0; }
    public void damage(int d) { hp = Math.max(0, hp - d); }



    
}