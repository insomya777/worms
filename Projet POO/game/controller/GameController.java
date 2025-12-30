package game.controller;

import game.controller.Command;
import game.model.Vecteur2D;
import game.model.Game;
import game.model.Worm;

public class GameController {
    private final Game game;

    public GameController(Game game) {
        this.game = game;
    }

    /**
     * Applique une commande au ver actif.
     */
    public void apply(Command cmd) {
        Worm w = game.getActiveWorm();
        if (w == null && cmd != Command.QUIT) return;

        // Récupération de la vélocité actuelle
        double vx = (w != null) ? w.getVel().x : 0;
        double vy = (w != null) ? w.getVel().y : 0;

        switch (cmd) {
            case MOVE_LEFT -> {
                w.setVel(new Vecteur2D(-3, vy));
            }
            case MOVE_RIGHT -> {
                w.setVel(new Vecteur2D(3, vy));
            }
            case JUMP -> {
                // Le saut n'est autorisé que si le ver est proche du sol (479 = Sol - 1 pixel)
                // Note : Idéalement, on utiliserait une constante définie dans Game
                if (w.getPos().y >= 479) {
                    w.setVel(new Vecteur2D(vx, -8));
                }
            }
            case FIRE -> {
                // NOUVEAU : On appelle la méthode shoot() qu'on a créée dans Game
                game.shoot();
            }
            case END -> game.endTurn();
            case QUIT -> game.stop();
            default -> {}
        }
    }

    /**
     * Convertit une entrée utilisateur (String) en Commande exécutable.
     */
    public static Command parse(String line) {
        if (line == null) return Command.UNKNOWN;
        String s = line.trim().toLowerCase();
        return switch (s) {
            case "q", "left", "move left" -> Command.MOVE_LEFT;
            case "d", "right", "move right" -> Command.MOVE_RIGHT;
            case "z", "jump", "saut" -> Command.JUMP;

            // NOUVEAU : On ajoute les mots-clés pour tirer
            case "f", "fire", "tir", "space", " " -> Command.FIRE;

            case "end", "pass" -> Command.END;
            case "a", "quit" -> Command.QUIT;
            case "h", "help" -> Command.HELP;
            default -> Command.UNKNOWN;
        };
    }
}