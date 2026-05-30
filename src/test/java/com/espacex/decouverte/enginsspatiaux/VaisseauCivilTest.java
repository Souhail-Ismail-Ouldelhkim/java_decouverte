package com.espacex.decouverte.enginsspatiaux;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static com.espacex.decouverte.enginsspatiaux.TypeVaisseau.*;

public class VaisseauCivilTest {

    private VaisseauCivil cargo;
    private VaisseauCivil vaisseauMonde;

    @BeforeEach
    void setUp() {
        cargo = new VaisseauCivil(CARGO);
        cargo.nbPassagers = 10;

        vaisseauMonde = new VaisseauCivil(VAISSEAUMONDE);
        vaisseauMonde.nbPassagers = 500;
    }

    @Test
    void tonnageMaxCargoEstCinqCents() {
        assertEquals(500, cargo.tonnageMax);
    }

    @Test
    void tonnageMaxVaisseauMondeEstDeuxMille() {
        assertEquals(2000, vaisseauMonde.tonnageMax);
    }

    @Test
    void chargementNormalSansException() {
        assertDoesNotThrow(() -> cargo.emporterCargaison(300));
    }

    @Test
    void chargementExactCapaciteMaxSansException() {
        assertDoesNotThrow(() -> cargo.emporterCargaison(500));
    }

    @Test
    void depassementLeveException() {
        assertThrows(DepassementTonnageException.class,
                () -> cargo.emporterCargaison(600));
    }

    @Test
    void tonnageEnExcesCorrect() {
        DepassementTonnageException exception = assertThrows(
                DepassementTonnageException.class,
                () -> cargo.emporterCargaison(600)
        );
        assertEquals(100, exception.tonnageEnExces);
    }

    @Test
    void deuxChargementsCumulatifs() throws DepassementTonnageException {
        cargo.emporterCargaison(300);
        DepassementTonnageException exception = assertThrows(
                DepassementTonnageException.class,
                () -> cargo.emporterCargaison(300)
        );
        assertEquals(100, exception.tonnageEnExces);
    }

    @Test
    void tonnageActuelMisAJour() throws DepassementTonnageException {
        cargo.emporterCargaison(200);
        assertDoesNotThrow(() -> cargo.emporterCargaison(300));
    }

    @Test
    void typeEstFinal() {
        assertEquals(CARGO, cargo.type);
    }
}