package game.model;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private final String name;
    private final List<Worm> worms = new ArrayList<>();

    public Team(String name) { this.name = name; }
    public String getName() { return name; }
    public List<Worm> getWorms() { return worms; }

    public void addWorm(Worm w) { worms.add(w); }
}
