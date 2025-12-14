package com.app.configuration.injectors;

import com.app.repositories.item.ItemRepository;
import com.app.repositories.item.impl.DefaultItemRepository;
import com.google.inject.AbstractModule;

public class RepositoryConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        bind(ItemRepository.class).to(DefaultItemRepository.class);
    }
}

