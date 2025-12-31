package com.garage.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.garage.model.Etat;
import com.garage.model.Voiture;

public class VoitureDAO {
	
	public void ajouterVoiture(Voiture voiture) {
		Connection conn = ConnexionDB.getConnection();
		String sql = "INSERT INTO voitures VALUES (?, ?, ?, ?)";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, voiture.getImmatriculation());
			ps.setString(2, voiture.getMarque());
			ps.setString(3, voiture.getModele());
			ps.setString(4, voiture.getEtat().name());
			
			ps.executeUpdate();
			ps.close();
		} catch (SQLException e) {
			 System.out.println("Erreur dans l'ajout de la voiture");
		}
		
		ConnexionDB.fermerConnection(conn);
	}
	
	
	public void modifierVoiture(String immatriculation, Voiture voiture) {
		Connection conn = ConnexionDB.getConnection();
		String sql = "UPDATE voitures SET immatriculation =?, marque=?, modele=?, etat=? WHERE immatriculation =?";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, voiture.getImmatriculation());
			ps.setString(2, voiture.getMarque());
			ps.setString(3, voiture.getModele());
			ps.setString(4, voiture.getEtat().name());
			ps.setString(5, immatriculation);
			
			ps.executeUpdate();
			ps.close();
		} catch (SQLException e) {
			 System.out.println("Erreur dans la modification de la voiture");
		}
		
		ConnexionDB.fermerConnection(conn);
	}
	
	public void supprimerVoiture(String immatriculation) {
		Connection conn = ConnexionDB.getConnection();
		String sql = "DELETE FROM voitures WHERE immatriculation = ?";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, immatriculation);
			
			ps.executeUpdate();
			ps.close();
		} catch (SQLException e) {
			 System.out.println("Erreur dans la suppression de la voiture");
		}
		
		ConnexionDB.fermerConnection(conn);
	}
	
	public ArrayList<Voiture> recupererToutesLesVoiture() {
		ArrayList<Voiture> voitures = new ArrayList<>();
		Connection conn = ConnexionDB.getConnection();
		String sql = "SELECT * FROM voitures";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Voiture voiture = new Voiture(
					rs.getString("immatriculation"), 
					rs.getString("marque"), 
					rs.getString("modele"), 
					Etat.valueOf(rs.getString("etat")));
				voitures.add(voiture);
			}
			ps.close();
			rs.close();
		} catch (SQLException e) {
			 System.out.println("Erreur dans la recuperation des voitures");
		}
		
		ConnexionDB.fermerConnection(conn);
		return voitures;
	}
	
	public Voiture recupererVoitureParImmatriculation(String immatriculation) {
		Connection conn = ConnexionDB.getConnection();
		String sql = "SELECT * FROM voitures WHERE immatriculation = ?";
		Voiture voiture = null;
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, immatriculation);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				voiture = new Voiture(
					rs.getString("immatriculation"), 
					rs.getString("marque"), 
					rs.getString("modele"), 
					Etat.valueOf(rs.getString("etat")));
				rs.close();
				ps.close();
				ConnexionDB.fermerConnection(conn);
				return voiture;
			}
		 	ps.close();
		} catch (SQLException e) {
		 	 System.out.println("Erreur dans la recuperation des voitures");
		}
		
		ConnexionDB.fermerConnection(conn);
		return voiture;
	}
	
	
	

}
