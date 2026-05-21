package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComTakeTurn extends Node implements Command {
    private Config config;
    String name = "Take Turn";
    String shortut = "TT";

    public ComTakeTurn(Config config) {
        this.config = config;
    }

    @Override
    public void execute() {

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
