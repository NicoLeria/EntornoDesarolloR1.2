\# Diseño del historial de préstamos



\## 1. Objetivo

Implementar un sistema que permita registrar y consultar los préstamos realizados en Biblioteca-FP.



\## 2. Funcionamiento

Cada vez que se realice un préstamo correctamente, se almacenará un registro en el historial.



El usuario podrá consultar los préstamos registrados para conocer qué libros se han prestado.



\## 3. Información almacenada

Cada registro deberá contener:

\- Identificador del libro.

\- Información del préstamo.

\- Estado del préstamo.



\## 4. Requisitos

\- Registrar los préstamos realizados correctamente.

\- Conservar los registros durante la ejecución.

\- Permitir consultar el historial.

\- Mostrar un mensaje cuando no existan registros.

\- Evitar almacenar préstamos no válidos.



\## 5. Implementación

La mejora se integrará en las clases existentes de gestión de préstamos, manteniendo la estructura actual del proyecto.



\## 6. Pruebas

Se comprobará el registro de préstamos, la consulta del historial y el comportamiento cuando no existan registros.



\## 7. Archivos afectados



Se revisarán las clases Java responsables de gestionar los préstamos y los libros para integrar el historial sin modificar innecesariamente las funcionalidades existentes.



\## 8. Resultado esperado



La aplicación permitirá mantener un registro de los préstamos realizados y consultar la información almacenada de forma sencilla.

