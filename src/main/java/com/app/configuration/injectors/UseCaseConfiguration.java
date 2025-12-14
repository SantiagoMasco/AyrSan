package com.app.configuration.injectors;

import com.app.core.usecases.item.CreateItem;
import com.app.core.usecases.item.ListItems;
import com.app.core.usecases.item.impl.DefaultCreateItem;
import com.app.core.usecases.item.impl.DefaultListItems;
import com.google.inject.AbstractModule;

public class UseCaseConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        bind(CreateItem.class).to(DefaultCreateItem.class);
        bind(ListItems.class).to(DefaultListItems.class);
    }
}

