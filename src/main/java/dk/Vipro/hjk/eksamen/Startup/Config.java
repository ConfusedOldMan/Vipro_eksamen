package dk.Vipro.hjk.eksamen.Startup;


import dk.Vipro.hjk.eksamen.Board.CellChecker;
import dk.Vipro.hjk.eksamen.Board.Game;
import dk.Vipro.hjk.eksamen.CommandsandMenus.Menu;
import dk.Vipro.hjk.eksamen.CommandsandMenus.NodeFact;
import dk.Vipro.hjk.eksamen.Interfaces.*;
import dk.Vipro.hjk.eksamen.Players.HumanInput;
import dk.Vipro.hjk.eksamen.Players.HumanOutput;
import dk.Vipro.hjk.eksamen.Ships.ShipFactory;

public class Config {

    public ShipFactory shipfactory;
    public Input MI; //Public for testing purposes
    private Output MO;
    private StringBuilder sb = new StringBuilder();
    private NodeFactory nodefactory;
    private Menu mm;
    private Menu pm;
    private Menu sm;
    private Menu current;
    private Gameloop game;
    private CellChecker cc;
    private final int gridsize;

//Sets up "global methods" that can be called from every other class, since config is passed into every constructor
    public Config() {
        MI = new HumanInput(this);
        MO = new HumanOutput(this);
        //MO = new ReverseOut();
        this.shipfactory = new ShipFactory(this);
        this.nodefactory = new NodeFact(this);
        this.pm = nodefactory.createMenu("Player Menu");
        this.mm = nodefactory.createMenu("Main Menu");
        this.sm = nodefactory.createMenu("Ship Menu");
        createMainMenu(mm);
        createPlayerMenu(pm);
        createShipMenu(sm);
        current = mm;
        game = new Game(this);
        cc = new CellChecker(this);
        gridsize = setGridsize(MI().getInteger("Gridsize? (4-25)"));


    }

    private void createMainMenu(Menu mm) {
        mm.addCommand(nodefactory.createCommand("CBG")); //ComBeginGame
        mm.addCommand(nodefactory.createCommand("CCM", pm)); //ComChangeMenu ->player menu
        mm.addCommand(nodefactory.createCommand("CCM", sm)); //ComChangeMenu -> shipmenu
        mm.addCommand(nodefactory.createCommand("CTT")); //ComTakeTurn
        mm.addCommand(nodefactory.createCommand("CE")); //ComExit

    }

    private void createPlayerMenu(Menu pm) {
        pm.addCommand(nodefactory.createCommand("CCP")); //Create player
        pm.addCommand(nodefactory.createCommand("CDP")); //Delete player
        pm.addCommand(nodefactory.createCommand("CCM", mm));//ComChangemenu -> main
        pm.addCommand(nodefactory.createCommand("CCM", sm)); //ComChangeMenu -> shipmenu
        pm.addCommand(nodefactory.createCommand("CE")); //ComExit


    }

    private void createShipMenu(Menu sm) {
        sm.addCommand(nodefactory.createCommand("CPS")); //ComPlaceShip
        sm.addCommand(nodefactory.createCommand("DOG")); //ComDrawOwnGrid
        sm.addCommand(nodefactory.createCommand("CCM", mm));//ComChangemenu to main
        sm.addCommand(nodefactory.createCommand("CCM", pm));//ComChangemenu to ship
        sm.addCommand(nodefactory.createCommand("CE"));;//ComExit

    }


    public StringBuilder sb() {
        return sb;
    }

    public CellChecker cc() {
        return cc;
    }
    public Gameloop game() {
        return game;
    }

    public Output MO() {
        return MO;
    }

    public Input MI() {
        return MI;
    }

    public Menu mm() {
        return mm;
    }

    public Menu pm() {
        return pm;
    }

    public Menu sm() {
        return sm;
    }

    public Menu current() {
        return current;
    }

    public void setCurrent(Menu newCurrent) {
        current = newCurrent;
    }

    public int getGridsize() {
        return gridsize;
    }
    private int setGridsize(int size) {


            if (size > 25) {
                size = 1 + 25;
                sb().append("Max Grid size is 25, " + size + " is too large, setting grid size to 25");

            } else if (size < 4) {
                size = 1 + 4;
                sb().append("Min Grid size is 4, setting grid size to 4");

            } else {
                size = 1 + size;
                sb().append("\u001B[32;1m"+"Grid size is " + (size-1));
            }

        MO().send();
        return size;
    }
}

/*
public class Colors {
    public static final String RESET  = "\u001B[0m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN   = "\u001B[36m";
    public static final String WHITE  = "\u001B[37m";
 */