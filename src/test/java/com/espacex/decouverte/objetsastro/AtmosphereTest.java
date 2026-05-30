package com.espacex.decouverte.objetsastro;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AtmosphereTest {

    private Atmosphere atmosphere;

    @BeforeEach
    void setUp() {
        atmosphere = new Atmosphere();
        atmosphere.constituants.put("CO2", 95f);
        atmosphere.constituants.put("N2", 3f);
        atmosphere.constituants.put("AR", 1.5f);
        atmosphere.constituants.put("NO", 0.013f);
    }

    @Test
    void quatreConstituantsAjoutes() {
        assertEquals(4, atmosphere.constituants.size());
    }

    @Test
    void valeurCO2Correcte() {
        assertEquals(95f, atmosphere.constituants.get("CO2"));
    }

    @Test
    void valeurN2Correcte() {
        assertEquals(3f, atmosphere.constituants.get("N2"));
    }

    @Test
    void valeurNOCorrecte() {
        assertEquals(0.013f, atmosphere.constituants.get("NO"));
    }

    @Test
    void constituantInexistantRetourneNull() {
        assertNull(atmosphere.constituants.get("O2"));
    }

    @Test
    void ajoutNouveauConstituant() {
        atmosphere.constituants.put("O2", 0.1f);
        assertEquals(5, atmosphere.constituants.size());
        assertEquals(0.1f, atmosphere.constituants.get("O2"));
    }

    @Test
    void modificationConstituantExistant() {
        atmosphere.constituants.put("CO2", 96f);
        assertEquals(96f, atmosphere.constituants.get("CO2"));
        assertEquals(4, atmosphere.constituants.size());
    }

    @Test
    void atmosphereVideAuDepart() {
        Atmosphere nouvelleAtmosphere = new Atmosphere();
        assertEquals(0, nouvelleAtmosphere.constituants.size());
    }
}