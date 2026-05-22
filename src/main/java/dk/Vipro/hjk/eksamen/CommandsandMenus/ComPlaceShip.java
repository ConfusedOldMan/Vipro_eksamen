package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Ships.Battleship;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class ComPlaceShip extends Node implements Command {
    private Config config;
    String name = "Place Ship";
    String shortut = "PS";

    public ComPlaceShip(Config config) {
        this.config = config;
    }

    @Override
    public void execute() {
        config.game.listPlayers();
        Player player = config.game.getPlayer(config.MI().getInteger("Which Player wants to place ship?\n(Input player number)"));

        ArrayList <Ship> unplaced = player.getMyUnplacedShips();
        if (!unplaced.isEmpty()) {
            ListUnplacedShips(unplaced);
            Ship ship = getShip(unplaced);
            boolean horizontal = false;
            if (ship != null && player != null) {
                player.getOwnGrid().drawOwnGrid(player);
                ship.setPos(player, config.MI().getInput("StartCell"), horizontal);
            }
        }
        else config.MO().send("All ships have been placed for player " + player.getName());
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
}
