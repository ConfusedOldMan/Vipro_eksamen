package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Players.*;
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
                createComputerPlayer();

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
        Players player = new Players(this.config);
        player.setPlayerships();
        player.setPlayerGrid();
//        player.setPlayerInterface(new HumanInput(this.config), new HumanOutput(this.config));
        player.setPlayerInterface(config.MI(), config.MO());
        player.setName(player.getIn().getInput("Input player name"));
        config.sb().append("Player " + player.getName() + " Created");
        config.MO().send();
        //player.getOwnGrid().drawOwnGrid(player);
        config.game().addPlayer(player);
    }

    private void createComputerPlayer() {
        Players player = new Players(this.config);
        player.setPlayerships();
        player.setPlayerGrid();
        player.setPlayerInterface(new ComputerInput(this.config), new ComputerOutput(this.config));
        player.setName(player.getIn().getInput("Input player name"));
        config.sb().append("Player " + player.getName() + " Created");
        config.MO().send();
        //player.getOwnGrid().drawOwnGrid(player);
        config.game().addPlayer(player);
    }
}
