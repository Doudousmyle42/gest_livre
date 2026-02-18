module sn.gestlivrefx {
    // JavaFX
    requires javafx.controls;
    requires javafx.fxml;

    // MySQL
    requires java.sql;
    requires mysql.connector.j;

    // Ouvrir les packages aux modules JavaFX (obligatoire pour FXML)
    opens sn.gestlivrefx to javafx.fxml;
    opens sn.gestlivrefx.controller to javafx.fxml;

    // Exporter les packages
    exports sn.gestlivrefx;
    exports sn.gestlivrefx.ConnectionDB;
}