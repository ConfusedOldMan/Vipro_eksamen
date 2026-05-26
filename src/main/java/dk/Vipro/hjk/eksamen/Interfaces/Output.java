package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Startup.Config;

public interface Output {
    String getStatus();
    void send(String message);
    void send();
    void setConfig(Config c);
    void setPlayer(Player p);
}
