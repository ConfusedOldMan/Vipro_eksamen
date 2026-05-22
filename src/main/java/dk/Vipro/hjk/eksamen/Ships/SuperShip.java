
package dk.Vipro.hjk.eksamen.Ships;

import dk.Vipro.hjk.eksamen.Board.Cell;
import dk.Vipro.hjk.eksamen.Board.CellChecker;
import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;


import java.util.ArrayList;

abstract class SuperShip implements Ship {

    private Config config;
    private String type;
    private ArrayList<Cells> position = new ArrayList<>();
    private int damage;
    private int size;

    SuperShip(Config config) {
        this.config = config;

    }


    @Override
    public int getDamage() {
        return this.damage;
    }

    @Override
    public ArrayList<Cells> getPos() {
        return this.position;
    }

    //Checks Startcell, if not ok, exits
    // If ok, then adds ship horizontally or vertically depending on boolean
    @Override
    public void setPos(Player player, String Startcell, boolean horizontal) {
        CellChecker cc = new CellChecker(this.config);
        Cell cells[][] = player.getOwnGrid().getCellsonGrid();
        //Checks if startcell is on grid and unoccupied, is ready adds startcell to "position" arraylist
        if (!cc.isCellAlreadyOccupied(player.getOwnGrid(), Startcell)) {
            for (int i = 0; i < cells.length-1; i++) {
                for (int j = 0; j < cells[i].length - 1; j++) {
                    Cell temp = cells[i][j];
//                    System.out.println("Startcell:"+Startcell + " temp.getlocation():"+temp.getLocation());
                    if (Startcell.equalsIgnoreCase(temp.getLocation())) {
                        //System.out.println("i"+i + "" +"j"+j);//testing only
                        position.add(temp);
                        updateCellWithShip(false);
                    }
                }
            }

            if (horizontal) {
                addHorizontal(cc, player.getOwnGrid().getCellsonGrid(), player);

            }
            if (!horizontal) {
                addVertical(cc, cells, player);
            }
            if (!position.isEmpty()) {
                printPosition();
            }
            player.getOwnGrid().drawOwnGrid(player);





        }
        System.out.println();
    }
    //Translates cellname to a "row" in cell[][] array
    private int convertStringCellToRowPos(String cell) {
        int temp = cell.charAt(1) - 48;
        //System.out.println("convertStringCellToRowPos"+temp);
        return cell.charAt(1) - 48;
    }
    //Translates cellname to a "collum" in cell[][] array
    private int convertStringCellToColPos(String cell) {
        int temp =cell.toUpperCase().charAt(0)-64;
        //System.out.println("convertStringCellToColPos"+temp);
        return cell.toUpperCase().charAt(0)-64;
    }

    //Adds ship horizontally to cells/grid, checks if cell is already occupied
    private void addHorizontal(CellChecker cc, Cell cells[][], Player player) {
        int count = this.getSize()-1;
        //System.out.println("count"+count);
        int r = convertStringCellToRowPos(position.get(0).getLocation());
        int c = convertStringCellToColPos(position.get(0).getLocation());
        //System.out.println("r"+r+" c"+c);
        //System.out.println("position.get(0).getLocation()"+position.get(0).getLocation());
        for (int i = 0; i < count; i++) {

            if (!cc.isCellAlreadyOccupied(player.getOwnGrid(), cells[r][c+1+i].getLocation() )) {
          //      System.out.println(cells[r][c+1+i].getLocation());
                position.add(cells[r][c + 1 + i]);
            //    System.out.println("position.getLast().getLocation()"+position.getLast().getLocation());
                updateCellWithShip(false);
            }
            else {
                //config.MO().send("Cell "+cells[r][c+1+i].getLocation()+" not on Grid or already occupied.\n"+this.getType()+" has not been placed.");
                config.MO().send(this.getType()+" has not been placed.");
                updateCellWithShip(true);
                break;
            }

        }
    }
    //Adds ship vertically to cells/grid, checks if cell is already occupied
    //TODO doesnt work yet
    private void addVertical(CellChecker cc, Cell cells[][], Player player) {
        int count = this.getSize() - 1;
        System.out.println("count"+count);
        int r = convertStringCellToRowPos(position.get(0).getLocation());
        int c = convertStringCellToColPos(position.get(0).getLocation());
        System.out.println("r"+r+" c"+c);
        System.out.println("position.get(0).getLocation()"+position.get(0).getLocation());
        for (int i = 0; i < count; i++) {

            if (!cc.isCellAlreadyOccupied(player.getOwnGrid(), cells[r + 1 + i][c].getLocation())) {
                System.out.println(cells[r+1+i][c].getLocation());
                position.add(cells[r + 1 + i][c]);
                System.out.println("position.getLast().getLocation()"+position.getLast().getLocation());
                updateCellWithShip(false);
            } else {
                //config.MO().send("Cell "+cells[r + 1 + i][c].getLocation()+" not on Grid or already occupied.\n"+this.getType()+" has not been placed.");
                config.MO().send(this.getType() + " has not been placed.");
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
//TODO Can this work, using switch on superclass, instead of naming on the subclass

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

}

