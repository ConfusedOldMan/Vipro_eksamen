package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Board.Cell;
import dk.Vipro.hjk.eksamen.Startup.Config;

public interface Grid {
    Grid drawOwnGrid(Player player);
    Grid drawOpponentGrid(Player opponent);
    void setGridSize(int size);
    Grid createGrid();
    int getGridSize();
    Cell[][]  getCellsonGrid();
    void setConfig(Config c);
}


