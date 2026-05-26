package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;


public class ReverseOut implements Output {
    String status ="ReverseOutput is ready";
    Player player;


    @Override
    public String getStatus() {
        return status;
    }
    private Config config;

    @Override
    public void send(String message) {
        StringBuilder rev = new StringBuilder(message);
        rev.reverse();
        IO.println(rev.toString());


    }

    @Override
    public void send() {
        send(config.sb().toString());
        config.sb().delete(0,config.sb().length());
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
