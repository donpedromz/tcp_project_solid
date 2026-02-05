package com.donpedromz.network;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class TCPClient implements IMessageService{
    private final ITCPConfig config;
    /**
     * Inyeccion de dependencias mediante el constructor
     * @param config
     */
    public TCPClient(ITCPConfig config){
        this.config = config;
    }
    @Override
    public String sendMessage(String message) {
        try(Socket socket = new Socket(config.getHost(), config.getPort())){
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());
            System.out.println("[TCP] Connection with Socket: %s in port %s".
                    formatted(config.getHost(), config.getPort()));
            out.writeUTF(message);
            out.flush();
            System.out.println("[TCP] Message sent: %s".formatted(message));
            String response = in.readUTF();
            System.out.println("[TCP] Response received: %s".formatted(response));
            return response;
        } catch (UnknownHostException _) {
            System.out.println("[TCP] Unknown Host: %s".formatted(config.getHost()));
            return "ERROR_UNKNOWN_HOST";
        } catch (IOException e) {
            System.out.println("[TCP] IO Exception: %s".formatted(e.getMessage()));
            return "ERROR_COMMUNICATION";
        }
    }
}
