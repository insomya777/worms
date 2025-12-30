package game.view.console;

import game.model.Game;
import game.model.Worm;
import game.view.View;

/**
 * Vue textuelle minimaliste pour le débogage et les tests rapides.
 */
public class ConsoleView implements View {

    @Override
    public void render(Game game) {
        System.out.println("==================================");

        // Affichage de l'équipe active
        if (game.getActiveTeam() != null) {
            System.out.println("Equipe active : " + game.getActiveTeam().getName());
        }

        // Affichage du ver actif
        Worm w = game.getActiveWorm();
        if (w != null) {
            System.out.printf("Ver actif : #%d | HP: %d | Pos: (%.0f, %.0f)%n",
                    w.getId(), w.getHp(), w.getPos().x, w.getPos().y);
        } else {
            System.out.println("Aucun ver sélectionné.");
        }

        System.out.println("Temps restant : " + game.getTurnRemainingMs() + " ms");
    }

    public void help() {
        System.out.println("Commandes disponibles : left, right, jump, end, quit");
    }
}