package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class ComputerOutput implements Output {
    Config config;
    public final String status = "Computer Output is ready";
    Player player;


    public ComputerOutput(Config config) {
        this.config = config;
    }


    @Override
    public String getStatus() {
        return this.status;
    }

    @Override
    public void send(String message) {
        System.out.println(message+"\u001B[0m");

        if (config.sb().length() != 0) {
            config.sb().delete(0, config.sb().length());
        }
    }
    @Override
    public void send() {
        send(config.sb().toString());
        //sb.delete(0,sb.length());

    }

    @Override
    public void setConfig(Config c) {
        this.config = c;

    }

    @Override
    public void setPlayer(Player p) {
        this.player = p;
    }
}
