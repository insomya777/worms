package game.model;

import java.util.ArrayList;
import java.util.List;

public class Game {
    // Constantes physiques pour éviter les "chiffres magiques" dans le code
    private static final double GRAVITY = 0.2;
    private static final double FRICTION = 0.9;
    private static final int GROUND_Y = 500;
    private static final int WORM_SIZE = 20;

    private final List<Team> teams = new ArrayList<>();
    private int activeTeam = 0;
    private int activeWormIndex = 0;

    private long turnRemainingMs = 20_000; // 20 secondes par tour
    private boolean running = true;
    private final List<Projectile> projectiles = new ArrayList<>();

    // --- Getters ---
    public List<Team> getTeams() { return teams; }
    public boolean isRunning() { return running; }
    public long getTurnRemainingMs() { return turnRemainingMs; }
    public List<Projectile> getProjectiles() { return projectiles; }

    /**
     * Récupère l'équipe qui est en train de jouer.
     */
    public Team getActiveTeam() {
        if (teams.isEmpty()) return null;
        return teams.get(activeTeam);
    }

    /**
     * Récupère le ver actif de l'équipe courante.
     */
    public Worm getActiveWorm() {
        Team t = getActiveTeam();
        if (t == null || t.getWorms().isEmpty()) return null;
        return t.getWorms().get(activeWormIndex);
    }

    public void stop() { running = false; }

    /**
     * Met à jour l'état du jeu (Physique, Temps).
     * @param dtMs Delta de temps en millisecondes (ex: 16ms).
     */
    public void tick(long dtMs) {
        // 1. Gestion du temps de tour
        turnRemainingMs -= dtMs;
        if (turnRemainingMs <= 0) {
            endTurn();
        }

        // 2. Moteur Physique
        Worm w = getActiveWorm();
        if (w != null) {
            applyPhysics(w);
        }

        // --- GESTION DES PROJECTILES ---
        // On parcourt à l'envers pour pouvoir supprimer sans bug
        for (int i = projectiles.size() - 1; i >= 0; i--) {
            Projectile p = projectiles.get(i);

            // 1. Gravité et Mouvement
            double newVelY = p.getVel().y + GRAVITY;
            double newX = p.getPos().x + p.getVel().x;
            double newY = p.getPos().y + newVelY; // On utilise la nouvelle vitesse

            // 2. Collision Sol (Simple)
            if (newY > GROUND_Y) {
                p.deactivate(); // Touche le sol = Disparait
            } else {
                // Mise à jour physique
                p.setVel(new Vecteur2D(p.getVel().x, newVelY));
                p.setPos(new Vecteur2D(newX, newY));
            }

            // 3. Suppression des morts
            if (!p.isActive()) {
                projectiles.remove(i);
            }
        }
    }

    /**
     * Applique la gravité, la vélocité et les collisions sur un ver.
     */
    private void applyPhysics(Worm w) {
        // A. Gravité
        double newVelY = w.getVel().y + GRAVITY;
        w.setVel(new Vecteur2D(w.getVel().x, newVelY));

        // B. Application de la vitesse
        double newX = w.getPos().x + w.getVel().x;
        double newY = w.getPos().y + w.getVel().y;

        // C. Collision avec le Sol
        // Le sol est à GROUND_Y, on retire la taille du ver pour qu'il soit posé dessus
        if (newY > GROUND_Y - WORM_SIZE) {
            newY = GROUND_Y - WORM_SIZE;
            // On annule la vitesse verticale (atterrissage)
            w.setVel(new Vecteur2D(w.getVel().x, 0));
        }

        // Mise à jour position
        w.setPos(new Vecteur2D(newX, newY));

        // D. Friction (ralentissement horizontal au sol et en l'air)
        w.setVel(new Vecteur2D(w.getVel().x * FRICTION, w.getVel().y));
    }

    /**
     * Passe au tour suivant (Changement d'équipe).
     */
    public void endTurn() {
        if (teams.isEmpty()) return;

        activeTeam = (activeTeam + 1) % teams.size();

        // Pour l'instant, on remet le ver 0, mais on pourra complexifier la rotation plus tard
        activeWormIndex = 0;

        // Réinitialisation du chrono
        turnRemainingMs = 20_000;
    }

    /**
     * Crée un projectile au niveau du ver actif et le propulse.
     */
    public void shoot() {
        Worm w = getActiveWorm();
        if (w == null) return;

        // 1. Position de départ : On le fait partir du centre du ver
        // (x + 10 car le ver fait 20 de large)
        double startX = w.getPos().x + 10;
        double startY = w.getPos().y;

        // 2. Direction du tir (Vecteur Vitesse)
        // Pour l'instant, on tire toujours en "Haut-Droite" (X=10, Y=-15)
        // Note : Y est négatif pour aller vers le haut (l'écran est inversé)
        Vecteur2D velocity = new Vecteur2D(10, -15);

        // 3. Création et ajout au monde
        Projectile p = new Projectile(new Vecteur2D(startX, startY), velocity);
        projectiles.add(p);
    }
}