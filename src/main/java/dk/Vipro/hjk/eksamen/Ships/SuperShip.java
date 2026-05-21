
package dk.Vipro.hjk.eksamen.Ships;

import dk.Vipro.hjk.eksamen.Board.Cell;
import dk.Vipro.hjk.eksamen.Board.CellChecker;
import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;
//TODO Should be inherited to specific ships.
abstract class SuperShip implements Ship {

    private Config config;
    private String type;
    private ArrayList<Cells> position;
    private int damage;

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
        Cell firstCell;


        if (cc.isCellOnGrid(player.getOwnGrid(), Startcell)) {
            for (int i = 0; i < cells.length; i++) {
                for (int j = 0; j < cells[i].length; j++) {
                    Cell temp = cells[i][j];
                    System.out.println(temp.getLocation());
                    if (Startcell.equalsIgnoreCase(temp.getLocation())) {
                        firstCell = temp;
                        System.out.println(firstCell.getLocation());
                        System.out.println((temp.getLocation()));
                    }
                }
            }

            if (horizontal) {

            }


        }
    }
    private int convertStringCellToRowPos(String cell) {
        System.out.println("convertStringCellToRowPos");
        return cell.toUpperCase().charAt(0)-64;

    }

    private int convertStringCellToColPos(String cell){
        System.out.println("convertStringCellToColPos");
        return cell.charAt(1)-48;
    }

    // Use this to handle "off by one and 3 char cellnames.
//      this.row = cell.toUpperCase().charAt(0)-64;
//        this.col = cell.charAt(1)-48;
//        if (cell.length()>2) {
//        this.col = this.col+9+cell.charAt(2)-48;}



}

