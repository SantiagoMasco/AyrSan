package com.app.core.usecases.item.impl;

import com.app.core.entities.item.Item;
import com.app.core.usecases.item.ListItems;
import com.app.repositories.item.ItemRepository;
import com.google.inject.Inject;
import java.util.List;

public class DefaultListItems implements ListItems {
    
    private final ItemRepository itemRepository;
    
    @Inject
    public DefaultListItems(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }
    
    @Override
    public List<Item> apply(Void unused) {
        return itemRepository.findAll();
    }
}

