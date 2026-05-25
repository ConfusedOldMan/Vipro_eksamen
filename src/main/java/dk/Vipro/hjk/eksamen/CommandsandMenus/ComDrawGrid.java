package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComDrawGrid extends Node implements Command {
    private Config config;
    String name = "Draw Grid";
    String shortut = "DG";

    public ComDrawGrid(Config config) {
        this.config = config;
    }

    @Override
    public void execute() {
        Player otherPlayer = config.game().getOtherPlayer();
        otherPlayer.getOwnGrid().drawOpponentGrid(otherPlayer);

    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getShortcut() {
        return this.shortut;
    }


}
