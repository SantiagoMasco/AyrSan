package com.app.routers.impl;

import com.app.endpoints.PingEndpoint;
import io.javalin.http.Context;
import com.google.inject.Inject;

public class DefaultPingRouter extends AbstractRouter {
    
    private final PingEndpoint pingEndpoint;
    
    @Inject
    public DefaultPingRouter(PingEndpoint pingEndpoint) {
        this.pingEndpoint = pingEndpoint;
    }
    
    @Override
    protected void doExecute(Context ctx) throws Exception {
        String result = pingEndpoint.apply(null);
        ctx.result(result);
    }
}

