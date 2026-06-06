package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Board.Cell;

//Interface for the gameloop. Har various methods dealing with the gameloop, firing at opponent, checking ship status, checking player status
public interface Gameloop {
    Boolean fireShot(String cell);
    boolean checkPlayers();
    void addPlayer(Player player);
    void clearBoard();
    void playGame();
    boolean playerStatus();
    Player getPlayer(int player);
    void listPlayers();
    void setGameState();
    boolean getGameState();
    Player getCurrentPlayer();
    Player getOtherPlayer();
    Player setCurrentPlayer(int player);
    void shipTakesDamage(Cell cell);
    void listFloatingships();
    boolean doesOpponentHaveFloatingShips(Player player);

}
