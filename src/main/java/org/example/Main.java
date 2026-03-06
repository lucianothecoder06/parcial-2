package org.example;

import io.javalin.Javalin;

public class Main {

    public static void main(String[] args) {

        var app = Javalin.create(config -> {
            config.routes.exception(NullPointerException.class, (e, ctx) -> {
                ctx.status(500).result("Null pointer exception");
            });
            config.routes.error(404, ctx -> {
                ctx.result("Not found");
            });
            config.routes.get("/hello", ctx -> ctx.result("Hello World"));
        }).start();
    }
}