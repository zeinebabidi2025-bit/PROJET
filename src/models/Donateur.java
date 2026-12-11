package models;

public class Donateur extends Utilisateur{
    public Donateur(String nom, String prenom, String email, String motDePasse) {
        super(nom, prenom, email, motDePasse);
    }

    @Override
    public String getRole() {
        return "Donateur";
    }
}
