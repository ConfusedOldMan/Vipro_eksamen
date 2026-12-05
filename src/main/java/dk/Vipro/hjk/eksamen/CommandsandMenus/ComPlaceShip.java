package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class ComPlaceShip extends Node implements Command {
    private Config config;
    String name = "Place Ship";
    String shortut = "PS";
    boolean horizontal = false;
    Player player;
    public ComPlaceShip(Config config) {
        this.config = config;
    }


    //place ship command, select player, lists unplaced ships, get ship, get direct, get startcell
    // Checks if ship can fit on grid.
    @Override
    public void execute() {
        config.game().listPlayers();
        this.player = config.game().getPlayer(config.MI().getInteger("Which Player wants to place ship?\n(Input player number)"));

        if (player != null) {
           ArrayList<Ship> unplaced = player.getMyUnplacedShips();
           if (!unplaced.isEmpty()) {
               ListUnplacedShips(unplaced);
               Ship ship = getShip(unplaced);
               getDirection();
               setDirection();
               //String startCell = config.MI().getInput("StartCell");
               String startCell = player.getIn().getInput("StartCell - example 'a1'");
               if (startCell.isEmpty()) {
                   config.MO().send("No input\n");
               }
               else if (!startCell.matches("\\D{1}\\d{1,2}")) {
                   config.MO().send("Cell input must be in format a1");

               }
               else if (ship != null && player != null && !startCell.isEmpty() && config.cc().isCellOnGrid(player.getOwnGrid(),  startCell)) {
                   player.getOwnGrid().drawOwnGrid(player);
                   ship.setPos(player, startCell, horizontal);
               }
           } else config.MO().send("All ships have been placed for player " + player.getName());
       }
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getShortcut() {
        return this.shortut;
    }
//
    private void ListUnplacedShips(ArrayList <Ship> unplaced) {

        config.sb().append("List of unplaced ships:\n");
        for (int i = 0; i < unplaced.size(); i++){
            //System.out.println("ComPlaceShip.ListUnplacedShips");
                config.sb().append(unplaced.get(i).getType());
                config.sb().append("\n");
        }
        player.getOut().send();
    }
    private Ship getShip(ArrayList <Ship> unplaced) {
        String str;
        Ship ship = null;
        boolean stop= false;
        while(stop == false) {

            str = player.getIn().getInput("Shiptype to place");
            if (str.equals("exit")) {
                stop = true;

            }
            for (Ship list : unplaced) {

                if (list.getType().equalsIgnoreCase(str)) {
                    ship = list;
                    stop = true;
                }
            }
        }
        return ship;
    }
    private void setDirection() {
        boolean stop = false;
        while (stop == false) {
            String direction = player.getIn().getInput("Direction for ship-placement, (h)orizontal or (v)ertical?");
            if (direction.equals("h")) {
                player.getOut().send("Direction set to horizontal");
                horizontal = true;
                stop = true;
            } else if (direction.equals("v")) {
                player.getOut().send("Direction set to vertical");
                horizontal = false;
                stop = true;
            } else {
                player.getOut().send("Invalid direction input)");
            }
        }
    }
    private boolean getDirection(){

        return horizontal;
    }
}
