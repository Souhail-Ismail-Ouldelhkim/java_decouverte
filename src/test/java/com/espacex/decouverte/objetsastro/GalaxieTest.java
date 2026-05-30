package com.espacex.decouverte.objetsastro;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Iterator;

public class GalaxieTest {

    private Galaxie galaxie;
    private PlaneteTellurique mercure;
    private PlaneteTellurique terre;
    private PlaneteGazeuse jupiter;
    private PlaneteGazeuse neptune;

    @BeforeEach
    void setUp() {
        galaxie = new Galaxie("Système Solaire");

        mercure = new PlaneteTellurique("Mercure", 2);
        mercure.distanceEtoile = 57.9f;

        terre = new PlaneteTellurique("Terre", 5);
        terre.distanceEtoile = 149.6f;

        jupiter = new PlaneteGazeuse("Jupiter");
        jupiter.distanceEtoile = 778.3f;

        neptune = new PlaneteGazeuse("Neptune");
        neptune.distanceEtoile = 4497.07f;
    }

    @Test
    void galaxieVideAuDepart() {
        assertEquals(0, galaxie.planetes.size());
    }

    @Test
    void nomGalaxieCorrect() {
        assertEquals("Système Solaire", galaxie.nom);
    }

    @Test
    void constructeurSansParametre() {
        Galaxie g = new Galaxie();
        assertNull(g.nom);
        assertEquals(0, g.planetes.size());
    }

    @Test
    void ajoutUnePlanete() {
        galaxie.planetes.add(mercure);
        assertEquals(1, galaxie.planetes.size());
    }

    @Test
    void pasDeDublons() {
        galaxie.planetes.add(mercure);
        galaxie.planetes.add(mercure);
        assertEquals(1, galaxie.planetes.size());
    }

    @Test
    void planetesTries() {
        galaxie.planetes.add(jupiter);
        galaxie.planetes.add(mercure);
        galaxie.planetes.add(neptune);
        galaxie.planetes.add(terre);

        Iterator<Planete> it = galaxie.planetes.iterator();
        assertEquals("Mercure", it.next().nom);
        assertEquals("Terre", it.next().nom);
        assertEquals("Jupiter", it.next().nom);
        assertEquals("Neptune", it.next().nom);
    }

    @Test
    void suppressionPlanete() {
        galaxie.planetes.add(mercure);
        galaxie.planetes.add(terre);
        galaxie.planetes.remove(mercure);
        assertEquals(1, galaxie.planetes.size());
        assertFalse(galaxie.planetes.contains(mercure));
    }

    @Test
    void contientPlanete() {
        galaxie.planetes.add(mercure);
        assertTrue(galaxie.planetes.contains(mercure));
        assertFalse(galaxie.planetes.contains(terre));
    }
}