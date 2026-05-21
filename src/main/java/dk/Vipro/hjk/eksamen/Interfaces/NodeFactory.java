package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.CommandsandMenus.Menu;
import dk.Vipro.hjk.eksamen.CommandsandMenus.Node;
import dk.Vipro.hjk.eksamen.Startup.Config;

public interface NodeFactory {
    Menu createMenu(String name);
    Command createCommand(String type);
    Command createCommand(String type, Menu menu);
    String getStatus();
    //void addChild(Node child);


}
