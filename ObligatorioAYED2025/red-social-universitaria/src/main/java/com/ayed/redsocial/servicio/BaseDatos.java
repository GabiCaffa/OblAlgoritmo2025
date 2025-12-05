package com.ayed.redsocial.servicio;

import com.ayed.redsocial.estructuras.*;
import com.ayed.redsocial.modelo.*;

public class BaseDatos {
    
    private static BaseDatos instancia;
    
    // Estructuras de datos principales
    private TablaHash<String, Usuario> usuarios;
    private TablaHash<String, Publicacion> publicaciones;
    private TablaHash<String, Cola<Notificacion>> notificacionesPorUsuario;
    private Grafo grafoConexiones;
    private TablaHash<String, Integer> mapaUsuarioIndiceGrafo;
    
    // Contadores para IDs
    private int contadorUsuarios;
    private int contadorPublicaciones;
    private int contadorComentarios;
    private int contadorNotificaciones;
    
    private BaseDatos() {
        this.usuarios = new TablaHash<>(100);
        this.publicaciones = new TablaHash<>(200);
        this.notificacionesPorUsuario = new TablaHash<>(100);
        this.grafoConexiones = new Grafo(100);
        this.mapaUsuarioIndiceGrafo = new TablaHash<>(100);
        this.contadorUsuarios = 1;
        this.contadorPublicaciones = 1;
        this.contadorComentarios = 1;
        this.contadorNotificaciones = 1;
        
        // Inicializar con datos de prueba
        inicializarDatosPrueba();
    }
    
    public static BaseDatos getInstancia() {
        if (instancia == null) {
            instancia = new BaseDatos();
        }
        return instancia;
    }
    
    // Getters
    public TablaHash<String, Usuario> getUsuarios() {
        return usuarios;
    }
    
    public TablaHash<String, Publicacion> getPublicaciones() {
        return publicaciones;
    }
    
    public TablaHash<String, Cola<Notificacion>> getNotificacionesPorUsuario() {
        return notificacionesPorUsuario;
    }
    
    public Grafo getGrafoConexiones() {
        return grafoConexiones;
    }
    
    public TablaHash<String, Integer> getMapaUsuarioIndiceGrafo() {
        return mapaUsuarioIndiceGrafo;
    }
    
    // Generadores de IDs
    public String generarIdUsuario() {
        return "USR" + String.format("%04d", contadorUsuarios++);
    }
    
    public String generarIdPublicacion() {
        return "PUB" + String.format("%04d", contadorPublicaciones++);
    }
    
    public String generarIdComentario() {
        return "COM" + String.format("%04d", contadorComentarios++);
    }
    
    public String generarIdNotificacion() {
        return "NOT" + String.format("%04d", contadorNotificaciones++);
    }
    
