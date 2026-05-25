package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Board.Grids;
import dk.Vipro.hjk.eksamen.Interfaces.*;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;


public class HumanPlayer implements Player {
    private Config config;
    private Grids ownGrid;
    ArrayList<Ship> myships = new ArrayList<>();
    Input hin;
    Output hout;
    String name;
    public HumanPlayer(Config config) {
        this.config = config;
        ownGrid = new Grids(config);
    }

    @Override
    public Player createPlayer() {
        return this;

    }

    @Override
    public Player Getplayer() {

    return this;
    }

    @Override
    public void setPlayerGrid() {
        ownGrid.createGrid();

    }



    @Override
    public void setPlayerships() {
        myships = config.shipfactory.create();



    }

    @Override
    public void setPlayerInterface(Input in, Output out) {
       hin = in;
       hout = out;


    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;

    }

    @Override
    public Grid getOwnGrid() {
        return this.ownGrid;
    }

    @Override
    public ArrayList<Ship> getMyShips() {
        return myships;
    }

    @Override
    public ArrayList<Ship> getMyUnplacedShips() {
        ArrayList<Ship> unplacedShips = new ArrayList<>();
        for (int i = 0; i < myships.size(); i++) {
            Ship temp = myships.get(i);
            if (myships.get(i).getPos().isEmpty())
                unplacedShips.add(myships.get(i));
        }
        return unplacedShips;
    }

    @Override
    public ArrayList<Ship> getMyFloatingShip() {
        ArrayList<Ship> floatingShips = new ArrayList<>();
        for (int i = 0; i < myships.size(); i++) {
            if (!myships.get(i).getStatus())
                floatingShips.add(myships.get(i));
        }
        return floatingShips;
    }
}
