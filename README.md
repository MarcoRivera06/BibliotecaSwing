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

## Manual de Usuario

1. Necesitamos tener la app de BibliotecaSwing 
2. Tener la aplicacion "Barcode to PC: Wi-Fi scanner" tanto en la computadora como en tu telefono celular.
3. Verificar que los dos dispositivos esten conectados en la misma red Wi-Fi por que de lo contrario la informaci´pon no llegará.
4. Enlasar los dispositivospara que estén listos para la utilización(generalmente se sincroniza solo una vez abierta las dos aplicaciones ).
5. Ahora correr el programa.

## Como usar el lector de codigo de barras

Para el uso del lector del codigo de barras lo primero sería ingresar en el campo en donde vamos a registrar la cadena de numeros de nuestro libro
