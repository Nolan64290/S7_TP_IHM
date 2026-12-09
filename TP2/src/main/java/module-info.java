module com.ihm {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ihm.exo1 to javafx.fxml;
    exports com.ihm.exo1;

    opens com.ihm.exo2 to javafx.fxml;
    exports com.ihm.exo2;
}