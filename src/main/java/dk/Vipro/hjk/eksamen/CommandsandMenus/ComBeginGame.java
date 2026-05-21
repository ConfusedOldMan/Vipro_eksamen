package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComBeginGame extends Node implements Command {
    String name = "Begin Game";
    String shortut = "BG";
    private Config config;

    public ComBeginGame(Config config) {
        this.config = config;
    }

    @Override
    public void execute() {
        IO.println("Com Begin Game");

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
