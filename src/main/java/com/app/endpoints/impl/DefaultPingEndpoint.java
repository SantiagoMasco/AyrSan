package com.app.endpoints.impl;

import com.app.endpoints.PingEndpoint;

public class DefaultPingEndpoint extends AbstractEndpoint implements PingEndpoint {
    
    @Override
    public String apply(Void unused) {
        return "pong";
    }
}

