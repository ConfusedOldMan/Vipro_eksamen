package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class NetworkInput implements Input {
    private Config config;
    public final String status = "NetworkInput is ready";
    Player player;
    Output nout;

    public NetworkInput(Config config) {
        this.config = config;
        nout = new NetworkOutput(this.config);
    }


    @Override
    public String getInput(String promt) {
        return "";
    }

    @Override
    public String getInput() {
        return "";
    }

    @Override
    public Integer getInteger(String promt) {
        return 0;
    }

    @Override
    public String getStatus() {
        return "";
    }

    @Override
    public void setConfig(Config c) {

    }

    @Override
    public void setInput(String input) {

    }

    @Override
    public void setPlayer(Player p) {

    }
}
