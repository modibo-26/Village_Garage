package com.garage.model;

public class Voiture {
	
	private String immatriculation;
	private String marque;
	private String modele;
	private Etat etat;
	
	
	public Voiture(String immatriculation, String marque, String modele, Etat etat) {
		this.immatriculation = immatriculation;
		this.marque = marque;
		this.modele = modele;
		this.etat = etat;
	}
	
	public String toString() {
		return ("Immatriculation: " + this.immatriculation + " Marque: " + marque + " Modele: " + modele + " Etat: " + etat);
	}


	public String getImmatriculation() {
		return immatriculation;
	}


	public void setImmatriculation(String immatriculation) {
		this.immatriculation = immatriculation;
	}


	public String getMarque() {
		return marque;
	}


	public void setMarque(String marque) {
		this.marque = marque;
	}


	public String getModele() {
		return modele;
	}


	public void setModele(String modele) {
		this.modele = modele;
	}


	public Etat getEtat() {
		return etat;
	}


	public void setEtat(Etat etat) {
		this.etat = etat;
	}

}
