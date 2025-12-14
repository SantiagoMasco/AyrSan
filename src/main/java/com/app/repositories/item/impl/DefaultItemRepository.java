package com.app.repositories.item.impl;

import com.app.core.entities.item.Item;
import com.app.repositories.item.ItemRepository;
import com.app.util.constants.Constants;
import com.google.inject.Inject;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DefaultItemRepository implements ItemRepository {
    
    private final DataSource dataSource;
    
    @Inject
    public DefaultItemRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    @Override
    public Item save(Item item) {
        String sql = String.format(
            "INSERT INTO %s (%s, %s) VALUES (?, ?)",
            Constants.TABLE_ITEMS,
            Constants.COLUMN_NAME,
            Constants.COLUMN_CREATED_AT
        );
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getCreatedAt());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    Long id = rs.getLong(1);
                    return Item.builder()
                        .id(id)
                        .name(item.getName())
                        .createdAt(item.getCreatedAt())
                        .build();
                }
            }
            
            throw new RuntimeException("Failed to get generated key");
        } catch (Exception e) {
            throw new RuntimeException("Error saving item", e);
        }
    }
    
    @Override
    public List<Item> findAll() {
        String sql = String.format(
            "SELECT %s, %s, %s FROM %s",
            Constants.COLUMN_ID,
            Constants.COLUMN_NAME,
            Constants.COLUMN_CREATED_AT,
            Constants.TABLE_ITEMS
        );
        
        List<Item> items = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Item item = Item.builder()
                    .id(rs.getLong(Constants.COLUMN_ID))
                    .name(rs.getString(Constants.COLUMN_NAME))
                    .createdAt(rs.getString(Constants.COLUMN_CREATED_AT))
                    .build();
                items.add(item);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error finding all items", e);
        }
        
        return items;
    }
}

