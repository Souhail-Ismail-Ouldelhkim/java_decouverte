package com.espacex.decouverte.enginsspatiaux;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DepassementTonnageExceptionTest {

    @Test
    void tonnageEnExcesCorrectementStocke() {
        DepassementTonnageException exception =
                new DepassementTonnageException(150);
        assertEquals(150, exception.tonnageEnExces);
    }

    @Test
    void messageCorrectementFormate() {
        DepassementTonnageException exception =
                new DepassementTonnageException(150);
        assertEquals(
                "La cargaison ne peut être chargée car elle présente un excès de 150",
                exception.getMessage()
        );
    }

    @Test
    void estUneException() {
        DepassementTonnageException exception =
                new DepassementTonnageException(50);
        assertTrue(exception instanceof Exception);
    }

    @Test
    void estCheckedPasRuntimeException() {
        DepassementTonnageException exception =
                new DepassementTonnageException(50);
        assertInstanceOf(Exception.class, exception);
    }

    @Test
    void tonnageZero() {
        DepassementTonnageException exception =
                new DepassementTonnageException(0);
        assertEquals(0, exception.tonnageEnExces);
    }
}