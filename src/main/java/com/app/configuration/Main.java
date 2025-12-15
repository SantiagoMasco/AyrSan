package com.app.configuration;

import com.app.configuration.injectors.DatabaseConfiguration;
import com.app.configuration.injectors.EndpointConfiguration;
import com.app.configuration.injectors.RepositoryConfiguration;
import com.app.configuration.injectors.RouterConfiguration;
import com.app.configuration.injectors.UseCaseConfiguration;
import com.app.configuration.injectors.UtilsConfiguration;
import com.app.routers.impl.DefaultCreateItemRouter;
import com.app.routers.impl.DefaultImportRouter;
import com.app.routers.impl.DefaultListItemsRouter;
import com.app.routers.impl.DefaultPingRouter;
import com.app.routers.impl.DefaultTanquesRouter;
import com.app.routers.impl.DefaultVentasRouter;
import com.app.util.constants.Constants;
import com.app.util.database.DatabaseInitializer;
import com.google.inject.Guice;
import com.google.inject.Injector;
import io.javalin.Javalin;
import javax.sql.DataSource;

public class Main {
    
    public static void main(String[] args) {
        // Construir el injector de Guice
        Injector injector = Guice.createInjector(
            new DatabaseConfiguration(),
            new RepositoryConfiguration(),
            new UseCaseConfiguration(),
            new EndpointConfiguration(),
            new RouterConfiguration(),
            new UtilsConfiguration()
        );
        
        // Inicializar DB
        DataSource dataSource = injector.getInstance(DataSource.class);
        DatabaseInitializer dbInitializer = new DatabaseInitializer();
        dbInitializer.initialize(dataSource);
        
        // Obtener routers
        DefaultPingRouter pingRouter = injector.getInstance(DefaultPingRouter.class);
        DefaultListItemsRouter listItemsRouter = injector.getInstance(DefaultListItemsRouter.class);
        DefaultCreateItemRouter createItemRouter = injector.getInstance(DefaultCreateItemRouter.class);
        DefaultImportRouter importRouter = injector.getInstance(DefaultImportRouter.class);
        DefaultVentasRouter ventasRouter = injector.getInstance(DefaultVentasRouter.class);
        DefaultTanquesRouter tanquesRouter = injector.getInstance(DefaultTanquesRouter.class);
        
        // Levantar Javalin
        Javalin app = Javalin.create();
        
        // Registrar rutas
        app.get("/api/ping", pingRouter::execute);
        app.get("/api/items", listItemsRouter::execute);
        app.post("/api/items", createItemRouter::execute);
        app.post("/api/import/ve", importRouter::execute);
        app.post("/api/import/ta", importRouter::execute);
        app.get("/api/ventas", ventasRouter::execute);
        app.get("/api/tanques", tanquesRouter::execute);
        
        // Iniciar servidor
        app.start(Constants.DEFAULT_PORT);
        
        System.out.println("Server started on http://localhost:" + Constants.DEFAULT_PORT);
    }
}

