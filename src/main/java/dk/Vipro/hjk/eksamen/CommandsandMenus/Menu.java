package dk.Vipro.hjk.eksamen.CommandsandMenus;

import dk.Vipro.hjk.eksamen.Interfaces.Command;
import dk.Vipro.hjk.eksamen.Interfaces.Menus;
import dk.Vipro.hjk.eksamen.Startup.Config;

import java.util.ArrayList;

public class Menu extends Node implements Menus {
    private Config config;
    private final String name;
    private ArrayList<Node> children = new ArrayList<>();

    Menu(String name, Config config) {
        this.name = name;
        this.config = config;
    }

    @Override
    public String listCommands() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(name).append(":\n");
        if (children.isEmpty()) {
           stringBuilder.append("Menu is empty");
        }
        else
           for (Node node : children){
               if (node instanceof Command){
               stringBuilder.append(node.getName()+"("+node.getShortcut()+")");
               if (node != children.getLast()) {
                   stringBuilder.append("\n");
               }
               }
            }
        return stringBuilder.toString();
    }

    @Override
    public void getCommand() {
        String command = config.MI().getInput("Type Command or shortcut.\nReady.");
        command = command.toLowerCase();

        if (command.isEmpty()) {
            config.MO().send("No Input?");
            return;
        }
        if (command.matches("\\w{1}\\d{1}")) {
            config.MO().send(config.sb().append("Takes shot at "+command).toString());
            return;
        }
        for (Node node : children) {
            if (node instanceof Command && (node.getShortcut().toLowerCase().equals(command) || node.getName().toLowerCase().equals(command))) {
                config.MO().send(config.sb().append(node.getName()).toString());
                Command c = (Command) node;
                c.execute();
                return;
            }
        }

        config.MO().send("?SYNTAX ERROR");

    }

    @Override
    public void addCommand(Command command) {
        children.add((Node) command);
        //sb.append("Adding Command: "+command.getName());

    }

    @Override
    public void addMenu(Menus menu) {
        this.children.add((Node) menu);
        //sb.append("Adding Menu: "+Menu.getName());

    }

    @Override
    public String getName() {
        return this.name;
    }



    @Override
    public String getShortcut() {
        char x = this.getName().charAt(0);
        char y = this.getName().charAt(this.getName().indexOf(" ")+1);
        String temp = String.valueOf(x)+String.valueOf(y);
        return temp;
    }
}