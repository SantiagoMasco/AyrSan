package com.app.routers.impl;

import com.app.core.entities.item.Item;
import com.app.endpoints.CreateItemEndpoint;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.http.Context;
import com.google.inject.Inject;
import java.time.Instant;

public class DefaultCreateItemRouter extends AbstractRouter {
    
    private final CreateItemEndpoint createItemEndpoint;
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @Inject
    public DefaultCreateItemRouter(CreateItemEndpoint createItemEndpoint) {
        this.createItemEndpoint = createItemEndpoint;
    }
    
    @Override
    protected void doExecute(Context ctx) throws Exception {
        CreateItemRequest request = objectMapper.readValue(ctx.body(), CreateItemRequest.class);
        
        Item item = Item.builder()
            .name(request.getName())
            .createdAt(Instant.now().toString())
            .build();
        
        Item created = createItemEndpoint.apply(item);
        ctx.json(created);
    }
    
    private static class CreateItemRequest {
        private String name;
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
    }
}

