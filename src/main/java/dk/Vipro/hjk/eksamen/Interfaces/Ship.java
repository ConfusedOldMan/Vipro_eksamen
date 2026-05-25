package dk.Vipro.hjk.eksamen.Interfaces;

import java.util.ArrayList;

public interface Ship {

    boolean getStatus();
    void takeDamage();
    ArrayList<Cells> getPos();
    String getType();
    void setType(String type);
    //void setType();
    void setSize(String type);
    int getSize();
    void setPos(Player player, String Startcell, boolean horizontal);
}
/*
Carrier (c1-C6)
123
 456

battleship (B1-B5)
12345

destroyer (D1-D4)
1234

submarine (S1-S3)
123



 */