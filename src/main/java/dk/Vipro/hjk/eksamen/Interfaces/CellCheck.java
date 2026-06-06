package dk.Vipro.hjk.eksamen.Interfaces;


import dk.Vipro.hjk.eksamen.Startup.Config;
//Checks if cells are valid for various situations(on grid, already occupied, already shot)

public interface CellCheck {
   boolean isCellOnGrid(Grid grid, String cell);
   boolean isCellAlreadyOccupied(Grid grid, String cell);
   boolean isCellAlreadyShot(Grid grid, String cell);
   boolean CellShot(Grid grid, String cell);
   void setConfig(Config c);
   int getRow(Grid grid, String cell);
   int getCol(Grid grid, String cell);
}
