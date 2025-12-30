import game.model.Game;
import game.model.Team;
import game.model.Vecteur2D;
import game.model.Worm;
import game.view.swing.SwingRunner;

public class Main {
    public static void main(String[] args) {
        // 1. Initialisation du Modèle (Configuration de la partie)
        Game game = new Game();

        // Création de l'équipe et ajout d'un ver de test
        Team team = new Team("Les Guerriers");
        team.addWorm(new Worm(1, new Vecteur2D(400, 300)));
        game.getTeams().add(team);

        // 2. Sélection de la Vue via arguments ligne de commande
        boolean console = false;
        for (String a : args) {
            if (a.equalsIgnoreCase("--console")) console = true;
        }

        if (console) {
            System.out.println("Mode console non actif pour l'instant");
            // new ConsoleRunner().run(game);
        } else {
            // Lancement de la version Swing
            new SwingRunner().run(game);
        }
    }
}