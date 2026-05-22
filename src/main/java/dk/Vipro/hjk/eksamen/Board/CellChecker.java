package dk.Vipro.hjk.eksamen.Board;

import dk.Vipro.hjk.eksamen.Interfaces.CellCheck;
import dk.Vipro.hjk.eksamen.Interfaces.Grid;
import dk.Vipro.hjk.eksamen.Startup.Config;


// cells status O cell has not been shot at, Ø cell has been shot at but was empty, * cell is shot at and hit a ship,
// Ship Letters " C = carrier 1-6, B = battleship 1-5, D = destroyer, S = submarine

public class CellChecker implements CellCheck {
    int row;
    int col;
    private Config config;

    public CellChecker(Config config) {
        this.config = config;
    }

    @Override
    public boolean isCellPlaceable(Grid grid, String cell) {
        boolean result = false;
        result = isCellOnGrid(grid, cell);

        return false;
    }

    @Override
    public boolean isCellOnGrid(Grid grid, String cell) {
        boolean result = false;
        Cell cellsOnGrid[][] = grid.getCellsonGrid();
        CellConversion(cell);
        if (this.row < cellsOnGrid.length && this.col < cellsOnGrid[0].length && this.row > 0 && this.col > 0)   {
            result = true;
            //IO.println("from 'isCellOnGrid' is cell on grid " + this.row +", "+ this.col+" "+result);
            //IO.println(cell.toUpperCase()+" is on the Grid");

        }
        else {
            //IO.println("from 'isCellOnGrid' is cell on grid " + this.row +", "+ this.col+" "+result);
            //IO.println(cell.toUpperCase()+" is not on the Grid");
            config.MO().send(cell.toUpperCase() + " is not on the Grid");

        }
        this.row = -1;
        this.col = -1;
        return result;
    }

    @Override
    public boolean isCellAlreadyOccupied(Grid grid, String cell) {
        boolean result = false;
        Cell cellsOnGrid[][] = grid.getCellsonGrid();
        if (isCellOnGrid(grid, cell)){
            CellConversion(cell);
            char status = cellsOnGrid[this.row][this.col].getStatus();
            switch (status) {
                case '*', 'C', 'B', 'D', 'S' -> {
                    result = true;
                    //IO.println(cell.toUpperCase()+" is already occupied");
                    config.MO().send(cell.toUpperCase()+" is already occupied");

                }
                case 'O', 'Ø', 'q' -> result = false;
                default -> result = false;
            }
        }

        return result;
    }



    @Override
    public boolean isCellAlreadyShot(Grid grid, String cell) {
        boolean result = false;
        Cell cellsOnGrid[][] = grid.getCellsonGrid();
        if (isCellOnGrid(grid, cell)) {
            CellConversion(cell);
            char status = cellsOnGrid[this.row][this.col].getStatus();
            if (status == '*' || status == 'Ø'){
                result = true;
                //IO.println("You have already fired at "+cell.toUpperCase());
                config.MO().send("You have already fired at "+cell.toUpperCase());
            }
        }
        return result;
    }

    @Override
    public boolean CellShot(Grid grid, String cell) {
        return false;
    }

    @Override
    public void setConfig(Config c) {
        this.config = c;
    }

    private void CellConversion(String cell) {
        this.col = cell.toUpperCase().charAt(0)-64;
        this.row = cell.charAt(1)-48;
        if (cell.length()>2) {
            this.row = this.row+9+cell.charAt(2)-48;}
        //IO.println("From 'CellConversion'"+this.row+" "+this.col);
        return;
    }

}
