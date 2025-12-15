package com.app.configuration.injectors;

import com.app.routers.impl.DefaultCreateItemRouter;
import com.app.routers.impl.DefaultImportRouter;
import com.app.routers.impl.DefaultListItemsRouter;
import com.app.routers.impl.DefaultPingRouter;
import com.app.routers.impl.DefaultTanquesRouter;
import com.app.routers.impl.DefaultVentasRouter;
import com.google.inject.AbstractModule;

public class RouterConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        // Bindear los routers directamente para que Guice pueda inyectarlos
        bind(DefaultPingRouter.class);
        bind(DefaultListItemsRouter.class);
        bind(DefaultCreateItemRouter.class);
        bind(DefaultImportRouter.class);
        bind(DefaultVentasRouter.class);
        bind(DefaultTanquesRouter.class);
    }
}

