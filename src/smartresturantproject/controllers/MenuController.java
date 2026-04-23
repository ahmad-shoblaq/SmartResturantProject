/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartresturantproject.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import smartresturantproject.models.MenuItem;
import smartresturantproject.utils.SceneManager;

/**
 * FXML Controller class
 *
 * @author Ahmad Monther Issa Shoblaq
 */

// Menu page
public class MenuController implements Initializable {

    @FXML private TableView<MenuItem> tableViewMenu;
    @FXML private TableColumn<MenuItem, Integer> columnId;
    @FXML private TableColumn<MenuItem, String> columnName;
    @FXML private TableColumn<MenuItem, String> columnCategory;
    @FXML private TableColumn<MenuItem, Double> columnPrice;
    @FXML private Button buttonBack;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        // hook columns to MenuItem fields
        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        columnName.setCellValueFactory(new PropertyValueFactory<>("name"));
        columnCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        columnPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        // dummy menu items
        ObservableList<MenuItem> menuItems = FXCollections.observableArrayList(
            new MenuItem(1, "Margherita Pizza", "Main", 12.99),
            new MenuItem(2, "Caesar Salad", "Starter", 7.50),
            new MenuItem(3, "Grilled Chicken", "Main", 15.99),
            new MenuItem(4, "Tomato Soup", "Starter", 5.99),
            new MenuItem(5, "Cheesecake", "Dessert", 6.50),
            new MenuItem(6, "Coca-Cola", "Drink", 2.50),
            new MenuItem(7, "Beef Burger", "Main", 13.99),
            new MenuItem(8, "Ice Cream", "Dessert", 4.99),
            new MenuItem(9, "Orange Juice", "Drink", 3.50)
        );
        
        tableViewMenu.setItems(menuItems);
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneManager.switchScene(buttonBack, "Dashboard.fxml");
    }
}