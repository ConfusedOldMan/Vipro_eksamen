package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Startup.Config;

public interface Menus
        {
    String listCommands();
    void getCommand();
    void addCommand(Command command);
    void addMenu(Menus menu);
    String getName();



}
