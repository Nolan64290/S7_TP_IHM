module com.ihm.librairie {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.ihm.librairie to javafx.fxml;
    exports com.ihm.librairie;
    exports com.ihm.librairie.controleurs;
    opens com.ihm.librairie.controleurs to javafx.fxml;
    exports com.ihm.librairie.modeles;
    opens com.ihm.librairie.modeles to javafx.fxml;
}
