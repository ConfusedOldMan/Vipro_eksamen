package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Startup.Config;

public interface Menus
        {
    String listCommands();
    void getCommand();
    void addCommand(Command command);
    void addMenu(Menus menu);
    String getName();


//shoot, create player, create grid, set grid size, quit game, place ship, rotate ship - arraylist?
    //menu class for hver menu - evt goto menu command? eller composite pattern? (hvis god tid)

}
