package dk.Vipro.hjk.eksamen;

import dk.Vipro.hjk.eksamen.Board.Cell;
import dk.Vipro.hjk.eksamen.Board.CellChecker;
import dk.Vipro.hjk.eksamen.Board.Grids;
import dk.Vipro.hjk.eksamen.CommandsandMenus.Menu;
import dk.Vipro.hjk.eksamen.Interfaces.CellCheck;
import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Players.HumanPlayer;
import dk.Vipro.hjk.eksamen.Players.ScriptInput;
import dk.Vipro.hjk.eksamen.Ships.Carrier;
import dk.Vipro.hjk.eksamen.Startup.Config;




public class Main {
    static void main() {
     Config root = new Config();
     useScript(root);


//TODO Move standard methods to node abstract class,
// Update commands, delete player, begin game, draw own grid (if needed)?, rotate ship
// New menu in "gamemode" with take turns, draw grid and exit.

     //root.MI = temp;

     while (true) {

      root.MO().send(root.current().listCommands());
      root.current().getCommand();

     }
    }
        public static void useScript(Config root) {
            //startsteps, for test
            Input script = new ScriptInput(root);
            Input temp = root.MI();
            root.MI = script;
            root.MO().send(root.current().listCommands());

            script.setInput("pm");
            script.setInput("cp");
            script.setInput("human");
            script.setInput("hjk");
            script.setInput("sm");
            script.setInput("ps");
            script.setInput("1");
            script.setInput("submarine");
            script.setInput("v");
            script.setInput("a1");
            script.setInput("ps");
            script.setInput("1");
            script.setInput("destroyer");
            script.setInput("v");
            script.setInput("d1");
            script.setInput("ps");
            script.setInput("1");
            script.setInput("battleship");
            script.setInput("v");
            script.setInput("b1");
            script.setInput("ps");
            script.setInput("1");
            script.setInput("carrier");
            script.setInput("v");
            script.setInput("c1");
            script.setInput("pm");
            script.setInput("cp");
            script.setInput("human");
            script.setInput("kjh");
            script.setInput("sm");
            script.setInput("ps");
            script.setInput("2");
            script.setInput("submarine");
            script.setInput("v");
            script.setInput("a1");
            script.setInput("ps");
            script.setInput("2");
            script.setInput("destroyer");
            script.setInput("v");
            script.setInput("d1");
            script.setInput("ps");
            script.setInput("2");
            script.setInput("battleship");
            script.setInput("v");
            script.setInput("b1");
            script.setInput("ps");
            script.setInput("2");
            script.setInput("carrier");
            script.setInput("v");
            script.setInput("c1");
            script.setInput("mm");
            script.setInput("bg");
        }
////
//
//       Cell[][] test;
//       test = net.returnTest();
//       test[1][1].setStatus('*');
//       test[2][2].setStatus((char)216);
//       test[3][3].setStatus((char)49);
////      MI.getInput("Type Command or shortcut\nReady.");
//      MI.getInput("Press Enter to continue");
////       net.drawOwnGrid(p);
//       IO.println("-----------------");
////       net.drawOpponentGrid(p);

//       IO.println("colum 1 status "+test[1][0].getStatus());
//       CellCheck check = new CellChecker();
//       check.isCellOnGrid(net, "a1");
//       check.isCellOnGrid(net, "a0");
//       check.isCellOnGrid(net, "k1");
//       check.isCellOnGrid(net, "a11");
//       check.isCellAlreadyOccupied(net, "a1");
//       check.isCellAlreadyOccupied(net, "b2");
//       check.isCellAlreadyShot(net, "a1");
//       check.isCellAlreadyShot(net, "b2");
//       check.isCellAlreadyShot(net, "c3");
//
//       Carrier c = new Carrier();
//       MO.send(c.getType());


        //Ship s1 = shipfactory.create();

        //player variabler herude til at sende til game?
        //Game med p1 og p2 input måske med get player metode fra startup?

}

