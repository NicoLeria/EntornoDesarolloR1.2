package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;
private final List<RegistroPrestamo> historial = new ArrayList<>();

    public Libro agregar(String titulo, String autor, String genero) {
        Libro libro = new Libro(siguienteId, validar(titulo),
                validar(autor), validar(genero), null);
        libros.put(siguienteId++, libro);
        return libro;
    }
    public Libro agregar(String titulo, String autor) {
    return agregar(titulo, autor, "Sin género");
}

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        return libros.values().stream()
                .filter(libro -> libro.titulo().toLowerCase().contains(titulo.toLowerCase()))
                .toList();
    }

    public List<Libro> buscarPorAutor(String autor) {
        return libros.values().stream()
                .filter(libro -> libro.autor().toLowerCase().contains(autor.toLowerCase()))
                .toList();
    }

    public List<Libro> buscarPorGenero(String genero) {
        return libros.values().stream()
                .filter(libro -> libro.genero().equalsIgnoreCase(genero.strip()))
                .toList();
    }

public boolean prestar(int id, String persona) {
    Libro libro = libros.get(id);
    if (libro == null || !libro.disponible()) return false;

    libros.put(id, new Libro(id, libro.titulo(), libro.autor(),
            libro.genero(), validar(persona)));

    historial.add(new RegistroPrestamo(id, libro.titulo(), validar(persona)));

    return true;
}

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;

        libros.put(id, new Libro(id, libro.titulo(), libro.autor(),
                libro.genero(), null));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }
public List<RegistroPrestamo> consultarHistorial() {
    return new ArrayList<>(historial);
}

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}