package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Startup.Config;

import static dk.Vipro.hjk.eksamen.Startup.Config.*;

public class ComChangeMenu extends Node implements Command {
    private Config config;
    String name = "Change Menu";
    String shortcut = "CM";
    Menu menuchild;

    public ComChangeMenu(Config config) {
        this.config = config;
    }
    @Override
    public void execute() {
        config.setCurrent(menuchild);
        for (int i = 0; i< 50;i++) {
            config.sb().append("\n");
        }
        config.MO().send();

    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getShortcut() {
        return this.shortcut;
    }



    public void setMenu(Menu menu) {
        this.menuchild = menu;
        name = menu.getName();
        shortcut = menu.getShortcut();
    }

}


