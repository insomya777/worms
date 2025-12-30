package game.view.console;

import game.controller.Command;
import game.controller.GameController;
import game.model.Game;

import java.util.Scanner;

/**
 * Gère l'exécution du jeu en mode textuel (CLI).
 */
public class ConsoleRunner {

    /**
     * Lance la boucle principale du jeu en mode console.
     * @param game L'instance du jeu configurée et prête à jouer.
     */
    public void run(Game game) {
        System.out.println("Démarrage du mode Console...");
        System.out.println("Tapez 'help' pour voir les commandes.");

        GameController controller = new GameController(game);
        ConsoleView view = new ConsoleView();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running && game.isRunning()) {
            // Affichage de l'état actuel
            view.render(game);

            // Lecture de l'entrée utilisateur
            System.out.print("> ");
            String input = scanner.nextLine();
            Command cmd = GameController.parse(input);

            // Exécution de la commande
            controller.apply(cmd);

            // Simulation d'un pas de temps (16ms) pour déclencher la physique
            // Nécessaire car en console, le temps n'avance que lors d'une action
            game.tick(16);
        }

        System.out.println("Fin de la partie.");
    }
}