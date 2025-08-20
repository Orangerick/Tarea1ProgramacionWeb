module com.example.calculadoravectoresfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.calculadoravectoresfx to javafx.fxml;
    exports com.example.calculadoravectoresfx;
}