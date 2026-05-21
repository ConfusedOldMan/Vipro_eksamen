package dk.Vipro.hjk.eksamen.Ships;

import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Interfaces.Shipfactory;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class ShipFactory implements Shipfactory {
    private final String status = "ShipFactory is ready";
    private Config config;
    public ShipFactory(Config config) {
        this.config = config;
    }

    @Override
    public ArrayList<Ship> create() {
        ArrayList<Ship> ships = new ArrayList<>();
        Carrier carrier = new Carrier(config);
        Battleship battleship = new Battleship(config);
        Destroyer destroyer = new Destroyer(config);
        Submarine submarine = new Submarine(config);
        ships.add(carrier);
        ships.add(battleship);
        ships.add(destroyer);
        ships.add(submarine);

        return ships;
    }

    @Override
    public String getStatus() {
        return this.status;
    }

    @Override
    public void setConfig(Config c) {
        this.config = c;
    }
}
//Create a set of ships when create is called, returns arraylist of ships