package dk.Vipro.hjk.eksamen.Board;
import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Grid;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;



public class Grids implements Grid {

    private Grids grid;
    private int size;
    private ArrayList<Cells> CellsOnGrid = new ArrayList<>();
    private Cell[][] gridArray;

    public Cell[][] returnTest(){
        return this.gridArray;
    }
    private Config config;

    public Grids(Config config) {
        this.config = config;
    }


    //Sæt tab mellem grid og skibe på samme linje?

    // stringbuilder til grids?
    @Override
    public Grids drawOwnGrid(Player player) {
        //IO.print("Own Grid: ");
        config.sb().append("Own Grid: ");
        drawGrid(gridArray, true);
        //IO.println();
        config.sb().append('\n');
        //IO.println("End of Draw own grid loop");
        config.sb().append("End of Draw own grid loop");
        config.MO().send();
        return this;
    }

    @Override
    public Grids drawOpponentGrid(Player opponent) {
        //IO.print("Opponents Grid: ");
        config.sb().append("Opponents Grid: ");
        drawGrid(gridArray, false);
//        IO.println();
        config.sb().append("\n");
//        IO.println("End of Draw opponent grid loop");
        config.sb().append("End of Draw opponent grid loop");
        config.MO().send();
        return this;
    }
//Text needs to go to stringbuilder sb
    @Override
    public void setGridSize(int size) {

            if (size > 25) {
                this.size = 1 + 25;
                config.sb().append("Max Grid size is 25, "+size+" is too large, setting grid size to 25");
            } else if (size < 4) {
                this.size = 1 + 4;
                config.sb().append("Min Grid size is 4, setting grid size to 4");


            } else {
                this.size = 1 + size;
                config.sb().append("Grid size is "+this.size);
            }
                gridArray = new Cell[this.size][this.size];

            config.MO().send();


    }

    //Tjek array size, if borders are to be displayed and ignored
    @Override
    public Grids createGrid() {
        //setGridSize(Integer.valueOf(config.MI().getInput("Grid size?")));
        setGridSize(config.getGridsize());
        if (this.size <1) {
            config.sb().append("Size is 0, Grid not created");
            config.MO().send();
            return this;
        }
        for (int r = 0; r < this.size; r++) {
            for (int c = 0; c < this.size; c++) {
                Cell cell = new Cell(r, c);
                setStartStatus(cell);
                cell.setNeighbours();
                gridArray[r][c] = cell;
//                IO.println(cell.getStatus());
                //IO.println(gridArray[i][j]);
            }
        }
        return this;
    }

    @Override
    public int getGridSize() {
        return size;
    }

    @Override
    public Cell[][] getCellsonGrid() {
        return gridArray;
    }

    @Override
    public void setConfig(Config c) {
        this.config = c;
    }

//Unicode for A = 65
//Unicide for 1 = 49


    private void setStartStatus(Cell cell) {

        if (cell.getr() == 0 && cell.getc() == 0) {
            cell.setStatus(' ');
        } else if (cell.getr() == 0) {
            int x = cell.getc() + 64;
            cell.setStatus((char) x);

        } else if (cell.getc() == 0) {
            int x = cell.getr() + 48;
            cell.setStatus('x');
        } else {
            cell.setStatus('O');
        }
    }

    private void drawGrid(Cell[][] gridArray, boolean own) {


        for (int r = 0; r < gridArray.length; r++) {
            //IO.println();
            config.sb().append("\n");
            for (int c = 0; c < gridArray[r].length; c++) {

                if (r == 0) {
                    printRow0(gridArray[r][c]);
                } else if (c == 0) {
                    printCol0(gridArray[r][c]);
                }else if (!own){
                    printOpponentCell(gridArray[r][c]);
                } else {
                    printCell(gridArray[r][c]);

                }
            }
        }
    }
    // cell 0,0 handles differently when printing
    private void printRow0(Cell cell) {
        if (cell.getr() == 0 && cell.getc() == 0) {
            //IO.print(" ");
            config.sb().append(" ");
        }
        printCell(cell);

    }

    // prints row integer instead of status for column 0, because status is char type.
    private void printCol0(Cell cell) {
        if (cell.getr() < 10) {
            config.sb().append(" ");
        }
        config.sb().append(cell.getr()+" ");

    }
    //if printing opponent cell that has part of a ship, but not been fired at, print as if cell is empty
    //else call regular printcell
    private void printOpponentCell(Cell cell) {
        if ((cell.getr() != 0) && (cell.getStatus() != 'O') && (cell.getStatus() != '*') && (cell.getStatus() != 216)) {
            //IO.print("O ");
            config.sb().append("O ");
        }
        else printCell(cell);
    }

    private void printCell(Cell cell) {
            //IO.print(cell.getStatus() + " ");
        if (cell.getStatus() != 'O' && cell.getr() != 0) {
            config.sb().append("\u001b[33m");
        }
        else config.sb().append("\u001b[0m");
        config.sb().append(cell.getStatus()+" ");
    }
}