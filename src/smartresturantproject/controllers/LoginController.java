/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartresturantproject.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import smartresturantproject.utils.SceneManager;

/**
 * FXML Controller class
 *
 * @author Ahmad Monther Issa Shoblaq
 */

// Login page
public class LoginController implements Initializable {

    @FXML private Label labelTitle;
    @FXML private TextField textFieldUsername;
    @FXML private PasswordField passwordField;
    @FXML private Label labelError;
    @FXML private Button buttonLogin;
    @FXML private Button buttonSignUp;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    // check if admin/12345 then go dashboard
    @FXML
    private void handleLogin(ActionEvent event) {
        String username = textFieldUsername.getText();
        String password = passwordField.getText();
        
        if (username.equals("admin") && password.equals("12345")) {
            SceneManager.switchScene(buttonLogin, "Dashboard.fxml");
        } else {
            labelError.setText("Invalid username or password");
        }
    }

    @FXML
    private void handleSignUp(ActionEvent event) {
        SceneManager.switchScene(buttonSignUp, "SignUp.fxml");
    }
}