package com.app.util.database;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DatabasePathResolver {
    
    public String resolveDatabasePath() {
        String os = System.getProperty("os.name").toLowerCase();
        String userHome = System.getProperty("user.home");
        Path dbPath;
        
        if (os.contains("win")) {
            // Windows: ${user.home}/AppData/Local/LocalApp/app.db
            dbPath = Paths.get(userHome, "AppData", "Local", "LocalApp", "app.db");
        } else {
            // Linux/mac: ${user.home}/.localapp/app.db
            dbPath = Paths.get(userHome, ".localapp", "app.db");
        }
        
        // Crear directorio si no existe
        File parentDir = dbPath.getParent().toFile();
        if (!parentDir.exists()) {
            parentDir.mkdirs();
        }
        
        return dbPath.toAbsolutePath().toString();
    }
}

