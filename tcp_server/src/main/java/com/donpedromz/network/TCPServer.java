package com.donpedromz.network;

import com.donpedromz.business.IMessageProcessor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer implements INetworkService {
    private final ITCPConfig config;
    private final IMessageProcessor processor;
    public TCPServer(ITCPConfig config, IMessageProcessor processor) {
        this.config = config;
        this.processor = processor;
    }

    @Override
    public void start(){
        try(ServerSocket serverSocket = new ServerSocket(config.getPort())){
            System.out.println("[TCP] Server running listening on port: %s".formatted(config.getPort()));
            while(true){
                try(Socket clientSocket = serverSocket.accept();
                    DataInputStream input = new DataInputStream(clientSocket.getInputStream());
                    DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream())
                ){
                    String clientMessage = input.readUTF();

                    String response = processor.process(clientMessage);
                    out.writeUTF(response);
                    out.flush();
                }
            }
        } catch (IOException e) {
            System.out.println("[TCP] Internal Critical Error");
            throw new RuntimeException(e);
        }
    }
}
