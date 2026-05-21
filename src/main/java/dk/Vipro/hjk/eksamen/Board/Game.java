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

    }

    @Override
    public void playerStatus(Player player) {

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
                config.sb().append("Player "+pnum+" "+playerlist[i].getName());
            }
        }
        config.MO().send();


    }

}
