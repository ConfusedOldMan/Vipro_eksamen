package dk.Vipro.hjk.eksamen.Startup;

import dk.Vipro.hjk.eksamen.CommandsandMenus.Menu;
import dk.Vipro.hjk.eksamen.CommandsandMenus.NodeFact;
import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.NodeFactory;
import dk.Vipro.hjk.eksamen.Ships.ShipFactory;

public class Startup {
    Config config;
    private Menu mm;
    private Menu pm;
    private Menu sm;
    private Menu gm;
    private NodeFactory nodefactory;
    private ShipFactory shipfactory;

    public Startup(Config config) {
        this.config = config;

        this.shipfactory = new ShipFactory(this.config);
        this.nodefactory = new NodeFact(this.config);
        this.pm = nodefactory.createMenu("Player Menu");
        this.mm = nodefactory.createMenu("Main Menu");
        this.sm = nodefactory.createMenu("Ship Menu");
        this.gm = nodefactory.createMenu("Game Menu");
        createMainMenu(mm);
        createPlayerMenu(pm);
        createShipMenu(sm);
        createGameMenu(gm);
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
        pm.addCommand(nodefactory.createCommand("CCM", sm)); //ComChangeMenu -> ship
        pm.addCommand(nodefactory.createCommand("CE")); //ComExit


    }

    private void createShipMenu(Menu sm) {
        sm.addCommand(nodefactory.createCommand("CPS")); //ComPlaceShip
        sm.addCommand(nodefactory.createCommand("DOG")); //ComDrawOwnGrid
        sm.addCommand(nodefactory.createCommand("CCM", mm));//ComChangemenu to main
        sm.addCommand(nodefactory.createCommand("CCM", pm));//ComChangemenu to player
        sm.addCommand(nodefactory.createCommand("CE"));
        ;//ComExit

    }

    private void createGameMenu(Menu gm) {
        gm.addCommand(nodefactory.createCommand("CTT")); //ComTakeTurn
        gm.addCommand(nodefactory.createCommand("CDG")); //ComDrawOpponentgrid
        gm.addCommand(nodefactory.createCommand("CE")); // ComExit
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

    public Menu gm() {
        return gm;
    }

    public ShipFactory getShipfactory() {
        return shipfactory;
    }
}