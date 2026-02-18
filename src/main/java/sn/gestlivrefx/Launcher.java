package sn.gestlivrefx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Launcher extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Launcher.class.getClassLoader().getResource("AjouterLivre.fxml")
        );
        Scene scene = new Scene(loader.load());
        primaryStage.setTitle("Gestion des Livres - Ajouter");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}