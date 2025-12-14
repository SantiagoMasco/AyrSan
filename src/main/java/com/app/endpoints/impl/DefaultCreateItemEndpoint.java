package com.app.endpoints.impl;

import com.app.core.entities.item.Item;
import com.app.core.usecases.item.CreateItem;
import com.app.endpoints.CreateItemEndpoint;
import com.google.inject.Inject;

public class DefaultCreateItemEndpoint extends AbstractEndpoint implements CreateItemEndpoint {
    
    private final CreateItem createItem;
    
    @Inject
    public DefaultCreateItemEndpoint(CreateItem createItem) {
        this.createItem = createItem;
    }
    
    @Override
    public Item apply(Item item) {
        return createItem.apply(item);
    }
}

