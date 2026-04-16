module com.example.libreria2libros {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.libreria2libros to javafx.fxml;
    exports com.example.libreria2libros;
}