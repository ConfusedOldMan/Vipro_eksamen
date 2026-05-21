package dk.Vipro.hjk.eksamen.Ships;

import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class Carrier extends SuperShip  {

    private Config config;

    Carrier (Config config)
    {
        super(config);
        setType("Carrier");
    }

    private ArrayList<Cells> position;
    private int damage = 0;



}
