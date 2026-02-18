package sn.gestlivrefx.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import sn.gestlivrefx.model.Livre;
import sn.gestlivrefx.model.Type;
import sn.gestlivrefx.repository.LivreRepository;
import sn.gestlivrefx.repository.TypeLivreRepository;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AjouterLivreController implements Initializable {

    @FXML private TextField isbnField;
    @FXML private TextField auteurField;
    @FXML private TextField titreField;
    @FXML private TextField nbPagesField;
    @FXML private TextField anneeField;
    @FXML private ComboBox<Type> typeCombo;
    @FXML private Label messageLabel;

    private final LivreRepository livreRepo = new LivreRepository();
    private final TypeLivreRepository typeRepo = new TypeLivreRepository();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Charger les types dans le ComboBox
        List<Type> types = typeRepo.findAll();
        typeCombo.setItems(FXCollections.observableArrayList(types));
    }

    @FXML
    private void enregistrer() {
        // Validation
        if (isbnField.getText().isEmpty() || auteurField.getText().isEmpty()
                || titreField.getText().isEmpty() || nbPagesField.getText().isEmpty()
                || anneeField.getText().isEmpty() || typeCombo.getValue() == null) {
            afficherErreur("⚠ Veuillez remplir tous les champs.");
            return;
        }

        int nbPages, annee;
        try {
            nbPages = Integer.parseInt(nbPagesField.getText().trim());
            annee   = Integer.parseInt(anneeField.getText().trim());
        } catch (NumberFormatException e) {
            afficherErreur("⚠ Nombre de pages et Année doivent être des nombres entiers.");
            return;
        }

        Livre livre = new Livre(
                isbnField.getText().trim(),
                auteurField.getText().trim(),
                titreField.getText().trim(),
                nbPages,
                annee,
                typeCombo.getValue().getnom()
        );

        livreRepo.insert(livre);
        afficherSucces("✅ Livre \"" + livre.getTitre() + "\" enregistré avec succès !");
        vider();
    }

    @FXML
    private void ouvrirListe() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ListeLivres.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Gestion des Livres - Liste");
            stage.setScene(new Scene(loader.load()));
            stage.setMinWidth(900);
            stage.setMinHeight(600);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            afficherErreur("Erreur lors de l'ouverture de la liste.");
        }
    }

    @FXML
    private void vider() {
        isbnField.clear();
        auteurField.clear();
        titreField.clear();
        nbPagesField.clear();
        anneeField.clear();
        typeCombo.setValue(null);
    }

    private void afficherErreur(String msg) {
        messageLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }

    private void afficherSucces(String msg) {
        messageLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }
}