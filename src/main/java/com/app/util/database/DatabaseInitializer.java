package com.app.util.database;

import com.app.util.constants.Constants;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    
    public void initialize(DataSource dataSource) {
        String itemsDdl = String.format(
            "CREATE TABLE IF NOT EXISTS %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT NOT NULL, %s TEXT NOT NULL);",
            Constants.TABLE_ITEMS,
            Constants.COLUMN_ID,
            Constants.COLUMN_NAME,
            Constants.COLUMN_CREATED_AT
        );
        
        String ventasDdl = String.format(
            "CREATE TABLE IF NOT EXISTS %s (" +
            "%s INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "%s TEXT NOT NULL, " +
            "%s TEXT NOT NULL, " +
            "%s INTEGER NOT NULL, " +
            "%s TEXT NOT NULL, " +
            "%s REAL NOT NULL, " +
            "%s TEXT NOT NULL, " +
            "UNIQUE(%s, %s, %s, %s, %s, %s)" +
            ");",
            Constants.TABLE_VENTAS,
            Constants.COLUMN_ID,
            Constants.COLUMN_DATE_KEY,
            Constants.COLUMN_TICKET_ID,
            Constants.COLUMN_LUGAR,
            Constants.COLUMN_MEDIO_PAGO,
            Constants.COLUMN_IMPORTE,
            Constants.COLUMN_FECHA_HORA,
            Constants.COLUMN_DATE_KEY,
            Constants.COLUMN_TICKET_ID,
            Constants.COLUMN_LUGAR,
            Constants.COLUMN_MEDIO_PAGO,
            Constants.COLUMN_IMPORTE,
            Constants.COLUMN_FECHA_HORA
        );
        
        String tanquesDdl = String.format(
            "CREATE TABLE IF NOT EXISTS %s (" +
            "%s INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "%s TEXT NOT NULL, " +
            "%s TEXT NOT NULL, " +
            "%s TEXT NOT NULL, " +
            "%s INTEGER NOT NULL, " +
            "%s REAL NOT NULL, " +
            "%s REAL NOT NULL, " +
            "%s TEXT NOT NULL, " +
            "UNIQUE(%s, %s, %s, %s, %s)" +
            ");",
            Constants.TABLE_TANQUES,
            Constants.COLUMN_ID,
            Constants.COLUMN_DATE_KEY,
            Constants.COLUMN_TANQUE_ID,
            Constants.COLUMN_COMBUSTIBLE,
            Constants.COLUMN_LUGAR,
            Constants.COLUMN_LITROS,
            Constants.COLUMN_STOCK_LITROS,
            Constants.COLUMN_FECHA_HORA,
            Constants.COLUMN_DATE_KEY,
            Constants.COLUMN_TANQUE_ID,
            Constants.COLUMN_COMBUSTIBLE,
            Constants.COLUMN_LUGAR,
            Constants.COLUMN_FECHA_HORA
        );
        
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(itemsDdl);
            stmt.execute(ventasDdl);
            stmt.execute(tanquesDdl);
        } catch (Exception e) {
            throw new RuntimeException("Error initializing database", e);
        }
    }
}

