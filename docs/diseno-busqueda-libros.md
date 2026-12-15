# Diseño de búsqueda de libros

## Objetivo
Implementar un sistema que permita buscar libros por título o autor.

## Requisitos
- Permitir buscar libros por título.
- Permitir buscar libros por autor.
- Mostrar los libros que coincidan con la búsqueda.
- Informar cuando no existan resultados.

## Funcionamiento
El usuario introduce un título o el nombre de un autor.
El programa compara el texto introducido con los datos de los libros y muestra las coincidencias.

## Archivos afectados
- Archivos Java encargados de gestionar los libros.
- Archivos relacionados con el menú y las opciones de búsqueda.

## Ejemplos de búsqueda

- Buscar "El Quijote" por título.
- Buscar "Miguel de Cervantes" por autor.
- Buscar un título inexistente para comprobar que no hay resultados.

## Ejemplos de búsqueda

### Búsqueda por título
- Entrada: El Quijote.
- Resultado esperado: mostrar el libro El Quijote si existe en la biblioteca.

### Búsqueda por autor
- Entrada: Miguel de Cervantes.
- Resultado esperado: mostrar los libros escritos por Miguel de Cervantes.

### Búsqueda sin resultados
- Entrada: Libro inexistente.
- Resultado esperado: mostrar un mensaje indicando que no se han encontrado resultados.