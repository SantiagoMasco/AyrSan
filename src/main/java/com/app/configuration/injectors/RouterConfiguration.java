package com.app.configuration.injectors;

import com.app.routers.impl.DefaultCreateItemRouter;
import com.app.routers.impl.DefaultListItemsRouter;
import com.app.routers.impl.DefaultPingRouter;
import com.google.inject.AbstractModule;

public class RouterConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        // Bindear los routers directamente para que Guice pueda inyectarlos
        bind(DefaultPingRouter.class);
        bind(DefaultListItemsRouter.class);
        bind(DefaultCreateItemRouter.class);
    }
}

