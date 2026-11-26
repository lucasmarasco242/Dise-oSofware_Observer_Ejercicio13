public class MarcadorJuego {
    private int puntuacion = 0;
    private ObservadorPuntuacion[] observadores = new ObservadorPuntuacion[10];
    private int cantidad = 0;

    public void suscribir(ObservadorPuntuacion observador) {
        if (observador == null || cantidad >= observadores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                return;
            }
        }
        observadores[cantidad] = observador;
        cantidad++;
    }

    public void desuscribir(ObservadorPuntuacion observador) {
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                for (int j = i; j < cantidad - 1; j++) {
                    observadores[j] = observadores[j + 1];
                }
                observadores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void sumarPuntos(int puntos) {
        if (puntos <= 0) {
            return;
        }
        puntuacion = puntuacion + puntos;
        notificar();
    }

    private void notificar() {
        for (int i = 0; i < cantidad; i++) {
            observadores[i].alCambiarPuntuacion(puntuacion);
        }
    }
}