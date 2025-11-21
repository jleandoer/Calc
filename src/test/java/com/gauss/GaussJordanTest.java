package com.gauss;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GaussJordanTest {

    @Test
    public void testSistemaSimple() {
        double[][] matriz = {
            { 2, 1, 5 },
            { 1, -1, 1 }
        };

        double[] sol = GaussJordan.resolver(matriz);

        assertEquals(2.0, sol[0], 0.0001);
        assertEquals(1.0, sol[1], 0.0001);
    }

    @Test
    public void testPivoteCero() {
        double[][] matriz = {
            { 0, 1, 2 },
            { 1, 3, 4 }
        };

        assertThrows(IllegalArgumentException.class,
            () -> GaussJordan.resolver(matriz));
    }
}
