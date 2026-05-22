package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComRotateShip extends Node implements Command {
    private Config config;
    String name = "Rotate Ship";
    String shortut = "RS";

    public ComRotateShip(Config config) {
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
