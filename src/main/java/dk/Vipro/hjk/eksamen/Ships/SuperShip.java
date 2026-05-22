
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
        return null;
    }

    @Override
    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }

    @Override
    public void setPos(Player player, String Startcell, boolean horizontal) {
        CellChecker cc = new CellChecker(this.config);
        Cell cells[][] = player.getOwnGrid().getCellsonGrid();

        if (cc.isCellOnGrid(player.getOwnGrid(), Startcell)) {
            for (int i = 0; i < cells.length-1; i++) {
                for (int j = 0; j < cells[i].length - 1; j++) {
                    Cell temp = cells[i][j];
                    System.out.println(Startcell + temp.getLocation());
                    if (Startcell.equalsIgnoreCase(temp.getLocation())) {
                        System.out.println(i + "" + j);
                        position.add(temp);
                    }
                }
            }

            if (horizontal) {
                addHorizontal(cc, position.get(0).getLocation(), cells, player);
                printPosition();
            }






        }
    }

    private int convertStringCellToRowPos(String cell) {

        int temp =cell.toUpperCase().charAt(0)-64;
        System.out.println("convertStringCellToRowPos"+temp);
        return cell.toUpperCase().charAt(0)-64;

    }

        private int convertStringCellToColPos(String cell) {
        int temp = cell.charAt(1) - 48;
        System.out.println("convertStringCellToColPos"+temp);
        return cell.charAt(1) - 48;
    }
//TODO Combined cell checker for all checks in one.
        private void addHorizontal(CellChecker cc, String startCell, Cell cells[][], Player player) {
            int count = getSize()-1;
            int r = convertStringCellToRowPos(position.get(0).getLocation());
            int c = convertStringCellToColPos(position.get(0).getLocation());
            System.out.println(position.get(0).getLocation());
            for (int i = 0; i < count; i++) {
            if (cc.isCellOnGrid(player.getOwnGrid(), cells[convertStringCellToRowPos(position.get(0).getLocation())][i+1].getLocation())) {

                    position.add(cells[r][c + 1 + i]);
                    System.out.println(position.getLast().getLocation());
                }

            }
        }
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

    @Override
        public int getSize() {
        return this.size;
    }
    @Override
    public void setSize(String type) {
        switch(type) {
            case "Battleship":
                size = 5;
            case "Carrier":
                size = 6;
            case "Destroyer":
                size = 4;
            case "Submarine":
                size = 3;
        }

        return;
    }
    // Use this to handle "off by one and 3 char cellnames.
//      this.row = cell.toUpperCase().charAt(0)-64;
//        this.col = cell.charAt(1)-48;
//        if (cell.length()>2) {
//        this.col = this.col+9+cell.charAt(2)-48;}



}

