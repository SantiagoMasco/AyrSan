package com.app.configuration.injectors;

import com.app.repositories.item.ItemRepository;
import com.app.repositories.item.impl.DefaultItemRepository;
import com.app.repositories.tanque.TanquesRepository;
import com.app.repositories.tanque.impl.DefaultTanquesRepository;
import com.app.repositories.venta.VentasRepository;
import com.app.repositories.venta.impl.DefaultVentasRepository;
import com.google.inject.AbstractModule;

public class RepositoryConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        bind(ItemRepository.class).to(DefaultItemRepository.class);
        bind(VentasRepository.class).to(DefaultVentasRepository.class);
        bind(TanquesRepository.class).to(DefaultTanquesRepository.class);
    }
}

