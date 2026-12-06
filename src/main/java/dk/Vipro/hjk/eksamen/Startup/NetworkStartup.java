package dk.Vipro.hjk.eksamen.Startup;

import javax.net.ssl.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyStore;

public class NetworkStartup {
    private KeyStore ks =null;
    private FileInputStream fis = null;
    private SSLServerSocketFactory sslf;
    private SSLServerSocket ss;
    private SSLContext SSLctx = null;
    private Config config;
    private SSLSocket host;

    NetworkStartup(Config config) {
        this.config = config;
        createKeystore();
        createServerSocket();
    }

//Loading keystore, creating SSL context - remeber absolute filepath / password
    private void createKeystore(){
        try {
            ks = KeyStore.getInstance("PKCS12");

            //FileInputStream fis = new FileInputStream("C:\\Users\\Cowsc\\Desktop\\Cloud\\Shared files\\server.jks");
            FileInputStream fis = new FileInputStream("server.jks");
            ks.load(fis, "123456".toCharArray());
            System.out.println("Keystore loaded");

            KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            kmf.init(ks, "123456".toCharArray());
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
            ss = (SSLServerSocket) sslf.createServerSocket (123);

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
