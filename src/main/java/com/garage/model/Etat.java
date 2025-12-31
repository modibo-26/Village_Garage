package com.garage.model;

public enum Etat {
	
    prisEnCharge("Pris en charge"),
    enCours("En cours"),
    termine("Terminé");

    private final String text;

    Etat(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}