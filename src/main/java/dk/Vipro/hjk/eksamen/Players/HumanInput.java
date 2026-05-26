package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.Scanner;

public class HumanInput implements Input {
    private Config config;
    public final String status = "HumanInput is ready";
    Player player;
    Output hout; // = new HumanOutput(config);
    //Output hout
    public HumanInput(Config config) {
        this.config = config;
        hout = new HumanOutput(this.config);
    }   // hout = new ReverseOut(this.config);




    @Override
    public String getInput(String prompt) {
        hout.send(prompt);
        String input = getInput();
        return input;
    }

    @Override
    public String getInput() {
        String scanner = new Scanner(System.in).nextLine();
        String input = scanner.toString();
        return input;
    }

    @Override
    public Integer getInteger(String prompt) {
        int input = -1;

        while (input <1) {
            try {

                input = Integer.parseInt(getInput(prompt));
            } catch (NumberFormatException e) {
                config.MO().send("Not an integer");

            }
//            return input;
        }
        return input;

    }

    @Override
    public String getStatus() {
        return this.status;
    }

    @Override
    public void setConfig(Config c) {
        this.config = c;


    }

    @Override
    public void setInput(String input) {

    }

    @Override
    public void setPlayer(Player p) {
       this.player = p;
    }
}
