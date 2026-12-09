module com.ihm.calculatrice {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ihm.calculatrice to javafx.fxml;
    exports com.ihm.calculatrice;
}