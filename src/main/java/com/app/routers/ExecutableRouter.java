package com.app.routers;

import io.javalin.http.Context;

public interface ExecutableRouter {
    void execute(Context ctx);
}

