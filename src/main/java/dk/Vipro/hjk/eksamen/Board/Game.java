package dk.Vipro.hjk.eksamen.Board;

import dk.Vipro.hjk.eksamen.Interfaces.*;

import dk.Vipro.hjk.eksamen.Players.HumanInput;
import dk.Vipro.hjk.eksamen.Players.ScriptInput;
import dk.Vipro.hjk.eksamen.Startup.Config;

import static java.lang.StrictMath.*;

public class Game implements Gameloop {
    public Player[] playerlist = new Player[2];
    double turn = 1;
    Config config;
    boolean gamestarted = false;
    private int currentplayer = 0;

    public Game(Config config) {
        this.config = config;
    }
//TODO something is not working with turn switching - switches turn even if selecting already shot cell
// End game doesnt work either
    //Primary method for a player turn. Takes a cell input from command menu. Checks if cell is on grid, previously shot at
    //and if it has a ship. Calls setStatus on cell and ShipTakesDamage if a hit, otherwise calls setStatus on cell.
    @Override
    public Boolean fireShot(String cell) {
        Grid otherplayersgrid = getOtherPlayer().getOwnGrid();

        if (config.cc().isCellOnGrid(otherplayersgrid, cell)) {
            Cell hit = otherplayersgrid.getCellsonGrid()[config.cc().getRow(otherplayersgrid, cell)][config.cc().getCol(otherplayersgrid, cell)];

            if (!config.cc().isCellAlreadyShot(otherplayersgrid, cell)) {

                if (config.cc().isCellAlreadyOccupied(otherplayersgrid, cell)) {
                    config.sb().append("Takes shot at "+cell.toUpperCase() + "... It was a hit!\n");
                    hit.setStatus('*');
                    shipTakesDamage(hit);
                    config.MO().send();

                }
                else {
                    config.MO().send("Takes shot at "+cell.toUpperCase() + "... It was a miss.");
                    hit.setStatus('0');
                }
                this.turn = this.turn + 0.5;

            }
        }
        if (!doesOpponentHaveFloatingShips(getOtherPlayer())) {
            //this.turn++;
            this.currentplayer = (currentplayer + 1) % playerlist.length;
        }
        else {
            config.setMI(new HumanInput(this.config));
            config.sb().append(getOtherPlayer().getName()+" has no floating ships left! All has been sunk by "+getCurrentPlayer().getName()+"!\n\n");
            config.sb().append("The battle was over in "+getTurnNum()+" turns\n\n"+"\u001B[35m"+"Congratulations ");
            config.sb().append(getCurrentPlayer().getName()+" on your victory!"+"\u001B[0m");
            config.MO().send();
        }
        config.MI().getInput("Press enter to continue");
        return true;

    }

    @Override
    public boolean checkPlayers() {//Checks if the array of 2 players is full
        boolean space;
        if (playerlist[0] == null) {
            config.sb().append("Creating player 1");
            space = true;
        }
        else if (playerlist[1] == null) {
            config.sb().append("Creating player 2");
            space = true;
        }
        else {
            config.sb().append("All players are created");
            space = false;
        }
        config.MO().send();
        return space;
    }

    @Override
    public void addPlayer(Player player) {//add player to playerlist array, if not full
        if (checkPlayers()) {
                if (playerlist[0] == null) {
                    playerlist[0] = player;
                }
                else {
                    playerlist[1] = player;
                }
        }
    }


    @Override
    public void clearBoard() {//Clears players, grids etc, make ready for new game

    }
//This is executed from Begin Game command. Checks if all players are created and all their ships are placed.
//Then set gamestate to gamestarted = true. Game keeps looping until one player has run out of floating ships.
    @Override
    public void playGame() {
        if (playerStatus()) {
            setGameState();
            currentplayer = 0;

            config.setCurrent(config.gm());

            while (gamestarted) {
                config.current().listCommands();
                config.sb().append("\nThis is turn "+getTurnNum()+"\n"+playerlist[currentplayer].getName() + ", take your shot!");
                //listFloatingships();
                config.sb().append(" (Type cell to shoot)\n");

                config.MO().send();
                config.setMI(getCurrentPlayer().getIn());
                config.current().getCommand();


                //TODO check ship has run out of unshot cells. Loop over ships and loop each ships cells? How to remember ships is sunk? Getfloating() ships? - ok
                //TODO If null then game over?
                //TODO also get turn counter and switchturns  - ok

            }
        }




        System.out.println("Game not started");
    }

    //Are players ready to begin game? Both players created, all ships placed
    @Override
    public boolean playerStatus() {
        boolean ready = false;
        if (!checkPlayers()) {
            for (int i = 0; i < playerlist.length; i++) {
                if (playerlist[i].getMyUnplacedShips().isEmpty()) {
                    ready = true;
                }
                if (playerlist[i].getIn() instanceof ScriptInput) {
                    playerlist[i].setPlayerInterface(config.MI(), config.MO());
                }
            }
        }
        return ready;
    }

    @Override
    public Player getPlayer(int player) {//Returns Player based on number
        if (player > playerlist.length || playerlist[player-1] == null) {
            config.MO().send("No such player");
            return null;}
        else return playerlist[player-1];
    }

    @Override
    public void listPlayers() {//List all created Players in game so far
        config.sb().append("Created players: \n");
        for (int i = 0; i < playerlist.length; i++) {

            if (playerlist[i]!= null) {
                int pnum = i+1;
                config.sb().append("Player "+pnum+" "+playerlist[i].getName()+"\n");
            }
        }
        config.MO().send();
    }

    @Override
    public void setGameState() {
        this.gamestarted = true;
    }

    @Override
    public boolean getGameState() {
        return this.gamestarted;
    }

    @Override
    public Player getCurrentPlayer(){//Returns the Player, who has the turn
        return playerlist[currentplayer];
    }

    @Override
    public Player getOtherPlayer() {//Returns the opponent Player
        if  (playerlist[0] == playerlist[currentplayer]) {
            return playerlist[1];
        }
        else return playerlist[0];
    }

    @Override
    public Player setCurrentPlayer(int player) {
        return null;
    }

    //Takes cell input and finds the ship, that is occupying that cell, increase ship dmg by 1.
    @Override
    public void shipTakesDamage(Cell cell) {
        for (Ship s : getOtherPlayer().getMyShips()) {
            for (Cells c : s.getPos()) {
                if  (c.equals(cell)) {
                    config.sb().append(s.getType()+" takes 1 damage.\n");
                    s.takeDamage();

                }
            }
        }
    }

    @Override
    public void listFloatingships() {//List Ships still in game
        config.sb().append("Opponents ships that are still floating: ");
        for (Ship s : getOtherPlayer().getMyFloatingShip()) {
            config.sb().append(s.getType() + " ");
        }
    }

    @Override
    public boolean doesOpponentHaveFloatingShips(Player player) {
        return getOtherPlayer().getMyFloatingShip().isEmpty();

    }

    private int  getTurnNum() {
        int turn = (int)this.turn;
        return turn;
    }
}
