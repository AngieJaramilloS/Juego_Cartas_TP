import java.util.Random;

import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int DISTANCIA = 40;

    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < cartas.length; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        int posicion = MARGEN_IZQUIERDA + DISTANCIA * (TOTAL_CARTAS - 1);
        for (Carta carta : cartas) {
            carta.mostrar(pnl, posicion, MARGEN_SUPERIOR);
            posicion -= DISTANCIA;
        }
        pnl.repaint();
    }

    /*
     * 4 punto: Lo realicé en el metodo getGrupos() de la clase Jugador,
     * que analiza las cartas del jugador para identificar grupos de cartas iguales
     * o secuencias de la misma pinta,
     * y calcula los puntos restantes de las cartas que no forman parte de ningún
     * grupo.
     */


    public String getGrupos() {
        String resultado = "";
        boolean[] usada = new boolean[TOTAL_CARTAS];

        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                resultado += Grupo.values()[contadores[i]] + " de " + NombreCarta.values()[i] + "\n";
                for (int j = 0; j < TOTAL_CARTAS; j++) {
                    if (cartas[j].getNombre().ordinal() == i)
                        usada[j] = true;
                }
            }
        }

        int[] baraja = new int[52];
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            int posicionUnica = (cartas[i].getPinta().ordinal() * 13) + cartas[i].getNombre().ordinal();
            baraja[posicionUnica] = i + 1;
        }

        int secuencia = 0;
        for (int i = 0; i < 52; i++) {
            if (baraja[i] > 0) {
                secuencia++;
            }

            if (baraja[i] == 0 || i % 13 == 12) {
                if (secuencia >= 2) {

                    int fin = (baraja[i] > 0) ? i : i - 1;
                    int ini = fin - secuencia + 1;

                    resultado += Grupo.values()[secuencia] + " de " + Pinta.values()[ini / 13] + " de " + NombreCarta.values()[ini % 13] + " a " + NombreCarta.values()[fin % 13] + "\n";

                    for (int k = ini; k <= fin; k++) {
                        usada[baraja[k] - 1] = true;
                    }
                }
                secuencia = 0;
            }
        }

        int[] valores = { 10, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10 };

        int puntos = 0;
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            if (!usada[i]) {
                puntos += valores[cartas[i].getNombre().ordinal()];
            }
        }
        return resultado.isEmpty() ? "No se encontraron grupos" + puntos : "Se encontraron los siguientes grupos:\n" + resultado + "\nPuntos: " + puntos + "\n";
    }
    
}
