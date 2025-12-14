package com.app.core.usecases.item.impl;

import com.app.core.entities.item.Item;
import com.app.core.usecases.item.CreateItem;
import com.app.repositories.item.ItemRepository;
import com.google.inject.Inject;

public class DefaultCreateItem implements CreateItem {
    
    private final ItemRepository itemRepository;
    
    @Inject
    public DefaultCreateItem(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }
    
    @Override
    public Item apply(Item item) {
        return itemRepository.save(item);
    }
}

