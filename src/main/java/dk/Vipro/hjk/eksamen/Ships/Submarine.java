package dk.Vipro.hjk.eksamen.Ships;

import dk.Vipro.hjk.eksamen.Board.Cell;
import dk.Vipro.hjk.eksamen.Board.CellChecker;
import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class Submarine extends SuperShip  {
//    private Config config;
//    private ArrayList<Cells> position;
//    private int damage = 0;

    //Submarine takes up 3 cells
    Submarine(Config config) {
        super(config);
        setType("Submarine");
        setSize(this.getType());
        System.out.println(getType()+" "+getSize());
    }
}





