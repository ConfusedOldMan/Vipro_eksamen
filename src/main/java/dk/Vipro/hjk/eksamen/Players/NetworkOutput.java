package dk.Vipro.hjk.eksamen.Players;

import dk.Vipro.hjk.eksamen.Interfaces.Output;
import dk.Vipro.hjk.eksamen.Interfaces.Player;
import dk.Vipro.hjk.eksamen.Startup.Config;

import javax.net.ssl.SSLSocket;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class NetworkOutput implements Output {
    String status = "Network Output is ready";
    private Config config;
    private SSLSocket host;
    private PrintWriter out = null;

    public NetworkOutput(Config config) {
        this.config = config;
        setHost();
        createOutStream();
    }

    Player player;

    @Override
    public String getStatus() {
        return this.status;
    }

    @Override
    public void send(String message) {
        out.println(message+"\u001B[0m");

        if (config.sb().length() != 0) {
            config.sb().delete(0, config.sb().length());
        }
    }

    @Override
    public void send() {
        send(config.sb().toString());
    }

    @Override
    public void setConfig(Config c) {
        this.config = c;
    }

    @Override
    public void setPlayer(Player p) {
        this.player = p;
    }

    public void setHost() {
        this.host = config.NS().getHost();
    }


    private void createOutStream() {
        try {
            out = new PrintWriter(new OutputStreamWriter(host.getOutputStream(), StandardCharsets.UTF_8), true);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}