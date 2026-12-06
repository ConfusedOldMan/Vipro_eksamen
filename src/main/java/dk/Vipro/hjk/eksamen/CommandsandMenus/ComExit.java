package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;

import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComExit extends Node implements Command {
    private Config config;
    String name = "Exit Game";
    String shortcut = "Exit";

    public ComExit(Config config) {
        this.config = config;
    }

    @Override
    public void execute() {
        config.MO().send("Thank you for playing!");
        System.exit(0);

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
