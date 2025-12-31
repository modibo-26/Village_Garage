package com.garage.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.garage.dao.VoitureDAO;
import com.garage.model.Etat;
import com.garage.model.Voiture;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/")
public class Servlet extends HttpServlet {

	
	@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("je suis dans le get");
		VoitureDAO dao = new VoitureDAO();
		ArrayList<Voiture> voitures = dao.recupererToutesLesVoiture();

		request.setAttribute("voitures", voitures);
//	    request.getRequestDispatcher("/index.jsp").forward(request, response);
	    request.getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
		
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	VoitureDAO dao = new VoitureDAO();
    	
    	
        String action = request.getParameter("action");
        
        
        if (action != null) {
	        if (action.equals("ajouter")) {
	        	Voiture voiture = new Voiture(
	    			request.getParameter("immatriculation"), 
	    			request.getParameter("marque"), 
	    			request.getParameter("modele"),
	    			Etat.valueOf(request.getParameter("etat")));
	        	
	        	dao.ajouterVoiture(voiture);
	        	
	        } else if (action.equals("modifier")) {
	        	String immatriculation = request.getParameter("immatriculationM");
	        	Voiture voiture = new Voiture(
	    			request.getParameter("immatriculation"), 
	    			request.getParameter("marque"), 
	    			request.getParameter("modele"),
	    			Etat.valueOf(request.getParameter("etat")));
	        	
	        	dao.modifierVoiture(immatriculation, voiture);
	        	
	        } else if (action.equals("supprimer")) {
	        	String immatriculation = request.getParameter("immatriculation");
	        	
	        	dao.supprimerVoiture(immatriculation);
	        	

	        }
	        
	        response.sendRedirect(request.getContextPath() + "/");

        }
    }
	
}
