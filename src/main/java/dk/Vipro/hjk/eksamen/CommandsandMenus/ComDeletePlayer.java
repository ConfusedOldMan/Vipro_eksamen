package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComDeletePlayer extends Node implements Command {
    Config config;
    String name = "Delete Player";
    String shortcut = "DP";

    ComDeletePlayer(Config config) {
        this.config = config;
    }


    @Override
    public void execute() {
        config.MO().send("Placeholder delete player");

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
