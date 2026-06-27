package client;

import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientService {
    private static final String HOST = "localhost";
    private static final int PORT = 8080;

    public void sendData(Object data) {
        try (Socket socket = new Socket(HOST, PORT);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {
            
            out.writeObject(data);
            out.flush();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}