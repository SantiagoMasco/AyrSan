package com.app.routers.impl;

import com.app.core.entities.item.Item;
import com.app.endpoints.ListItemsEndpoint;
import io.javalin.http.Context;
import com.google.inject.Inject;
import java.util.List;

public class DefaultListItemsRouter extends AbstractRouter {
    
    private final ListItemsEndpoint listItemsEndpoint;
    
    @Inject
    public DefaultListItemsRouter(ListItemsEndpoint listItemsEndpoint) {
        this.listItemsEndpoint = listItemsEndpoint;
    }
    
    @Override
    protected void doExecute(Context ctx) throws Exception {
        List<Item> items = listItemsEndpoint.apply(null);
        ctx.json(items);
    }
}

