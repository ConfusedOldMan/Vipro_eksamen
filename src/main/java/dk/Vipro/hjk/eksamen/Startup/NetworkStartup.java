package dk.Vipro.hjk.eksamen.Startup;

import javax.net.ssl.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;

public class NetworkStartup {
    private KeyStore ks =null;
    private FileInputStream fis = null;
    private SSLServerSocketFactory sslf;
    private SSLServerSocket ss;
    private SSLContext SSLctx = null;
    private Config config;
    private SSLSocket host;
    private char[] pw;

    NetworkStartup(Config config) {
        this.config = config;
        createKeystore();
        createServerSocket();
    }

//Loading keystore, creating SSL context - remeber absolute filepath / password
    private void createKeystore(){
        try {
            ks = KeyStore.getInstance("PKCS12");
            char[] pw = Files.readString(Path.of("/pass/secrets")).trim().toCharArray();
            //FileInputStream fis = new FileInputStream("C:\\Users\\Cowsc\\Desktop\\Cloud\\Shared files\\server.jks");
            FileInputStream fis = new FileInputStream("/Cert/server.jks");
            ks.load(fis, pw);
            System.out.println("Keystore loaded");

            KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            kmf.init(ks, pw);
            pw = null;
            SSLctx = SSLContext.getInstance("TLS");
            SSLctx.init(kmf.getKeyManagers(), null, null);
            System.out.println("SSL Context ready");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void createServerSocket(){
        try {
            sslf = SSLctx.getServerSocketFactory();
            System.out.println("Protocol: "+SSLctx.getProtocol());
            ss = (SSLServerSocket) sslf.createServerSocket (1234);

        } catch (Exception e) {
            System.out.println(e);
        }

    }
    public SSLSocket getHost() {
        return host;

    }

    public void serverListen(){
        try {
            System.out.println("Server is waiting");
            host = (SSLSocket) ss.accept();
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }
}
