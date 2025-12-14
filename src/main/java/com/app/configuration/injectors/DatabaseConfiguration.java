package com.app.configuration.injectors;

import com.app.util.database.DatabasePathResolver;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.sqlite.SQLiteDataSource;

import javax.sql.DataSource;

public class DatabaseConfiguration extends AbstractModule {
    
    @Provides
    @Singleton
    public DataSource provideDataSource() {
        DatabasePathResolver pathResolver = new DatabasePathResolver();
        String dbPath = pathResolver.resolveDatabasePath();
        
        SQLiteDataSource dataSource = new SQLiteDataSource();
        dataSource.setUrl("jdbc:sqlite:" + dbPath);
        
        return dataSource;
    }
}

