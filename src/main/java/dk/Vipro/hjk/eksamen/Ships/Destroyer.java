package dk.Vipro.hjk.eksamen.Ships;

import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class Destroyer extends SuperShip {
    private Config config;
    Destroyer (Config config)
    {
        super(config);
        setType("Destroyer");
        setSize(this.getType());
        System.out.println(getType()+" "+getSize());
    }
//
//    private ArrayList<Cells> position;
//    private int damage = 0;





}
