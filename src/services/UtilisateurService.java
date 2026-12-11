package services;
import models.Utilisateur;
import java.util.ArrayList;

public class UtilisateurService {
    private static ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
    // L'utilisateur actuellement connecté (null si personne)
    private static Utilisateur utilisateurConnecte = null;


    // Vérifier si un email est déjà utilisé
    public static boolean emailExiste(String email) {
        for (Utilisateur u : utilisateurs) {
            if (u.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }
    // Inscrire un nouveau utilisateur
    public static boolean inscrire(Utilisateur utilisateur) {
        if (emailExiste(utilisateur.getEmail())) {
            return false;
        }
        utilisateurs.add(utilisateur);
        return true;
    }
    // Connexion
    public static Utilisateur connecter(String email, String motDePasse) {
        for (Utilisateur u : utilisateurs) {
            if (u.getEmail().equals(email) && u.getMotDePasse().equals(motDePasse)) {
                utilisateurConnecte = u;
                return u;
            }
        }
        return null;
    }
    // Renvoie l'utilisateur actuellement connecté
    public static Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    // Déconnexion : plus personne n'est connecté
    public static void deconnecter() {
        utilisateurConnecte = null;
    }

    // Renvoie la liste des utilisateurs
    public static ArrayList<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

}
