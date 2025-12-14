package com.app.endpoints;

import java.util.function.Function;

/**
 * Interfaz base para todos los endpoints.
 * 
 * @param <Model> El tipo del modelo de entrada (request)
 * @param <Response> El tipo de la respuesta
 */
public interface Endpoint<Model, Response> extends Function<Model, Response> {
}

