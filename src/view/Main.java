package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Donateur;
import services.UtilisateurService;

public class Main extends Application{
    @Override
    public void start(Stage stage) throws Exception {
        // Compte de test
        UtilisateurService.inscrire(new Donateur("Ben foulen", "foulen", "foulen@mail.com", "1234"));
        Parent root = FXMLLoader.load(getClass().getResource("connexion.fxml"));
        stage.setTitle("YedFelYed");
        stage.setScene(new Scene(root));
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }



}
