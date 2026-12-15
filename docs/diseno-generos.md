\# Diseño: Gestión de géneros literarios



\## 1. Objetivo



Añadir una funcionalidad que permita clasificar los libros de Biblioteca-FP según su género literario y consultar los libros pertenecientes a cada género.



\## 2. Requisitos



\- Asociar un género literario a cada libro.

\- Permitir consultar libros por género.

\- Mostrar los libros que pertenecen al género seleccionado.

\- Controlar los casos en los que no existan libros de ese género.

\- Mantener las funcionalidades actuales de la aplicación.



\## 3. Funcionamiento



El usuario podrá seleccionar un género literario y la aplicación mostrará los libros que pertenecen a él.



Si no existen libros asociados al género seleccionado, se mostrará un mensaje informativo.



\## 4. Archivos afectados



\- Biblioteca.java: implementación de la gestión y consulta de géneros.

\- BibliotecaTest.java: pruebas de la nueva funcionalidad.



\## 5. Criterios de aceptación



\- Los libros pueden clasificarse por género.

\- Se pueden consultar los libros de un género.

\- Las consultas sin resultados funcionan correctamente.

\- La aplicación compila sin errores.

\- Las funcionalidades anteriores siguen funcionando.



\## 6. Decisiones de diseño



La clasificación se realizará mediante el nombre del género literario asociado a cada libro.



La consulta permitirá localizar los libros que coincidan con el género seleccionado.



Se tendrá en cuenta que un género puede estar asociado a varios libros.