    // Inicializar datos de prueba (10 usuarios, 25 publicaciones)
    private void inicializarDatosPrueba() {
        // Crear 10 usuarios
        String[] nombres = {"Juan Pérez", "María García", "Carlos López", "Ana Martínez", 
                           "Pedro Rodríguez", "Laura Fernández", "Diego González", 
                           "Sofía Sánchez", "Martín Torres", "Valentina Díaz"};
        String[] generos = {"Masculino", "Femenino", "Masculino", "Femenino", 
                           "Masculino", "Femenino", "Masculino", "Femenino", 
                           "Masculino", "Femenino"};
        String[] nacionalidades = {"Uruguay", "Argentina", "Uruguay", "Chile", 
                                  "Brasil", "Uruguay", "Argentina", "Uruguay", 
                                  "Paraguay", "Uruguay"};
        
        ListaEnlazada<String> idsUsuarios = new ListaEnlazada<>();
        
        for (int i = 0; i < 10; i++) {
            String id = generarIdUsuario();
            Usuario usuario = new Usuario(
                id,
                nombres[i],
                nombres[i].toLowerCase().replace(" ", ".") + "@universidad.edu",
                "password" + (i + 1),
                generos[i],
                nacionalidades[i]
            );
            
            // Asignar índice en el grafo
            int indiceGrafo = grafoConexiones.agregarVertice();
            usuario.setIndiceGrafo(indiceGrafo);
            mapaUsuarioIndiceGrafo.put(id, indiceGrafo);
            
            usuarios.put(id, usuario);
            idsUsuarios.agregar(id);
            
            // Inicializar cola de notificaciones
            notificacionesPorUsuario.put(id, new Cola<>());
        }
        
        // Crear algunas conexiones de seguimiento
        for (int i = 0; i < idsUsuarios.tamanio(); i++) {
            String usuarioId = idsUsuarios.obtener(i);
            Usuario usuario = usuarios.get(usuarioId);
            
            // Cada usuario sigue a 2-4 usuarios aleatorios
            int cantidadSeguir = 2 + (i % 3);
            for (int j = 1; j <= cantidadSeguir; j++) {
                int indiceSeguir = (i + j) % idsUsuarios.tamanio();
                if (indiceSeguir != i) {
                    String seguirId = idsUsuarios.obtener(indiceSeguir);
                    Usuario seguir = usuarios.get(seguirId);
                    
                    usuario.seguirUsuario(seguirId);
                    seguir.agregarSeguidor(usuarioId);
                    
                    grafoConexiones.agregarArista(usuario.getIndiceGrafo(), seguir.getIndiceGrafo());
                }
            }
        }
        
        // Crear 25 publicaciones
        String[] contenidos = {
            "¡Hola a todos! Primer día en la universidad 🎓",
            "Estudiando para el examen de mañana 📚",
            "¿Alguien quiere formar grupo de estudio?",
            "La clase de hoy estuvo muy interesante",
            "Recomendaciones de libros para leer?",
            "¡Terminé mi proyecto final! 🎉",
            "Café en la cafetería, alguien se suma?",
            "Nueva temporada de mi serie favorita",
            "Compartiendo apuntes de la clase",
            "¿Qué tal el fin de semana?",
            "Preparando presentación para el lunes",
            "Consejos para organizarse mejor?",
            "Gran partido ayer! ⚽",
            "Descubrí esta playlist increíble",
            "Alguien fue al evento de ayer?",
            "Buscando compañero de laboratorio",
            "Tips para el parcial de matemáticas",
            "Nueva cafetería cerca del campus",
            "Qué hacer en vacaciones de invierno?",
            "Recomendaciones de películas",
            "Aprendiendo un nuevo lenguaje de programación",
            "Resultados del torneo universitario",
            "Ideas para el proyecto grupal",
            "Alguien sabe dónde está la biblioteca?",
            "Último día de clases del semestre! 🎊"
        };
        
        for (int i = 0; i < 25; i++) {
            String pubId = generarIdPublicacion();
            String autorId = idsUsuarios.obtener(i % idsUsuarios.tamanio());
            
            Publicacion pub = new Publicacion(pubId, autorId, contenidos[i]);
            publicaciones.put(pubId, pub);
            
            // Agregar algunos comentarios a cada publicación (1-3 comentarios)
            int cantidadComentarios = 1 + (i % 3);
            for (int j = 0; j < cantidadComentarios; j++) {
                int indiceComentador = (i + j + 1) % idsUsuarios.tamanio();
                String comentadorId = idsUsuarios.obtener(indiceComentador);
                
                String comId = generarIdComentario();
                Comentario com = new Comentario(
                    comId,
                    comentadorId,
                    pubId,
                    "Comentario " + (j + 1) + " en esta publicación"
                );
                
                pub.agregarComentario(com);
                
                // Crear notificación para el autor
                String notId = generarIdNotificacion();
                Notificacion not = new Notificacion(
                    notId,
                    autorId,
                    comentadorId,
                    "COMENTARIO",
                    usuarios.get(comentadorId).getNombre() + " comentó tu publicación"
                );
                
                Cola<Notificacion> cola = notificacionesPorUsuario.get(autorId);
                cola.encolar(not);
            }
        }
    }
}