package com.espacex.decouverte.objetsastro;

import com.espacex.decouverte.enginsspatiaux.TypeVaisseau;
import com.espacex.decouverte.enginsspatiaux.VaisseauCivil;
import com.espacex.decouverte.enginsspatiaux.VaisseauDeGuerre;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlaneteTelluriqueTest {

    private PlaneteTellurique terre;
    private VaisseauDeGuerre chasseur;
    private VaisseauCivil cargo;

    @BeforeEach
    void setUp() {
        terre = new PlaneteTellurique("Terre", 3);
        terre.distanceEtoile = 149.6f;

        chasseur = new VaisseauDeGuerre(TypeVaisseau.CHASSEUR);
        chasseur.nbPassagers = 1;

        cargo = new VaisseauCivil(TypeVaisseau.CARGO);
        cargo.nbPassagers = 10;
    }

    @Test
    void placeDisponibleAuDepart() {
        assertTrue(terre.restePlaceDisponible(chasseur));
        assertTrue(terre.restePlaceDisponible(cargo));
    }

    @Test
    void accostageDesactiveArmesVaisseauDeGuerre() {
        terre.accueillirVaisseaux(chasseur);
        VaisseauCivil cible = new VaisseauCivil(TypeVaisseau.CARGO);
        cible.blindage = 100;
        chasseur.attaque(cible, "lasers", 3);
        assertEquals(100, cible.blindage);
    }

    @Test
    void totalVisiteursIncrementeApresAccostage() {
        terre.accueillirVaisseaux(chasseur);
        assertEquals(1, terre.totalVisiteurs);
        terre.accueillirVaisseaux(cargo);
        assertEquals(11, terre.totalVisiteurs);
    }

    @Test
    void baieGuerreEtBaieCivileSeparees() {
        VaisseauDeGuerre chasseur2 = new VaisseauDeGuerre(TypeVaisseau.CHASSEUR);
        VaisseauDeGuerre chasseur3 = new VaisseauDeGuerre(TypeVaisseau.CHASSEUR);

        terre.accueillirVaisseaux(chasseur, chasseur2, chasseur3);

        VaisseauDeGuerre chasseur4 = new VaisseauDeGuerre(TypeVaisseau.CHASSEUR);
        assertFalse(terre.restePlaceDisponible(chasseur4));

        assertTrue(terre.restePlaceDisponible(cargo));
    }

    @Test
    void planeteTelluriqueEstHabitable() {
        assertTrue(terre instanceof Habitable);
    }

    @Test
    void accueillirPlusieursVaisseaux() {
        VaisseauCivil cargo2 = new VaisseauCivil(TypeVaisseau.CARGO);
        cargo2.nbPassagers = 5;
        terre.accueillirVaisseaux(cargo, cargo2);
        assertEquals(15, terre.totalVisiteurs);
    }

    @Test
    void baiePleinePasDePlace() {
        PlaneteTellurique petitePlanete = new PlaneteTellurique("Petite", 1);
        VaisseauDeGuerre chasseur2 = new VaisseauDeGuerre(TypeVaisseau.CHASSEUR);
        petitePlanete.accueillirVaisseaux(chasseur);
        assertFalse(petitePlanete.restePlaceDisponible(chasseur2));
    }
}