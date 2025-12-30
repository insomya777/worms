package game.view.swing;

import game.model.Game;
import game.model.Worm;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class GamePanel extends JPanel {
    private final Game game;

    public GamePanel(Game game) {
        this.game = game;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 1. Dessin du Ciel (Fond)
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, this.getWidth(), this.getHeight());

        // 2. Dessin du Sol
        // Note: La hauteur du sol (500) doit correspondre à la physique du modèle
        g.setColor(new Color(34, 139, 34));
        g.fillRect(0, 500, this.getWidth(), 100);

        // 3. Dessin du Ver Actif
        Worm w = game.getActiveWorm();

        // 4. Dessin des Projectiles (NOUVEAU)
        g.setColor(Color.BLACK); // Couleur de la balle
        for (game.model.Projectile p : game.getProjectiles()) {
            // On dessine un petit rond de 6x6 pixels
            g.fillOval((int)p.getPos().x, (int)p.getPos().y, 6, 6);
        }

        // Vérification propre (au lieu d'un try-catch)
        if (w != null) {
            g.setColor(Color.RED);

            // Casting des coordonnées (double -> int) pour l'affichage pixel
            int x = (int) w.getPos().x;
            int y = (int) w.getPos().y;

            g.fillRect(x, y, 20, 20);
        } else {
            // Feedback visuel si aucun ver n'est disponible (Debug)
            g.setColor(Color.BLACK);
            g.drawString("Attente de joueur...", 10, 20);
        }
    }
}