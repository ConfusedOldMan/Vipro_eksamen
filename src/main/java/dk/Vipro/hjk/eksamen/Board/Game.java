package dk.Vipro.hjk.eksamen.Board;

import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Interfaces.Gameloop;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class Game implements Gameloop {
    public Player[] playerlist = new Player[2];
    int turn = 0;
    Config config;
    private int gridSize;
    boolean gamestarted = false;
    private int currentplayer;

    public Game(Config config) {
        this.config = config;
    }

    @Override
    public Boolean fireShot(Cells cell) {
        return null;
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

    @Override
    public void playGame() {
        if (playerStatus()) {
            gamestarted = true;
            currentplayer = 0;
        }
        config.setCurrent(config.gm());





        System.out.println("Game not started");
    }

    //Are players ready to begin game? Both players created, all ships placed
    @Override
    public boolean playerStatus() {
        boolean ready = false;
        if (checkPlayers()) {
            for (int i = 0; i < playerlist.length; i++) {
                if (playerlist[i].getMyUnplacedShips() == null) {
                    ready = true;
                }
            }
        }
        return ready;
    }



    @Override
    public Player getPlayer(int player) {
        if (player > playerlist.length || playerlist[player-1] == null) {
            config.MO().send("No such player");
            return null;}
        else return playerlist[player-1];

    }

    @Override
    public void listPlayers() {
        config.sb().append("Created players: \n");
        for (int i = 0; i < playerlist.length; i++) {

            if (playerlist[i]!= null) {
                int pnum = i+1;
                config.sb().append("Player "+pnum+" "+playerlist[i].getName()+"\n");
            }
        }
        config.MO().send();
    }

}
