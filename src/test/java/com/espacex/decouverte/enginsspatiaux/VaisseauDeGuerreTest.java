package com.espacex.decouverte.enginsspatiaux;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static com.espacex.decouverte.enginsspatiaux.TypeVaisseau.*;

public class VaisseauDeGuerreTest {

    private VaisseauDeGuerre chasseur;
    private VaisseauDeGuerre fregate;
    private VaisseauDeGuerre croiseur;

    @BeforeEach
    void setUp() {
        chasseur = new VaisseauDeGuerre(CHASSEUR);
        chasseur.nbPassagers = 1;

        fregate = new VaisseauDeGuerre(FREGATE);
        fregate.nbPassagers = 20;

        croiseur = new VaisseauDeGuerre(CROISEUR);
        croiseur.nbPassagers = 50;
    }

    @Test
    void chasseurRejeteTouteLaCargaison() {
        DepassementTonnageException exception = assertThrows(
                DepassementTonnageException.class,
                () -> chasseur.emporterCargaison(50)
        );
        assertEquals(50, exception.tonnageEnExces);
    }

    @Test
    void fregateMoinsDeDouzePassagersRejeteTout() {
        fregate.nbPassagers = 5;
        assertThrows(DepassementTonnageException.class,
                () -> fregate.emporterCargaison(10));
    }

    @Test
    void fregateDouzePassagersAccepteCargaison() {
        fregate.nbPassagers = 12;
        assertDoesNotThrow(() -> fregate.emporterCargaison(20));
    }

    @Test
    void fregateDepassementCalculCorrect() {
        fregate.nbPassagers = 12;
        DepassementTonnageException exception = assertThrows(
                DepassementTonnageException.class,
                () -> fregate.emporterCargaison(30)
        );
        assertEquals(6, exception.tonnageEnExces);
    }

    @Test
    void armesDesactiveesParDefautFalse() {
        VaisseauCivil cible = new VaisseauCivil(CARGO);
        cible.blindage = 100;
        cible.resistanceDuBouclier = 10;
        chasseur.attaque(cible, "lasers", 3);
        assertEquals(50, cible.blindage);
        assertEquals(0, cible.resistanceDuBouclier);
    }

    @Test
    void armesDesactiveesBloqueAttaque() {
        VaisseauCivil cible = new VaisseauCivil(CARGO);
        cible.blindage = 100;
        cible.resistanceDuBouclier = 10;
        chasseur.desactiverArmes();
        chasseur.attaque(cible, "lasers", 3);
        assertEquals(100, cible.blindage);
        assertEquals(10, cible.resistanceDuBouclier);
    }

    @Test
    void activerArmesRepasseATrue() {
        chasseur.desactiverArmes();
        chasseur.activerArmes();
        VaisseauCivil cible = new VaisseauCivil(CARGO);
        cible.blindage = 100;
        cible.resistanceDuBouclier = 10;
        chasseur.attaque(cible, "lasers", 3);
        assertEquals(50, cible.blindage);
    }

    @Test
    void activerBouclierDesactiveArmes() {
        VaisseauCivil cible = new VaisseauCivil(CARGO);
        cible.blindage = 100;
        chasseur.activerBouclier();
        chasseur.attaque(cible, "lasers", 3);
        assertEquals(100, cible.blindage);
    }

    @Test
    void tonnageMaxFregateEstCinquante() {
        assertEquals(50, fregate.tonnageMax);
    }

    @Test
    void tonnageMaxCroiseurEstCent() {
        assertEquals(100, croiseur.tonnageMax);
    }
}