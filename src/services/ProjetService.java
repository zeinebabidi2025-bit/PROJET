package services;

import java.util.List;
import java.util.ArrayList;
import models.Projet;

public class ProjetService {
	
	private List<Projet> projets = new ArrayList<>();
	
	public void ajouterProjet(Projet projet) {
	    projets.add(projet);
	}

}
