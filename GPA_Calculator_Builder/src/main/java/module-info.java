module com.example.gpa_calculator_builder {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.gpa_calculator_builder to javafx.fxml;
    exports com.example.gpa_calculator_builder;
}