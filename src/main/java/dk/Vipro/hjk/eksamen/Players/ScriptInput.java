package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class ScriptInput implements Input {
    private Config config;
    public final String status = "ScriptInput is ready";
    Output hout; // = new HumanOutput(config);
    public ArrayList script = new ArrayList();
    int counter = 0;
    Player player;

    public ScriptInput(Config config) {
        this.config = config;
        hout = new HumanOutput(this.config);
    }



    @Override
    public String getInput(String promt) {
            hout.send(promt);
            String input = getInput();
            return input;
    }

    @Override
    public String getInput() {
        if (counter < script.size()) {
            String str = script.get(counter).toString();
            counter++;
            config.sb().append(str);
            config.MO().send();
            return str;
        }
        else {
            config.setMI(new HumanInput(this.config));


            //config.MO().send("list done");
            return "";
        }

    }

    @Override
    public Integer getInteger(String prompt) {
        int input = -1;

        while (input ==-1) {
            try {

                input = Integer.parseInt(getInput(prompt));
            } catch (NumberFormatException e) {
                config.MO().send("Not an integer");

            }
        }
        return input;
    }

    @Override
    public String getStatus() {
        return "";
    }

    @Override
    public void setConfig(Config c) {
            this.config = c;

    }

    @Override
    public void setInput(String input) {
            String str = input;
            script.add(input);
    }

    @Override
    public void setPlayer(Player p) {
        this.player = p;
    }
}
