package game.model;

public class Projectile {
    private Vecteur2D pos;
    private Vecteur2D vel;
    private boolean active = true;

    public Projectile(Vecteur2D pos, Vecteur2D vel) {
        this.pos = pos;
        this.vel = vel;
    }

    public Vecteur2D getPos() { return pos; }
    public Vecteur2D getVel() { return vel; }
    public boolean isActive() { return active; }

    // Désactive le projectile (quand il touche le sol ou sort de la map)
    public void deactivate() { this.active = false; }

    // Pour mettre à jour la position et la vitesse
    public void setPos(Vecteur2D pos) { this.pos = pos; }
    public void setVel(Vecteur2D vel) { this.vel = vel; }
}