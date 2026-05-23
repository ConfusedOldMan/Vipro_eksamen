package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComDrawOwnGrid extends Node implements Command {
    Config config;
    String name = "Draw Own Grid";
    String shortcut = "DOG";

    ComDrawOwnGrid(Config config) {
        this.config = config;
    }


    @Override
    public void execute() {

        config.game().listPlayers();
        Player player = config.game().getPlayer(config.MI().getInteger("Draw which players grid?\n(Input player number)"));
        player.getOwnGrid().drawOwnGrid(player);
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getShortcut() {
        return this.shortcut;
    }
}
