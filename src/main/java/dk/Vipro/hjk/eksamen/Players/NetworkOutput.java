package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class NetworkOutput implements Output {
    String status ="Network Output is ready";
    private Config config;
    public NetworkOutput(Config config) {
        this.config = config;
    }
    Player player;

    @Override
    public String getStatus() {
        return this.status;
    }

    @Override
    public void send(String message) {

    }

    @Override
    public void send() {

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
