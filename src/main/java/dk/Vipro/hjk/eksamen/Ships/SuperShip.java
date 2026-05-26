
package dk.Vipro.hjk.eksamen.Ships;

import dk.Vipro.hjk.eksamen.Board.Cell;
import dk.Vipro.hjk.eksamen.Board.CellChecker;
import dk.Vipro.hjk.eksamen.Interfaces.CellCheck;
import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;


import java.util.ArrayList;

abstract class SuperShip implements Ship {

    private Config config;
    private String type;
    private ArrayList<Cells> position = new ArrayList<>();
    private int damage = 0;
    private int size;
    boolean sunk = false;

    SuperShip(Config config) {
        this.config = config;

    }


    @Override
    public boolean getStatus() {
        return this.sunk;
    }

    @Override
    public void takeDamage() {
        this.damage++;
        if (this.damage>= this.size){
            this.sunk = true;
            config.sb().append("Your opponents "+this.getType()+" is sinking!\n");
        }
    }

    @Override
    public ArrayList<Cells> getPos() {
        return this.position;
    }

    //Checks Startcell, if not ok, exits
    // If ok, then adds ship horizontally or vertically depending on boolean
    @Override
    public void setPos(Player player, String Startcell, boolean horizontal) {
        CellChecker cc = config.cc();
        Cell cells[][] = player.getOwnGrid().getCellsonGrid();
        //Checks if startcell is on grid and unoccupied, is ready adds startcell to "position" arraylist
        if (!cc.isCellAlreadyOccupied(player.getOwnGrid(), Startcell)) {

            for (int i = 0; i < cells.length; i++) {

                for (int j = 0; j < cells[i].length; j++) {
                    Cell temp = cells[i][j];

                    if (Startcell.equalsIgnoreCase(temp.getLocation())) {
                        position.add(temp);
                        updateCellWithShip(false);
                    }
               }
            }

            if (horizontal) {
                addHorizontal(cc, cells, player);

            }
            if (!horizontal) {
                addVertical(cc, cells, player);
            }
            if (!position.isEmpty()) {
                printPosition();
            }
            player.getOwnGrid().drawOwnGrid(player);
        }
        else {
            player.getOut().send(this.getType()+" has not been placed");
        }
        System.out.println();
    }

    //Adds ship horizontally to cells/grid, checks if cell is already occupied
    private void addHorizontal(CellChecker cc, Cell cells[][], Player player) {
        int count = this.getSize()-1;

        int r = cc.getRow(player.getOwnGrid(), position.get(0).getLocation());
        int c = cc.getCol(player.getOwnGrid(), position.get(0).getLocation());

        for (int i = 0; i < count; i++) {

            if ((c+1+i) < cells[c].length && !cc.isCellAlreadyOccupied(player.getOwnGrid(), cells[r][c+1+i].getLocation() )) {
                position.add(cells[r][c + 1 + i]);
                updateCellWithShip(false);
            }
            else {

                config.MO().send("The cell after "+position.getLast().getLocation()+" is outside the Grid.\n"+ this.getType()+" has not been placed.\n");
                updateCellWithShip(true);
                break;
            }

        }
    }
    //Adds ship vertically to cells/grid, checks if cell is already occupied
    private void addVertical(CellChecker cc, Cell cells[][], Player player) {
        int count = this.getSize() - 1;
        int r = cc.getRow(player.getOwnGrid(), position.get(0).getLocation());
        int c = cc.getCol(player.getOwnGrid(), position.get(0).getLocation());
        for (int i = 0; i < count; i++) {

            if (((r + 1 + i) < cells.length) && (!cc.isCellAlreadyOccupied(player.getOwnGrid(), cells[r + 1 + i][c].getLocation()))) {
                System.out.println(cells[r+1+i][c].getLocation());
                position.add(cells[r + 1 + i][c]);
                updateCellWithShip(false);
            } else {

                config.MO().send("The cell after "+position.getLast().getLocation()+" is outside the Grid.\n"+ this.getType()+" has not been placed.\n");
                updateCellWithShip(true);
                break;
            }

        }
    }




//Lists the cells the ship occupy
    private void printPosition() {
        config.sb().append(getType()+" is placed at: ");
        for (int i = 0; i < position.size(); i++) {
            config.sb().append(position.get(i).getLocation());
            if (i < position.size()-1) {
                    config.sb().append(", ");
                }
        }
        config.MO().send();
    }
//Updates cells with correct Char after ship has been placed or clears cell if overlapping
    private void updateCellWithShip(boolean clear){

        if (clear) {
            for (Cells i : position) {
                i.setStatus('O');
            }
            position.clear();
        }

        else {
            position.getLast().setStatus(this.getType().charAt(0));
            //System.out.println("position.getlast().getstatus()" + position.getLast().getStatus());
        }
    }

    @Override
        public int getSize() {
        return this.size;
    }

    //Set ship size based on shiptype.
    @Override
    public void setSize(String type) {
        switch(type) {
            case "Battleship":
                this.size = 5;
                break;
            case "Carrier":
                this.size = 6;
                break;
            case "Destroyer":
                this.size = 4;
                break;
            case "Submarine":
                this.size = 3;
                break;
        }

    }
//TODO Can this work, using switch on superclass, instead of naming on the subclass. this.getclass?

//    @Override
//    public void setType() {
//
//        switch (this) {
//            case Submarine -> this.type = "Submarine";
//            case Battleship -> this.type = "Battleship";
//            case Carrier -> this.type = "Carrier";
//            case Destroyer -> this.type = "Destroyer";
//            default -> this.type = "SuperShip";
//
//
//        }
//    }

    @Override
    public void setType(String type){
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }
// Former methods, can be deleted at some point
//    //Translates cellname to a "row" in cell[][] array
//    private int convertStringCellToRowPos(String cell) {
//        int temp = cell.charAt(1) - 48;
//        //System.out.println("convertStringCellToRowPos"+temp);
//        return cell.charAt(1) - 48;
//    }
//    //Translates cellname to a "collum" in cell[][] array
//    private int convertStringCellToColPos(String cell) {
//        int temp =cell.toUpperCase().charAt(0)-64;
//        //System.out.println("convertStringCellToColPos"+temp);
//        return cell.toUpperCase().charAt(0)-64;
//    }

}

