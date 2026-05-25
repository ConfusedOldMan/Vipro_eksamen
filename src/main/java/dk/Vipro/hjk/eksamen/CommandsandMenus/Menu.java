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
        config.sb().append("\u001b[36m").append(name).append(":\n").append("\u001b[0m");
        if (children.isEmpty()) {
           config.sb().append("Menu is empty");
        }
        else
           for (Node node : children){
               if (node instanceof Command){
               config.sb().append(node.getName()+"("+node.getShortcut()+")");
               if (node != children.getLast()) {
                   config.sb().append("\n");
               }
               }
            }
        return config.sb().toString();
    }

    @Override
    public void getCommand() {
        String command = config.MI().getInput("\nType Command or shortcut.\nReady.");
        command = command.toLowerCase();

        if (command.isEmpty()) {
            config.MO().send("\nNo Input?\n");
            return;
        }
        if (command.matches("\\D{1}\\d{1,2}")) {
            if (config.game().getGameState()) {
                //config.MO().send(config.sb().append("Takes shot at " + command).toString());
                config.game().fireShot(command.toString());
                return;
            }
            else {
                config.MO().send("\nGame hasn't started yet, hold your fire!\n");
                return;
            }

        }
        for (Node node : children) {
            if (node instanceof Command && (node.getShortcut().toLowerCase().equals(command) || node.getName().toLowerCase().equals(command))) {
                config.MO().send(config.sb().append(node.getName()).toString());
                Command c = (Command) node;
                c.execute();
                return;
            }
        }

        config.MO().send("\u001B[31m"+"?SYNTAX ERROR\n"+"\u001B[0m");

    }

    @Override
    public void addCommand(Command command) {
        children.add((Node) command);

    }

    @Override
    public void addMenu(Menus menu) {
        this.children.add((Node) menu);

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