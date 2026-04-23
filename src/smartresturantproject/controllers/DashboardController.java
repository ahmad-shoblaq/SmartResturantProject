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
import smartresturantproject.utils.SceneManager;

/**
 * FXML Controller class
 *
 * @author Ahmad Monther Issa Shoblaq
 */

// Dashboard page - the menu to everything
public class DashboardController implements Initializable {

    @FXML private Button buttonMenu;
    @FXML private Button buttonTables;
    @FXML private Button buttonOrders;
    @FXML private Button buttonLogout;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    private void handleMenu(ActionEvent event) {
        SceneManager.switchScene(buttonMenu, "Menu.fxml");
    }

    @FXML
    private void handleTables(ActionEvent event) {
        SceneManager.switchScene(buttonTables, "Tables.fxml");
    }

    @FXML
    private void handleOrders(ActionEvent event) {
        SceneManager.switchScene(buttonOrders, "Orders.fxml");
    }

    // back to login basically
    @FXML
    private void handleLogout(ActionEvent event) {
        SceneManager.switchScene(buttonLogout, "Login.fxml");
    }
}