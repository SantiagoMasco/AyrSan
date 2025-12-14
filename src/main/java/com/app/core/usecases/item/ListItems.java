package com.app.core.usecases.item;

import com.app.core.entities.item.Item;
import java.util.List;
import java.util.function.Function;

public interface ListItems extends Function<Void, List<Item>> {
}

