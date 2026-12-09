module com.ihm.simulateur {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ihm.simulateur to javafx.fxml;
    exports com.ihm.simulateur;
}