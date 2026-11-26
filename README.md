Ejercicio 13 - Marcador de Puntuación para Videojuego Sencillo

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer para notificar los cambios de puntuación de un videojuego a la pantalla de juego y al registro de récords, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una interfaz ObservadorPuntuacion con el método alCambiarPuntuacion(int puntuacionTotal).
- Dos clases observadoras (PantallaJuego y RegistroRecords) que muestran la puntuación y actualizan el máximo puntaje.
- Una clase MarcadorJuego que gestiona la suscripción y desuscripción de oyentes y notifica cada vez que se suman puntos.

Luego, dentro del método main, se crea el marcador, se suscriben ambos oyentes, se suman puntos, se desuscribe el registro de récords y se suman más puntos.

Lógica utilizada

La lógica del programa consiste en:
- Definir una interfaz común ObservadorPuntuacion para desacoplar MarcadorJuego de la visualización y el registro de récords.
- Permitir suscribir y desuscribir oyentes de forma dinámica durante la ejecución.
- Notificar a todos los oyentes suscritos cada vez que aumenta la puntuación.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[PANTALLA] Puntuación actual: 100
[RECORDS] Puntaje registrado: 100 | Máximo: 100
[PANTALLA] Puntuación actual: 350
[RECORDS] Puntaje registrado: 350 | Máximo: 350
[PANTALLA] Puntuación actual: 400

Captura de pantalla

<img width="559" height="269" alt="image" src="https://github.com/user-attachments/assets/0361310b-4de2-403b-accb-bf02e6e6767c" />
