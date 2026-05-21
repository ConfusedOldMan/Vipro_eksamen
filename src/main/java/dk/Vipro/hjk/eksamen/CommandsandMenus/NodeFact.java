package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Interfaces.NodeFactory;
import dk.Vipro.hjk.eksamen.Startup.Config;


public class NodeFact implements NodeFactory {
    String status = "NodeFactory is ready";
    private Config config;
    public NodeFact(Config config) {
        this.config = config;
    }

    @Override
    public Menu createMenu(String name) {
        Menu menu = new Menu(name, this.config);
        //sb.append("Menu created: "+menu.getName()+"\n");
        return menu;
    }
//Create command instance based on input, except change menu, which uses overloaded method below
    @Override
    public Command createCommand(String type) {
        Command command;
        switch (type) {
            case ("CBG") ->command  = new ComBeginGame(config);
            case ("CCM") ->command  = new ComChangeMenu(config);
            case ("CCP") ->command  = new ComCreatePlayer(config);
            case ("CE")  ->command  = new ComExit(config);
            case ("CPS") ->command  = new ComPlaceShip(config);
            case ("CRS") ->command  = new ComRotateShip(config);
            case ("CTT") ->command  = new ComTakeTurn(config);
            case ("CDP") ->command  = new ComDeletePlayer(config);
            default -> command = null;
        }
        //IO.println("Command created: "+command.getName());
        //sb.append("Command created: "+command.getName()+"\n");
       return command;

    }
    //Overloaded create command method to create "change menu" command that takes extra parameter(target menu)
    public Command createCommand(String type, Menu menu) {
        ComChangeMenu command = new ComChangeMenu(config);
        command.setMenu(menu);
        return command;
    }


    @Override
    public String getStatus() {
        return this.status;
    }

}
