package com.espacex.decouverte.objetsastro;

import java.util.Objects;

public abstract class Planete implements Comparable<Planete> {
    public String nom;
    public int diametre;
    public float distanceEtoile;
    public Atmosphere atmosphere;
    public static String forme = "Sphérique";
    public static int nbPlanetesDecouvertes = 0;

    public Planete(String nom) {
        this.nom = nom;
        nbPlanetesDecouvertes++;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Planete autre = (Planete) obj;
        return nom.equals(autre.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom);
    }

    @Override
    public int compareTo(Planete autre) {
        return Float.compare(this.distanceEtoile, autre.distanceEtoile);
    }

    public final int revolution(int degres) {
        System.out.println("Je suis la planète " + nom
                + " et je tourne autour de mon étoile de " + degres + " degrés.");
        return degres / 360;
    }

    public final int rotation(int degres) {
        System.out.println("Je suis la planète " + nom
                + " et je tourne sur moi-même de " + degres + " degrés.");
        return degres / 360;
    }

    public static String expansion(double distance) {
        if (distance < 14) {
            return "Oh la la mais c'est super rapide !";
        } else {
            return "Je rêve ou c'est plus rapide que la lumière ?";
        }
    }
}