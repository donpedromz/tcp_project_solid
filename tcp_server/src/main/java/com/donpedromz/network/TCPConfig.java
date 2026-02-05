package com.donpedromz.network;

import com.donpedromz.common.IConfigReader;

public class TCPConfig implements ITCPConfig{
    private final IConfigReader configReader;
    public TCPConfig(IConfigReader configReader){
        this.configReader = configReader;
    }
    @Override
    public int getPort() {
        return configReader.getInt("server.port");
    }
}
