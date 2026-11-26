public class PantallaJuego implements ObservadorPuntuacion {
    public void alCambiarPuntuacion(int puntuacionTotal) {
        System.out.println("[PANTALLA] Puntuación actual: " + puntuacionTotal);
    }
}