module com.ihm.convertisseur {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ihm.convertisseur to javafx.fxml;
    exports com.ihm.convertisseur;
}