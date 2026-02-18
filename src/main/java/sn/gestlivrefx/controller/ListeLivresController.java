package sn.gestlivrefx.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import sn.gestlivrefx.model.Livre;
import sn.gestlivrefx.model.Type;
import sn.gestlivrefx.repository.LivreRepository;
import sn.gestlivrefx.repository.TypeLivreRepository;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class ListeLivresController implements Initializable {

    @FXML private TableView<Livre>          livresTable;
    @FXML private TableColumn<Livre, Number> colId;
    @FXML private TableColumn<Livre, String> colIsbn;
    @FXML private TableColumn<Livre, String> colAuteur;
    @FXML private TableColumn<Livre, String> colTitre;
    @FXML private TableColumn<Livre, Number> colPages;
    @FXML private TableColumn<Livre, Number> colAnnee;
    @FXML private TableColumn<Livre, String> colType;
    @FXML private TableColumn<Livre, Void>   colActions;
    @FXML private Label messageLabel;
    @FXML private Label compteurLabel;

    private final LivreRepository livreRepo = new LivreRepository();
    private final TypeLivreRepository typeRepo = new TypeLivreRepository();
    private ObservableList<Livre> livresList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurerColonnes();
        chargerTousLesLivres();
    }

    private void configurerColonnes() {
        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()));
        colIsbn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getIsbn()));
        colAuteur.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAuteur()));
        colTitre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitre()));
        colPages.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getNbPages()));
        colAnnee.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getAnneePub()));
        colType.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTypeName()));

        // Colonne Actions avec boutons Modifier et Supprimer
        colActions.setCellFactory(col -> new TableCell<>() {
            private final Button btnModifier  = new Button("✏ Modifier");
            private final Button btnSupprimer = new Button("🗑 Suppr.");
            private final HBox box = new HBox(5, btnModifier, btnSupprimer);

            {
                box.setPadding(new Insets(2));
                btnModifier.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white;" +
                        "-fx-font-size: 11px; -fx-padding: 3 8; -fx-background-radius: 4; -fx-cursor: hand;");
                btnSupprimer.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;" +
                        "-fx-font-size: 11px; -fx-padding: 3 8; -fx-background-radius: 4; -fx-cursor: hand;");

                btnModifier.setOnAction(e -> {
                    Livre livre = getTableView().getItems().get(getIndex());
                    ouvrirDialogModifier(livre);
                });

                btnSupprimer.setOnAction(e -> {
                    Livre livre = getTableView().getItems().get(getIndex());
                    confirmerSuppression(livre);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : box);
            }
        });
    }

    @FXML
    public void chargerTousLesLivres() {
        livresList.setAll(livreRepo.findAll());
        livresTable.setItems(livresList);
        compteurLabel.setText("Total : " + livresList.size() + " livre(s)");
        afficherInfo("");
    }

    @FXML
    private void filtrerPlusDe250() {
        List<Livre> filtres = livreRepo.findLivresPlusDe250Pages();
        livresTable.setItems(FXCollections.observableArrayList(filtres));
        compteurLabel.setText("Filtrés (>250 pages) : " + filtres.size() + " livre(s)");
        afficherInfo("📊 Affichage des livres de plus de 250 pages, triés par auteur.");
    }

    private void ouvrirDialogModifier(Livre livre) {
        // Récupérer les types
        List<Type> types = typeRepo.findAll();

        // Dialog personnalisé
        Dialog<Livre> dialog = new Dialog<>();
        dialog.setTitle("Modifier le livre");
        dialog.setHeaderText("Modifier : " + livre.getTitre());

        ButtonType validerBtn = new ButtonType("💾 Valider", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(validerBtn, ButtonType.CANCEL);

        // Champs
        TextField isbnF   = new TextField(livre.getIsbn());
        TextField auteurF = new TextField(livre.getAuteur());
        TextField titreF  = new TextField(livre.getTitre());
        TextField pagesF  = new TextField(String.valueOf(livre.getNbPages()));
        TextField anneeF  = new TextField(String.valueOf(livre.getAnneePub()));
        ComboBox<Type> typeC = new ComboBox<>(FXCollections.observableArrayList(types));

        // Sélectionner le type actuel
        types.stream()
                .filter(t -> t.getnom().equals(livre.getTypeName()))
                .findFirst()
                .ifPresent(typeC::setValue);

        // Mise en page
        javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.addRow(0, new Label("ISBN :"), isbnF);
        grid.addRow(1, new Label("Auteur :"), auteurF);
        grid.addRow(2, new Label("Titre :"), titreF);
        grid.addRow(3, new Label("Pages :"), pagesF);
        grid.addRow(4, new Label("Année :"), anneeF);
        grid.addRow(5, new Label("Type :"), typeC);
        isbnF.setPrefWidth(220); auteurF.setPrefWidth(220);
        titreF.setPrefWidth(220); typeC.setPrefWidth(220);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(bt -> {
            if (bt == validerBtn) {
                try {
                    livre.setIsbn(isbnF.getText().trim());
                    livre.setAuteur(auteurF.getText().trim());
                    livre.setTitre(titreF.getText().trim());
                    livre.setNbPages(Integer.parseInt(pagesF.getText().trim()));
                    livre.setAnneePub(Integer.parseInt(anneeF.getText().trim()));
                    if (typeC.getValue() != null)
                        livre.setTypeName(typeC.getValue().getnom());
                    return livre;
                } catch (NumberFormatException e) {
                    afficherErreur("⚠ Pages et Année doivent être des entiers.");
                }
            }
            return null;
        });

        Optional<Livre> result = dialog.showAndWait();
        result.ifPresent(l -> {
            livreRepo.update(l);
            chargerTousLesLivres();
            afficherSucces("✅ Livre \"" + l.getTitre() + "\" modifié avec succès.");
        });
    }

    private void confirmerSuppression(Livre livre) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation de suppression");
        alert.setHeaderText("Supprimer le livre ?");
        alert.setContentText("\"" + livre.getTitre() + "\" de " + livre.getAuteur() + " sera définitivement supprimé.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            livreRepo.delete(livre.getId());
            chargerTousLesLivres();
            afficherSucces("✅ Livre supprimé avec succès.");
        }
    }

    private void afficherSucces(String msg) {
        messageLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }

    private void afficherErreur(String msg) {
        messageLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }

    private void afficherInfo(String msg) {
        messageLabel.setStyle("-fx-text-fill: #2980b9; -fx-font-style: italic;");
        messageLabel.setText(msg);
    }
}