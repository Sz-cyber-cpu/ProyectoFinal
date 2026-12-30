package ProyectoFinal;
import java.util.Scanner;
/**
 * Programa que calcula el movimiento parabólico de un proyectil
 * a partir del ángulo, la velocidad inicial y la altura inicial.
 *
 * @author Sz
 * @version 1.0
 */
public class MPLimpio {
	 static final double G = 9.81; // gravedad (m/s^2)
	    static final Scanner sc = new Scanner(System.in);
	    /** Constructor privado: la clase no necesita crear objetos. */
	    private MPLimpio() {
	    }
 	    /**
	     * Punto de inicio del programa. Muestra los resultados en la terminal
	     * y permite modificar los datos del disparo.
	     *
	     * @param args argumentos de la línea de comandos (no se usan)
	     */
	    public static void main(String[] args) {
	        // Datos iniciales
	        double angulo = 60, velocidad = 150, altura = 0;

	        while (true) {
	            mostrarResultados(angulo, velocidad, altura);

	            System.out.println("\nQue deseas modificar?");
	            System.out.println("  1. Angulo de disparo");
	            System.out.println("  2. Velocidad inicial");
	            System.out.println("  3. Altura inicial");
	            System.out.println("  0. Salir");
	            int opcion = (int) leer("Opcion: ", 0, 3);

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
	                    return;
	            }
	        }
	    }

	    /** Pide un numero hasta que sea valido y este dentro del rango. */
	    static double leer(String mensaje, double min, double max) {
	        while (true) {
	            System.out.print(mensaje);
	            if (!sc.hasNextLine()) {
	                System.exit(0);
	            }
	            try {
	                /**
	                 * Acepta punto o coma decimal
	                 */
	            		                double valor = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
	                if (valor >= min && valor <= max) {
	                    return valor;
	                }
	            } catch (NumberFormatException e) {
	                /**
	                 * se muestra el aviso de abajo
	                 */
	            	}
	            System.out.println("Valor no valido. Intenta de nuevo.");
	        }
	    }

	    static void mostrarResultados(double angulo, double v0, double h0) {
	        double rad = Math.toRadians(angulo);
	        double vx = v0 * Math.cos(rad);
	        double vy = v0 * Math.sin(rad);
	        /**
	         *Raiz positiva de: h0 + vy*t - (g*t^2)/2 = 0 
	         */
	        double tVuelo = (vy + Math.sqrt(vy * vy + 2 * G * h0)) / G;
	        double alturaMax = vy > 0 ? h0 + (vy * vy) / (2 * G) : h0;
	        double alcance = vx * tVuelo;
	        double vyFinal = vy - G * tVuelo;

	        System.out.println("\n========== MOVIMIENTO PARABOLICO ==========");
	        System.out.printf("Angulo: %.2f grados   Velocidad: %.2f m/s   Altura: %.2f m%n", angulo, v0, h0);
	        System.out.println("-------------------------------------------");
	        System.out.printf("Tiempo de vuelo:     %10.2f s%n", tVuelo);
	        System.out.printf("Altura maxima:       %10.2f m%n", alturaMax);
	        System.out.printf("Alcance horizontal:  %10.2f m%n", alcance);
	        System.out.printf("Velocidad de impacto:%10.2f m/s%n", Math.hypot(vx, vyFinal));

	        System.out.println("\n   t (s)      x (m)      y (m)   vy (m/s)");
	        int pasos = 10;
	        for (int i = 0; i <= pasos; i++) {
	            double t = tVuelo * i / pasos;
	            double y = Math.max(0, h0 + vy * t - 0.5 * G * t * t);
	            System.out.printf("%8.2f %10.2f %10.2f %10.2f%n", t, vx * t, y, vy - G * t);
	        }
	    }
	}