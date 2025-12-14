package com.app.repositories.item;

import com.app.core.entities.item.Item;
import java.util.List;

public interface ItemRepository {
    Item save(Item item);
    List<Item> findAll();
}

