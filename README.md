# Biblioteca Swing

Aplicación Java Swing con pantalla de inicio, gestión de libros y soporte para lector de códigos de barras USB.

## Diseño del proyecto

- `modelo/Libro`: datos de un libro.
- `servicio/BibliotecaServicio`: reglas y operaciones del catálogo.
- `vista/VentanaBase`: clase padre de las ventanas (herencia).
- `vista/SplashScreen`: pantalla de bienvenida.
- `vista/VentanaBiblioteca`: interfaz principal.

Un lector USB suele actuar como teclado: selecciona **Buscar/escáner**, escanea el código y presiona Enter. La aplicación filtrará el libro automáticamente.

## Ejecutar en VS Code

Instala JDK 17+ y **Extension Pack for Java**. Abre `BibliotecaApp.java` y pulsa **Run**.

```powershell
javac -d bin src\biblioteca\modelo\*.java src\biblioteca\servicio\*.java src\biblioteca\vista\*.java src\biblioteca\BibliotecaApp.java
java -cp bin biblioteca.BibliotecaApp
```
