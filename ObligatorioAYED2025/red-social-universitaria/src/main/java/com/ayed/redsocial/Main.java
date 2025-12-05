package com.ayed.redsocial;

import com.ayed.redsocial.recursos.*;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.jackson.JacksonFeature;

import java.io.IOException;
import java.net.URI;

public class Main {
    
    // URI base donde se expondrá el servidor
    public static final String BASE_URI = "http://localhost:8080/api/";


    public static HttpServer startServer() {
        // Crear una configuración de recursos
        final ResourceConfig rc = new ResourceConfig()
                .packages("com.ayed.redsocial.recursos")
                .register(JacksonFeature.class);

        // Crear y arrancar el servidor
        return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }

    /**
     * Método principal
     */
    public static void main(String[] args) throws IOException {
        final HttpServer server = startServer();
        
        System.out.println("========================================");
        System.out.println("RED SOCIAL UNIVERSITARIA - API REST");
        System.out.println("========================================");
        System.out.println("Servidor iniciado en: " + BASE_URI);
        System.out.println();
        System.out.println("Endpoints disponibles:");
        System.out.println("  - GET    " + BASE_URI + "usuarios");
        System.out.println("  - POST   " + BASE_URI + "usuarios");
        System.out.println("  - GET    " + BASE_URI + "usuarios/{id}");
        System.out.println("  - PUT    " + BASE_URI + "usuarios/{id}");
        System.out.println("  - DELETE " + BASE_URI + "usuarios/{id}");
        System.out.println("  - POST   " + BASE_URI + "usuarios/{id}/seguir/{idSeguir}");
        System.out.println("  - GET    " + BASE_URI + "usuarios/{id}/recomendaciones");
        System.out.println();
        System.out.println("  - GET    " + BASE_URI + "publicaciones");
        System.out.println("  - POST   " + BASE_URI + "publicaciones");
        System.out.println("  - GET    " + BASE_URI + "publicaciones/top10");
        System.out.println("  - POST   " + BASE_URI + "publicaciones/{id}/comentarios");
        System.out.println();
        System.out.println("  - GET    " + BASE_URI + "notificaciones/usuario/{usuarioId}");
        System.out.println("  - GET    " + BASE_URI + "notificaciones/usuario/{usuarioId}/no-leidas");
        System.out.println();
        System.out.println("  - GET    " + BASE_URI + "reportes/sumario-usuarios");
        System.out.println("  - GET    " + BASE_URI + "reportes/estadisticas-generales");
        System.out.println("  - GET    " + BASE_URI + "reportes/usuarios-activos?limite=10");
        System.out.println();
        System.out.println("========================================");
        System.out.println("Presiona ENTER para detener el servidor...");
        System.out.println("========================================");
        
        System.in.read();
        server.shutdownNow();
        System.out.println("Servidor detenido.");
    }
}