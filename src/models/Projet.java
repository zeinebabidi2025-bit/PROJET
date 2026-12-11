package models;

import java.util.List;
import java.util.ArrayList;

public abstract class Projet implements Contributable {
	
    private String nom;
    private double objectif;
    private double montantCollecte;
    private StatutProjet statut;
    private List<Contribution> contributions;
    
    @Override
    public void ajouterContribution(double montant) {
        montantCollecte += montant;
    }

	public Projet(String nom, double objectif, double montantCollecte, StatutProjet statut) {
		super();
		this.nom = nom;
		this.objectif = objectif;
		this.montantCollecte = montantCollecte;
		this.statut = statut;
		this.contributions = new ArrayList<>();
		
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public double getObjectif() {
		return objectif;
	}

	public void setObjectif(double objectif) {
		this.objectif = objectif;
	}

	public double getMontantCollecte() {
		return montantCollecte;
	}

	public void setMontantCollecte(double montantCollecte) {
		this.montantCollecte = montantCollecte;
	}

	public StatutProjet getStatut() {
		return statut;
	}

	public void setStatut(StatutProjet statut) {
		this.statut = statut;
	}

	public List<Contribution> getContributions() {
		return contributions;
	}

	public void setContributions(List<Contribution> contributions) {
		this.contributions = contributions;
	}
	

}
