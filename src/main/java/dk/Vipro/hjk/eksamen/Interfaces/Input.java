package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Startup.Config;

public interface Input {
    String getInput(String promt);
    String getInput();
    Integer getInteger(String promt);
    String getStatus();
    void setConfig(Config c);
    void setInput(String input);
    void setPlayer(Player p);

}
