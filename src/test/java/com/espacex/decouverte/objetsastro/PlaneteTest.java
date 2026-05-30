package com.espacex.decouverte.objetsastro;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlaneteTest {

    private PlaneteTellurique mars;
    private PlaneteTellurique terre;
    private PlaneteGazeuse jupiter;

    @BeforeEach
    void setUp() {
        mars = new PlaneteTellurique("Mars", 4);
        mars.distanceEtoile = 227.9f;

        terre = new PlaneteTellurique("Terre", 5);
        terre.distanceEtoile = 149.6f;

        jupiter = new PlaneteGazeuse("Jupiter");
        jupiter.distanceEtoile = 778.3f;
    }

    @Test
    void marsEtTerreNeSontPasEgales() {
        assertNotEquals(mars, terre);
    }

    @Test
    void deuxMarsAvecMemeNomSontEgales() {
        PlaneteTellurique mars2 = new PlaneteTellurique("Mars", 2);
        assertEquals(mars, mars2);
    }

    @Test
    void terreEstPlusProcheQueMars() {
        assertTrue(terre.compareTo(mars) < 0);
    }

    @Test
    void marsEstPlusEloigneeQueTerre() {
        assertTrue(mars.compareTo(terre) > 0);
    }

    @Test
    void memePlaneteComparaisonZero() {
        assertEquals(0, mars.compareTo(mars));
    }

    @Test
    void rotationRetourneNombreTours() {
        assertEquals(1, mars.rotation(400));
        assertEquals(2, mars.rotation(720));
        assertEquals(0, mars.rotation(100));
    }

    @Test
    void revolutionRetourneNombreTours() {
        assertEquals(-9, mars.revolution(-3542));
        assertEquals(2, jupiter.revolution(800));
    }

    @Test
    void hashCodeEgalPourMemeNom() {
        PlaneteTellurique mars2 = new PlaneteTellurique("Mars", 2);
        assertEquals(mars.hashCode(), mars2.hashCode());
    }

    @Test
    void hashCodeDifferentPourNomsDistincts() {
        assertNotEquals(mars.hashCode(), terre.hashCode());
    }

    @Test
    void nbPlanetesDecouvertesIncremente() {
        int avant = Planete.nbPlanetesDecouvertes;
        new PlaneteTellurique("Nouvelle", 1);
        assertEquals(avant + 1, Planete.nbPlanetesDecouvertes);
    }
}