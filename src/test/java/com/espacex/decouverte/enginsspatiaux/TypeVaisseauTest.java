package com.espacex.decouverte.enginsspatiaux;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static com.espacex.decouverte.enginsspatiaux.TypeVaisseau.*;

public class TypeVaisseauTest {

    @Test
    void nomChasseurCorrect() {
        assertEquals("Chasseur", CHASSEUR.nom);
    }

    @Test
    void nomFregateCorrect() {
        assertEquals("Frégate", FREGATE.nom);
    }

    @Test
    void nomCroiseurCorrect() {
        assertEquals("Croiseur", CROISEUR.nom);
    }

    @Test
    void nomCargoCorrect() {
        assertEquals("Cargo", CARGO.nom);
    }

    @Test
    void nomVaisseauMondeCorrect() {
        assertEquals("Vaisseau-Monde", VAISSEAUMONDE.nom);
    }

    @Test
    void cinqTypesExistent() {
        assertEquals(5, TypeVaisseau.values().length);
    }

    @Test
    void valueOfChasseurFonctionne() {
        assertEquals(CHASSEUR, TypeVaisseau.valueOf("CHASSEUR"));
    }

    @Test
    void valueOfVaisseauMondeFonctionne() {
        assertEquals(VAISSEAUMONDE, TypeVaisseau.valueOf("VAISSEAUMONDE"));
    }
}