package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Input;
import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Interfaces.Ship;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.Random;

public class ComputerInput implements Input {
    private Config config;
    public final String Status = "ComputerInput is ready";
    Output cout;
    Player player;
    String lastdirection;

    public ComputerInput(Config config) {
        this.config = config;
    }

    @Override
    public String getInput(String prompt) {
        player.getOut().send(prompt);
        String result = "I don't understand the question :)";
        if (prompt.toLowerCase().indexOf("startcell") != -1) {
            result = getCell();
        }
        else if (prompt.toLowerCase().indexOf("shiptype") != -1) {
            result = getShip();
        }
        else if (prompt.toLowerCase().indexOf("name") != -1) {
            result = setName();
        }
        else if (prompt.toLowerCase().indexOf("direction") != -1) {
            result = getDirection();
        }
        else if (prompt.toLowerCase().indexOf("ready") != -1) {
            result = getCell();
        }
        else if (prompt.toLowerCase().indexOf("continue") != -1) {
            result = "";
        }
        player.getOut().send(result);
        return result;
    }

    @Override
    public String getInput() {
        return "Blank prompt";
    }

    @Override
    public Integer getInteger(String promt) {
        return 100;
    }

    @Override
    public String getStatus() {
        return this.Status;
    }

    @Override
    public void setConfig(Config c) {
        this.config = c;

    }

    @Override
    public void setInput(String input) {
    }

    @Override
    public void setPlayer(Player p) {
        this.player = p;
    }

    private String getShip(){
        String ship = player.getMyUnplacedShips().getFirst().getType();
        return ship;
    }
//Gets random cell
    private String getCell(){
    Random rand = new Random();
    String cell = "";
        while (cell.equalsIgnoreCase("")) {
            int r = rand.nextInt(config.getGridsize()-1);
            int c = rand.nextInt(config.getGridsize()-1);

            if (config.game().getGameState()) {// is game started, then check if cell is already shot, else return random cell
                cell = shootCell(r, c);
//                if (config.cc().isCellAlreadyShot(config.game().getOtherPlayer().getOwnGrid(), config.game().getOtherPlayer().getOwnGrid().getCellsonGrid()[r][c].getLocation())) {
//                    gotcell = false;
//                }
//                else {
//                    System.out.println("cell chosen: "+config.game().getOtherPlayer().getOwnGrid().getCellsonGrid()[r][c].getLocation());
//                    gotcell = true;
//                    cell = config.game().getOtherPlayer().getOwnGrid().getCellsonGrid()[r][c].getLocation();
//                }
//
            }
            else {
//                if (config.cc().isCellAlreadyOccupied(player.getOwnGrid(), player.getOwnGrid().getCellsonGrid()[r][c].getLocation())){
//                    gotcell = false;
//                }
//                else {
//                    gotcell = true;
//                    System.out.println("cell chosen: "+player.getOwnGrid().getCellsonGrid()[r][c].getLocation());
//                    cell =  player.getOwnGrid().getCellsonGrid()[r][c].getLocation();
//                       }
                    cell = placeShipCell(r, c);
            }
        }
        return cell;
    }

    private String getDirection() {
        Random rand = new Random();
        boolean direction = rand.nextBoolean();
        if(direction){
            lastdirection = "h";
            return lastdirection;
        }
        else{
            lastdirection = "v";
            return lastdirection;
        }

    }

    private String setName() {
        Random rand = new Random();
        switch (rand.nextInt(4)) {
            case 0:
                return "Skynet";
            case 1:
                return "HAL9000";
            case 2:
                return "Ultron";
            case 3:
                return "Agent Smith";
            default:
                return "C64";
        }
    }

    private String shootCell(int r, int c) {
        String cell;
        if (config.cc().isCellAlreadyShot(config.game().getOtherPlayer().getOwnGrid(), config.game().getOtherPlayer().getOwnGrid().getCellsonGrid()[r][c].getLocation())) {
        cell = "";
        }
        else {
            System.out.println("cell chosen: "+config.game().getOtherPlayer().getOwnGrid().getCellsonGrid()[r][c].getLocation());
            cell = config.game().getOtherPlayer().getOwnGrid().getCellsonGrid()[r][c].getLocation();
        }
    return cell;
    }

    private String placeShipCell(int r, int c) {
        String cell;
        if (config.cc().isCellAlreadyOccupied(player.getOwnGrid(), player.getOwnGrid().getCellsonGrid()[r][c].getLocation())){
            cell = "";
        }
        else if (lastdirection.equals("v") && (r+player.getMyUnplacedShips().getFirst().getSize()) > player.getOwnGrid().getCellsonGrid().length) {
            cell = "";
        }
        else if (lastdirection.equals("h") && player.getMyUnplacedShips().getFirst().getSize() > player.getOwnGrid().getCellsonGrid()[r].length) {
            cell = "";
        }
        else {

            System.out.println("cell chosen: "+player.getOwnGrid().getCellsonGrid()[r][c].getLocation());
            cell =  player.getOwnGrid().getCellsonGrid()[r][c].getLocation();
        }
        return cell;
    }

}
