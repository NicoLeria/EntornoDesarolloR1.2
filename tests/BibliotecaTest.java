import biblioteca.Biblioteca;
import biblioteca.Libro;
import biblioteca.RegistroPrestamo;

public class BibliotecaTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");
        // Pruebas de búsqueda por título
comprobar(b.buscarPorTitulo("Libro").size() == 1, "Búsqueda por título");
comprobar(b.buscarPorTitulo("LIBRO").size() == 1, "Búsqueda sin distinguir mayúsculas");

// Pruebas de búsqueda por autor
comprobar(b.buscarPorAutor("Autor B").size() == 1, "Búsqueda por autor");

// Búsqueda sin resultados
comprobar(b.buscarPorTitulo("Harry Potter").isEmpty(), "Búsqueda sin resultados");
// Pruebas de géneros literarios
Biblioteca generos = new Biblioteca();

Libro libro1 = generos.agregar("El Quijote", "Cervantes", "Novela");
Libro libro2 = generos.agregar("Hamlet", "Shakespeare", "Teatro");
Libro libro3 = generos.agregar("La Celestina", "Fernando de Rojas", "Novela");

comprobar(libro1.genero().equals("Novela"), "Asignación de género");
comprobar(generos.buscarPorGenero("Novela").size() == 2, "Buscar libros por género");
comprobar(generos.buscarPorGenero("NOVELA").size() == 2, "Búsqueda sin distinguir mayúsculas");
comprobar(generos.buscarPorGenero("Poesía").isEmpty(), "Género sin resultados");

// Comprobar conservación del género
generos.prestar(libro1.id(), "Ana");
comprobar(generos.listar().get(0).genero().equals("Novela"), "Conservar género al prestar");

generos.devolver(libro1.id());
comprobar(generos.listar().get(0).genero().equals("Novela"), "Conservar género al devolver");
// Pruebas del historial de préstamos
Biblioteca historial = new Biblioteca();

comprobar(historial.consultarHistorial().isEmpty(),
        "Historial inicialmente vacío");

Libro libroHistorial = historial.agregar("El Principito", "Antoine de Saint-Exupéry");

comprobar(historial.prestar(libroHistorial.id(), "Carlos"),
        "Registrar préstamo en el historial");

comprobar(historial.consultarHistorial().size() == 1,
        "Guardar registro del préstamo");

RegistroPrestamo registro = historial.consultarHistorial().get(0);

comprobar(registro.idLibro() == libroHistorial.id()
        && registro.titulo().equals("El Principito")
        && registro.prestatario().equals("Carlos"),
        "Comprobar información del registro");

comprobar(!historial.prestar(libroHistorial.id(), "Ana")
        && historial.consultarHistorial().size() == 1,
        "No registrar préstamos duplicados");

comprobar(historial.devolver(libroHistorial.id())
        && historial.consultarHistorial().size() == 1,
        "Conservar historial después de devolver");
        System.out.println(pruebas + " pruebas superadas.");
    }
}
