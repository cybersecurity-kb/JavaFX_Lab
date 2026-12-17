
module javafx.lab {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.calculator to javafx.fxml;
    opens org.example.shapes to javafx.fxml;

    exports org.example.calculator;
    exports org.example.shapes;

    exports org.example.geometry2d;
}