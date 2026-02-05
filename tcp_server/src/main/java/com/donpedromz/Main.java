package com.donpedromz;

import com.donpedromz.business.IMessageProcessor;
import com.donpedromz.business.NameProcessor;
import com.donpedromz.common.IConfigReader;
import com.donpedromz.common.PropertiesManager;
import com.donpedromz.network.INetworkService;
import com.donpedromz.network.ITCPConfig;
import com.donpedromz.network.TCPConfig;
import com.donpedromz.network.TCPServer;

public class Main {
    public static void main(String[] args) {

        IConfigReader reader = new PropertiesManager("application.properties");
        ITCPConfig tcpConfig = new TCPConfig(reader);
        IMessageProcessor processor = new NameProcessor();
        INetworkService server = new TCPServer(tcpConfig, processor);
        server.start();
    }
}