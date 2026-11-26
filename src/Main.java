public class Main {
    public static void main(String[] args) {
        MarcadorJuego marcador = new MarcadorJuego();

        ObservadorPuntuacion pantalla = new PantallaJuego();
        ObservadorPuntuacion records = new RegistroRecords();

        marcador.suscribir(pantalla);
        marcador.suscribir(records);

        marcador.sumarPuntos(100);
        marcador.sumarPuntos(250);

        marcador.desuscribir(records);
        marcador.sumarPuntos(50);
    }
}