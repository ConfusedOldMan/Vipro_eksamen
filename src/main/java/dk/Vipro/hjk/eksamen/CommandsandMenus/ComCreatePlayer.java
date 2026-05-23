package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Players.HumanInput;
import dk.Vipro.hjk.eksamen.Players.HumanOutput;
import dk.Vipro.hjk.eksamen.Players.HumanPlayer;
import dk.Vipro.hjk.eksamen.Startup.Config;


public class ComCreatePlayer extends Node implements Command {
    private Config config;
    String name = "Create Player";
    String shortcut = "CP";

    public ComCreatePlayer(Config config) {
        this.config = config;
    }

    @Override
    public void execute() {
        if (config.game().checkPlayers()) {
            String type = getType();
            if (type.equalsIgnoreCase("Human")) {
                createHumanPlayer();
            }

            else if (type.equalsIgnoreCase("Computer")) {
                IO.println("Creating Computer - Placeholder");

            } else if (type.equalsIgnoreCase("exit")) {

            }
        }

    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getShortcut() {
        return this.shortcut;
    }


    private String getType() {

        String type = null;
        while (type == null) {

            String temp = config.MI().getInput("Human or Computer ?\n(Exit to go back)");
            if (temp.equalsIgnoreCase("Human")) {
                type = temp;
            } else if (temp.equalsIgnoreCase("Computer")) {
                type = temp;
            } else if (temp.equalsIgnoreCase("exit")) {
                type = temp;
            }

        }
        return type;
    }

    private void createHumanPlayer() {
        HumanPlayer humanPlayer = new HumanPlayer(this.config);
        humanPlayer.setName(config.MI().getInput("Input player name"));
        humanPlayer.setPlayerships();
        humanPlayer.setPlayerGrid();
        humanPlayer.setPlayerInterface(new HumanInput(this.config), new HumanOutput(this.config));
        config.sb().append("Player " + humanPlayer.getName() + " Created");
        config.MO().send();
        humanPlayer.getOwnGrid().drawOwnGrid(humanPlayer);
        config.game().addPlayer(humanPlayer);
    }
}
