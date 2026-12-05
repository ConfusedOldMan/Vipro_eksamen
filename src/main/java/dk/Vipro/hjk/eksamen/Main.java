package dk.Vipro.hjk.eksamen;

import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Players.ScriptInput;
import dk.Vipro.hjk.eksamen.Startup.Config;




public class Main {
    static void main() {
     Config root = new Config();
     //useScript(root);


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
            root.setMI(script);// = script;
            root.MO().send(root.current().listCommands());



            script.setInput("pm");
            script.setInput("cp");
//            script.setInput("computer");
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



// Player 2
            script.setInput("cp");
//            script.setInput("human");
            script.setInput("computer");
//            script.setInput("sm");
//            script.setInput("ps");
//            script.setInput("2");
//            script.setInput("submarine");
//            script.setInput("v");
//            script.setInput("a1");
//            script.setInput("ps");
//            script.setInput("2");
//            script.setInput("destroyer");
//            script.setInput("v");
//            script.setInput("d1");
//            script.setInput("ps");
//            script.setInput("2");
//            script.setInput("battleship");
//            script.setInput("v");
//            script.setInput("b1");
//            script.setInput("ps");
//            script.setInput("2");
//            script.setInput("carrier");
//            script.setInput("v");
//            script.setInput("c1");
//            script.setInput("mm");
//            script.setInput("bg");

        }

}

