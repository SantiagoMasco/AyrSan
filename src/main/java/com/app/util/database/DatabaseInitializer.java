package com.app.util.database;

import com.app.util.constants.Constants;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    
    public void initialize(DataSource dataSource) {
        String ddl = String.format(
            "CREATE TABLE IF NOT EXISTS %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT NOT NULL, %s TEXT NOT NULL);",
            Constants.TABLE_ITEMS,
            Constants.COLUMN_ID,
            Constants.COLUMN_NAME,
            Constants.COLUMN_CREATED_AT
        );
        
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(ddl);
        } catch (Exception e) {
            throw new RuntimeException("Error initializing database", e);
        }
    }
}

