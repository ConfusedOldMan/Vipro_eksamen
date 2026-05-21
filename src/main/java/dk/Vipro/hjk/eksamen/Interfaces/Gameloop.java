package dk.Vipro.hjk.eksamen.Interfaces;

public interface Gameloop {
    Boolean fireShot(Cells cell);
    boolean checkPlayers();
    void addPlayer(Player player);
    void clearBoard();
    void playGame();
    void playerStatus(Player player);
    Player getPlayer(int player);
    void listPlayers();

}
