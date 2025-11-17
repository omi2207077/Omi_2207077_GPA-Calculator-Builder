package com.example.gpa_calculator_builder;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

public class CourseEntryController implements Initializable {

    @FXML
    private TextField courseNameField;

    @FXML
    private TextField courseCodeField;

    @FXML
    private TextField courseCreditField;

    @FXML
    private TextField teacher1Field;

    @FXML
    private TextField teacher2Field;

    @FXML
    private ComboBox<String> gradeComboBox;

    @FXML
    private ComboBox<String> gradeCombo;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        gradeComboBox.getItems().addAll("A+", "A", "A-", "B+", "B", "B-", "C+", "C", "D", "F");
    }

    // Add your button handlers later here
}

