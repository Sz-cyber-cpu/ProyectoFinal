package ProyectoFinal;

import java.util.Scanner;

/**
 * Calcula el movimiento parabolico de un proyectil en la terminal.
 * Permite modificar el angulo de disparo, la velocidad inicial
 * y la altura inicial. No considera la resistencia del aire.
 *
 * @author Sz
 * @version 1.0
 */
public class MPLimpio01 {

    /** Aceleracion de la gravedad en m/s^2. */
    private static final double G = 9.81;

    /** Lector de los datos ingresados por teclado. */
    private static final Scanner TECLADO = new Scanner(System.in);

    /** Constructor privado: la clase no necesita crear objetos. */
    private MPLimpio01() {
    }

    /**
     * Punto de inicio del programa. Muestra los resultados y un menu
     * para modificar los datos del disparo.
     *
     * @param args argumentos de la linea de comandos (no se usan)
     */
    public static void main(String[] args) {
        double angulo = 45;
        double velocidad = 20;
        double altura = 10;
        int opcion;

        do {
            mostrarResultados(angulo, velocidad, altura);
            mostrarMenu();
            opcion = (int) leer("Opcion: ", 0, 3);

            switch (opcion) {
                case 1:
                    angulo = leer("Nuevo angulo (-90 a 90 grados): ", -90, 90);
                    break;
                case 2:
                    velocidad = leer("Nueva velocidad (0 a 1000 m/s): ", 0, 1000);
                    break;
                case 3:
                    altura = leer("Nueva altura (0 a 10000 m): ", 0, 10000);
                    break;
                default:
                    System.out.println("Programa terminado.");
                    break;
            }
        } while (opcion != 0);
    }

    /** Muestra las opciones disponibles. */
    private static void mostrarMenu() {
        System.out.println("\nQue deseas modificar?");
        System.out.println("  1. Angulo de disparo");
        System.out.println("  2. Velocidad inicial");
        System.out.println("  3. Altura inicial");
        System.out.println("  0. Salir");
    }

    /**
     * Pide un numero hasta que este dentro del rango.
     *
     * @param mensaje texto que se muestra al usuario
     * @param min valor minimo permitido
     * @param max valor maximo permitido
     * @return el numero ingresado
     */
    private static double leer(String mensaje, double min, double max) {
        while (true) {
            System.out.print(mensaje);
            if (!TECLADO.hasNextLine()) {
                System.exit(0);
            }
            try {
                double valor = Double.parseDouble(TECLADO.nextLine().trim().replace(',', '.'));
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // El aviso se muestra a continuacion
            }
            System.out.println("Valor no valido. Intenta de nuevo.");
        }
    }

    /**
     * Calcula e imprime los resultados y la tabla de la trayectoria.
     *
     * @param angulo angulo de disparo en grados
     * @param v0 velocidad inicial en m/s
     * @param h0 altura inicial en metros
     */
    private static void mostrarResultados(double angulo, double v0, double h0) {
        double radianes = Math.toRadians(angulo);
        double vx = v0 * Math.cos(radianes);
        double vy = v0 * Math.sin(radianes);

        double tVuelo = (vy + Math.sqrt(vy * vy + 2 * G * h0)) / G;
        double alturaMax = vy > 0 ? h0 + (vy * vy) / (2 * G) : h0;
        double alcance = vx * tVuelo;
        double velocidadImpacto = Math.hypot(vx, vy - G * tVuelo);

        System.out.println("\n========== MOVIMIENTO PARABOLICO ==========");
        System.out.printf("Angulo: %.2f grados   Velocidad: %.2f m/s   Altura: %.2f m%n",
                angulo, v0, h0);
        System.out.println("-------------------------------------------");
        System.out.printf("Tiempo de vuelo:      %10.2f s%n", tVuelo);
        System.out.printf("Altura maxima:        %10.2f m%n", alturaMax);
        System.out.printf("Alcance horizontal:   %10.2f m%n", alcance);
        System.out.printf("Velocidad de impacto: %10.2f m/s%n", velocidadImpacto);

        System.out.println("\n   t (s)      x (m)      y (m)   vy (m/s)");
        int pasos = 10;
        for (int i = 0; i <= pasos; i++) {
            double t = tVuelo * i / pasos;
            double y = Math.max(0, h0 + vy * t - 0.5 * G * t * t);
            System.out.printf("%8.2f %10.2f %10.2f %10.2f%n", t, vx * t, y, vy - G * t);
        }
    }
}
