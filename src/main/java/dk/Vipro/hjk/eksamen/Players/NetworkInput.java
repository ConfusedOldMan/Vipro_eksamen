package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

import javax.net.ssl.SSLSocket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class NetworkInput implements Input {
    private Config config;
    public final String status = "NetworkInput is ready";
    Player player;
    private Output nout;
    private SSLSocket host;
    private BufferedReader in = null;

    public NetworkInput(Config config) {
        this.config = config;
        setHost();
        setOut();
        createInStream(host);
    }


    @Override
    public String getInput(String prompt) {
        String temp = prompt+"<eom>";
        nout.send(temp);
        String input = getInput();
        return input;
    }

    @Override
    public String getInput() {
        String input = null;
        try {
            input = in.readLine();
        }
        catch (Exception e) {
            System.out.println(e);
            System.exit(0);
        }
        return input;
    }

    @Override
    public Integer getInteger(String prompt) {
        int input = -1;

        while (input < 1) {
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

    private void setHost(){
        host = config.NS().getHost();
    }

    private void setOut(){
        nout = config.MO();
    }

    private void createInStream(SSLSocket host) {
        try {
            in = new BufferedReader(new InputStreamReader(host.getInputStream(), StandardCharsets.UTF_8));
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

}
