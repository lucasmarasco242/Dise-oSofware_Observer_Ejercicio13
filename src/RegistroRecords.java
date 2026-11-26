public class RegistroRecords implements ObservadorPuntuacion {
    private int mejorPuntaje = 0;

    public void alCambiarPuntuacion(int puntuacionTotal) {
        if (puntuacionTotal > mejorPuntaje) {
            mejorPuntaje = puntuacionTotal;
        }
        System.out.println("[RECORDS] Puntaje registrado: " + puntuacionTotal + " | Máximo: " + mejorPuntaje);
    }
}