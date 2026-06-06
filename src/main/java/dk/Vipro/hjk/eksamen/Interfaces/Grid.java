package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Board.Cell;
import dk.Vipro.hjk.eksamen.Startup.Config;
//Handles "board" that players place ship and shoot at
public interface Grid {
    Grid drawOwnGrid(Player player);
    Grid drawOpponentGrid(Player opponent);
    void setGridSize(int size);
    Grid createGrid();
    Cell[][]  getCellsonGrid();
    void setConfig(Config c);
}


