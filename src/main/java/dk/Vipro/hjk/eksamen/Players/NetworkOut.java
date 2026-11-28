package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class NetworkOut implements Output {
    @Override
    public String getStatus() {
        return "";
    }

    @Override
    public void send(String message) {

    }

    @Override
    public void send() {

    }

    @Override
    public void setConfig(Config c) {

    }

    @Override
    public void setPlayer(Player p) {

    }
}
