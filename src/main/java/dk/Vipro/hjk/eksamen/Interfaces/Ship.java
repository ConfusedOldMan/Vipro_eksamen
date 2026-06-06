package dk.Vipro.hjk.eksamen.Interfaces;

import java.util.ArrayList;

public interface Ship {

    //Methods for ship placement, damage to ship.

    boolean getStatus();
    void takeDamage();
    ArrayList<Cells> getPos();
    String getType();
    void setType(String type);
    void setSize(String type);
    int getSize();
    void setPos(Player player, String Startcell, boolean horizontal);
}
