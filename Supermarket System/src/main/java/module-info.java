module com.example.assignment1_1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires xstream;

    requires jdk.compiler;
    requires javafx.graphics;
    requires javafx.base;

    opens models to xstream;
    opens com.example.assignment1_1 to javafx.fxml;
    exports com.example.assignment1_1;
}