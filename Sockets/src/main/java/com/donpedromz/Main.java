package com.donpedromz;

import com.donpedromz.common.IConfigReader;
import com.donpedromz.common.PropertiesManager;
import com.donpedromz.network.IMessageService;
import com.donpedromz.network.ITCPConfig;
import com.donpedromz.network.TCPClient;
import com.donpedromz.network.TCPConfig;

public class Main {
    public static void main(String[] args) {
        IConfigReader props = new PropertiesManager("application.properties");
        ITCPConfig tcpConfigs = new TCPConfig(props);
        IMessageService tcpClient = new TCPClient(tcpConfigs);
        tcpClient.sendMessage("kamii:cortesia");
    }
}