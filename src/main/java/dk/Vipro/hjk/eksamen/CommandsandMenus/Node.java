package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Interfaces.Menus;

public abstract class Node //implements Menus, Command
 {
  abstract String getName();
  abstract String getShortcut();
}
