package game.view.swing;

import game.controller.Command;
import game.controller.GameController;
import game.model.Game;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SwingRunner {

    /**
     * Lance l'interface graphique avec un jeu déjà configuré.
     * @param game Le modèle du jeu (déjà initialisé)
     */
    public void run(Game game) {
        SwingUtilities.invokeLater(() -> {

            GameController controller = new GameController(game);

            JFrame f = new JFrame("Worms-like");
            f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            f.setSize(800, 600);
            f.setLocationRelativeTo(null);

            GamePanel panel = new GamePanel(game);
            f.add(panel);

            // Gestion des entrées clavier
            f.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_LEFT -> controller.apply(Command.MOVE_LEFT);
                        case KeyEvent.VK_RIGHT -> controller.apply(Command.MOVE_RIGHT);
                        case KeyEvent.VK_SPACE -> controller.apply(Command.FIRE);
                        case KeyEvent.VK_UP -> controller.apply(Command.JUMP);
                        case KeyEvent.VK_Q -> controller.apply(Command.QUIT);
                    }
                    panel.repaint();
                }
            });

            f.setVisible(true);
            f.requestFocus();

            // Boucle de jeu (Game Loop) - ~60 FPS
            Timer timer = new Timer(16, evt -> {
                game.tick(16);
                panel.repaint();
            });
            timer.start();
        });
    }
}