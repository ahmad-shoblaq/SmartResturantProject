/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartresturantproject.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import smartresturantproject.utils.SceneManager;

/**
 * FXML Controller class
 *
 * @author Ahmad Monther Issa Shoblaq
 */

// Sign Up page
public class SignUpController implements Initializable {

    @FXML private TextField textFieldUsername;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField passwordFieldConfirm;
    @FXML private ChoiceBox<String> choiceBoxRole;
    @FXML private Label labelMessage;
    @FXML private Button buttonSignUp;
    @FXML private Button buttonBack;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        // fill the role dropdwn
        choiceBoxRole.setItems(FXCollections.observableArrayList("Admin", "Waiter", "Chef"));
        choiceBoxRole.setValue("Waiter");
    }

    // basic checks then fake-create the account
    @FXML
    private void handleSignUp(ActionEvent event) {
        String username = textFieldUsername.getText();
        String password = passwordField.getText();
        String confirm = passwordFieldConfirm.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            labelMessage.setText("Please fill in all fields");
            return;
        }
        
        if (!password.equals(confirm)) {
            labelMessage.setText("Passwords do not match");
            return;
        }
        
        labelMessage.setText("Account created successfully!");
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneManager.switchScene(buttonBack, "Login.fxml");
    }
}