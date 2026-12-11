package models;

public class ProjetSocial extends Projet {
	private String publicCible;
	private int beneficiaires;
	
	//getters w setters
	public String getPublicCible() {
		return publicCible;
	}
	public void setPublicCible(String publicCible) {
		this.publicCible = publicCible;
	}
	public int getBeneficiaires() {
		return beneficiaires;
	}
	public void setBeneficiaires(int beneficiaires) {
		this.beneficiaires = beneficiaires;
	}
	public ProjetSocial(String nom, double objectif, double montantCollecte, StatutProjet statut, String publicCible,
			int beneficiaires) {
		super(nom, objectif, montantCollecte, statut);
		this.publicCible = publicCible;
		this.beneficiaires = beneficiaires;
	}
	
	

}

