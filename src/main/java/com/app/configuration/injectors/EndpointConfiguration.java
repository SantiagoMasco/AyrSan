package com.app.configuration.injectors;

import com.app.endpoints.CreateItemEndpoint;
import com.app.endpoints.ImportEndpoint;
import com.app.endpoints.ListItemsEndpoint;
import com.app.endpoints.PingEndpoint;
import com.app.endpoints.TanquesEndpoint;
import com.app.endpoints.VentasEndpoint;
import com.app.endpoints.impl.DefaultCreateItemEndpoint;
import com.app.endpoints.impl.DefaultImportEndpoint;
import com.app.endpoints.impl.DefaultListItemsEndpoint;
import com.app.endpoints.impl.DefaultPingEndpoint;
import com.app.endpoints.impl.DefaultTanquesEndpoint;
import com.app.endpoints.impl.DefaultVentasEndpoint;
import com.google.inject.AbstractModule;

public class EndpointConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        bind(PingEndpoint.class).to(DefaultPingEndpoint.class);
        bind(CreateItemEndpoint.class).to(DefaultCreateItemEndpoint.class);
        bind(ListItemsEndpoint.class).to(DefaultListItemsEndpoint.class);
        bind(ImportEndpoint.class).to(DefaultImportEndpoint.class);
        bind(VentasEndpoint.class).to(DefaultVentasEndpoint.class);
        bind(TanquesEndpoint.class).to(DefaultTanquesEndpoint.class);
    }
}

