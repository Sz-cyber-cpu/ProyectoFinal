package ProyectoFinal;
import java.util.Scanner;

public class MovimientoParabolico {
	 static final double G = 9.81;
	    static final Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {
	      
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

	   static double leer(String mensaje, double min, double max) {
	        while (true) {
	            System.out.print(mensaje);
	            if (!sc.hasNextLine()) {
	                System.exit(0);
	            }
	            try {
	                double valor = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
	                if (valor >= min && valor <= max) {
	                    return valor;
	                }
	            } catch (NumberFormatException e) {
	               
	            }
	            System.out.println("Valor no valido. Ingrese uno correcto.");
	        }
	    }

	    static void mostrarResultados(double angulo, double v0, double h0) {
	        double rad = Math.toRadians(angulo);
	        double vx = v0 * Math.cos(rad);
	        double vy = v0 * Math.sin(rad);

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