package dk.Vipro.hjk.eksamen.Ships;


import dk.Vipro.hjk.eksamen.Startup.Config;


public class Submarine extends SuperShip  {

    //Submarine takes up 3 cells
    Submarine(Config config) {
        super(config);
        setType("Submarine");
        setSize(getType());
        System.out.println(getType()+" "+getSize());
    }
}





