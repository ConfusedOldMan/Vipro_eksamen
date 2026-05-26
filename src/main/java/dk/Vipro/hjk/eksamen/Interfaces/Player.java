package dk.Vipro.hjk.eksamen.Interfaces;

import java.util.ArrayList;

public interface Player {
    Player createPlayer();
    Player Getplayer();
    void setPlayerGrid();
    void setPlayerships();
    void setPlayerInterface(Input in, Output out);
    void setName(String name);
    String getName();
    Grid getOwnGrid();
    ArrayList<Ship> getMyShips();
    ArrayList<Ship> getMyUnplacedShips();
    ArrayList<Ship> getMyFloatingShip();
    Output getOut();
    Input getIn();
}
