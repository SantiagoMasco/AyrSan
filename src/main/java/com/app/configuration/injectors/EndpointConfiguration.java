package com.app.configuration.injectors;

import com.app.endpoints.CreateItemEndpoint;
import com.app.endpoints.ListItemsEndpoint;
import com.app.endpoints.PingEndpoint;
import com.app.endpoints.impl.DefaultCreateItemEndpoint;
import com.app.endpoints.impl.DefaultListItemsEndpoint;
import com.app.endpoints.impl.DefaultPingEndpoint;
import com.google.inject.AbstractModule;

public class EndpointConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        bind(PingEndpoint.class).to(DefaultPingEndpoint.class);
        bind(CreateItemEndpoint.class).to(DefaultCreateItemEndpoint.class);
        bind(ListItemsEndpoint.class).to(DefaultListItemsEndpoint.class);
    }
}

