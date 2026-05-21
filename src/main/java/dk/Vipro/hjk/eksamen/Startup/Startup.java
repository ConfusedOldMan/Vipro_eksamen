package dk.Vipro.hjk.eksamen.Startup;

import dk.Vipro.hjk.eksamen.CommandsandMenus.ComBeginGame;
import dk.Vipro.hjk.eksamen.CommandsandMenus.Menu;
import dk.Vipro.hjk.eksamen.CommandsandMenus.NodeFact;
import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.NodeFactory;
import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Players.HumanInput;
import dk.Vipro.hjk.eksamen.Players.HumanOutput;
import dk.Vipro.hjk.eksamen.Ships.ShipFactory;

//public class Startup {
//    //should create an instance of all commands, relevant menus, relevant factories, human input and computer input
////    public Startup() {}
//    public static ShipFactory shipfactory;
//    public static Input MI;
//    public static Output MO;
//    public static StringBuilder sb = new StringBuilder();
//    public static NodeFactory nodefactory;
//    public static Menu mm;
//    public static Menu pm;
//    public static Menu current;
//
//    static {
//        MI = new HumanInput();
//        MO = new HumanOutput();
//        //MO = new ReverseOut();
//        shipfactory = new ShipFactory();
//        nodefactory = new NodeFact();
//
//        //Main menu, player menu, placing ships menu, game menu.
//
//
//
//        //MO.send(sb.append(MI.getStatus()+"\n"+MO.getStatus()+"\n"+shipfactory.getStatus()+"\n"+ nodefactory.getStatus()+"\n").toString());
//        pm = nodefactory.createMenu("Player Menu");
//        mm = nodefactory.createMenu("Main Menu");
//
//        mm.addCommand(nodefactory.createCommand("CBG")); //ComBeginGame
//        mm.addCommand(nodefactory.createCommand("CCM", pm)); //ComChangeMenu ->player menu
//        mm.addCommand(nodefactory.createCommand("CCP")); //ComCreatePlayer
//        mm.addCommand(nodefactory.createCommand("CPS")); //ComPlaceShip
//        mm.addCommand(nodefactory.createCommand("CRS")); //ComRotateship
//        mm.addCommand(nodefactory.createCommand("CTT")); //ComTakeTurn
//        mm.addCommand(nodefactory.createCommand("CE")); //ComExit
//
//
//        pm.addCommand(nodefactory.createCommand("CCP")); //Create player
//        pm.addCommand(nodefactory.createCommand("CCM", mm));//Changemenu to main
//
//        pm.addCommand(nodefactory.createCommand("CCM")); //Changemenu til place ships
//
//
////Must be last line in startup
//    current = mm;
//
//    }
//        //create players ->create grid->create ships->place ships
//        //slut på startup
//
//
//
//}
