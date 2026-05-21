package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public interface Shipfactory {
    ArrayList <Ship> create();
    String getStatus();
    void setConfig(Config c);
}
//Create a set of ships when create is called, returns arraylist of ships