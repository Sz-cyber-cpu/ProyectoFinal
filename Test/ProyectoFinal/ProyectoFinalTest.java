package ProyectoFinal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ProyectoFinalTest {
    private static final double DELTA = 0.01;

    @Test
    void testValoresPorDefecto() {
        double angulo = 45;
        double v0 = 20;
        double h0 = 10;

        assertEquals(3.47, MPLimpio01.calcularTiempoVuelo(angulo, v0, h0), DELTA);
        assertEquals(20.19, MPLimpio01.calcularAlturaMaxima(angulo, v0, h0), DELTA);
        assertEquals(49.08, MPLimpio01.calcularAlcance(angulo, v0, h0), DELTA);
        assertEquals(24.42, MPLimpio01.calcularVelocidadImpacto(angulo, v0, h0), DELTA);
    }

    @Test
    void testDisparoDesdeElSuelo() {
        double v0 = 20;
        double esperadoAlcance = (v0 * v0) / 9.81;

        assertEquals(esperadoAlcance, MPLimpio01.calcularAlcance(45, v0, 0), DELTA);
        assertEquals(v0, MPLimpio01.calcularVelocidadImpacto(45, v0, 0), DELTA);
    }

    @Test
    void testAnguloNegativo() {
        assertEquals(50.0, MPLimpio01.calcularAlturaMaxima(-30, 15, 50), DELTA);
    }
}