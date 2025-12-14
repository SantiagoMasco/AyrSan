package com.app.routers.impl;

import com.app.routers.ExecutableRouter;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.http.Context;

public abstract class AbstractRouter implements ExecutableRouter {
    
    protected final ObjectMapper objectMapper = new ObjectMapper();
    
    @Override
    public void execute(Context ctx) {
        try {
            doExecute(ctx);
        } catch (Exception e) {
            ctx.status(500);
            ctx.json(new ErrorResponse(e.getMessage()));
        }
    }
    
    protected abstract void doExecute(Context ctx) throws Exception;
    
    private static class ErrorResponse {
        private final String error;
        
        public ErrorResponse(String error) {
            this.error = error;
        }
        
        public String getError() {
            return error;
        }
    }
}

