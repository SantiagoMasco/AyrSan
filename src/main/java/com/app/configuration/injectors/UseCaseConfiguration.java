package com.app.configuration.injectors;

import com.app.core.usecases.importacion.ImportTanques;
import com.app.core.usecases.importacion.ImportVentas;
import com.app.core.usecases.importacion.impl.DefaultImportTanques;
import com.app.core.usecases.importacion.impl.DefaultImportVentas;
import com.app.core.usecases.item.CreateItem;
import com.app.core.usecases.item.ListItems;
import com.app.core.usecases.item.impl.DefaultCreateItem;
import com.app.core.usecases.item.impl.DefaultListItems;
import com.app.core.usecases.tanque.GetTanquesByLugar;
import com.app.core.usecases.tanque.impl.DefaultGetTanquesByLugar;
import com.app.core.usecases.venta.GetVentasByLugar;
import com.app.core.usecases.venta.impl.DefaultGetVentasByLugar;
import com.google.inject.AbstractModule;

public class UseCaseConfiguration extends AbstractModule {
    
    @Override
    protected void configure() {
        bind(CreateItem.class).to(DefaultCreateItem.class);
        bind(ListItems.class).to(DefaultListItems.class);
        bind(ImportVentas.class).to(DefaultImportVentas.class);
        bind(ImportTanques.class).to(DefaultImportTanques.class);
        bind(GetVentasByLugar.class).to(DefaultGetVentasByLugar.class);
        bind(GetTanquesByLugar.class).to(DefaultGetTanquesByLugar.class);
    }
}

