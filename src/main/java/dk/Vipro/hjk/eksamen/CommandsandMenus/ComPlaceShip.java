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

    public ComPlaceShip(Config config) {
        this.config = config;
    }

    @Override
    public void execute() {
        config.game().listPlayers();
        Player player = config.game().getPlayer(config.MI().getInteger("Which Player wants to place ship?\n(Input player number)"));
       if (player != null) {
           ArrayList<Ship> unplaced = player.getMyUnplacedShips();
           if (!unplaced.isEmpty()) {
               ListUnplacedShips(unplaced);
               Ship ship = getShip(unplaced);
               getDirection();
               setDirection();
               String startCell = config.MI().getInput("StartCell");
               if (startCell.isEmpty()) {
                   config.MO().send("No input\n");
               } else if (ship != null && player != null && !startCell.isEmpty()) {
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
        config.MO().send();
    }
    private Ship getShip(ArrayList <Ship> unplaced) {
        String str;
        Ship ship = null;
        boolean stop= false;
        while(stop == false) {

            str = config.MI().getInput("Shiptype to place");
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
    private void setDirection(){
        String direction = config.MI().getInput("Direction for ship-placement, (h)orizontal or (v)ertical?");
        if (direction.equals("h")) {
            config.MO().send("Direction set to horizontal");
            horizontal = true;
        }
        else if (direction.equals("v")) {
            config.MO().send("Direction set to vertical");
            horizontal = false;
        }
        else {
            config.MO().send("Invalid direction input)");
        }
    }

    private boolean getDirection(){

        return horizontal;
    }
}
