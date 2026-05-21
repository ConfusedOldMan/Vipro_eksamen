package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Startup.Config;

public interface Command {
    void execute();
    String getName();
    String getShortcut();

}
