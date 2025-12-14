package com.app.endpoints.impl;

import com.app.core.entities.item.Item;
import com.app.core.usecases.item.ListItems;
import com.app.endpoints.ListItemsEndpoint;
import com.google.inject.Inject;
import java.util.List;

public class DefaultListItemsEndpoint extends AbstractEndpoint implements ListItemsEndpoint {
    
    private final ListItems listItems;
    
    @Inject
    public DefaultListItemsEndpoint(ListItems listItems) {
        this.listItems = listItems;
    }
    
    @Override
    public List<Item> apply(Void unused) {
        return listItems.apply(null);
    }
}

