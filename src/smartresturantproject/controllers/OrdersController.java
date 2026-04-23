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
import smartresturantproject.models.Order;
import smartresturantproject.utils.SceneManager;

/**
 * FXML Controller class
 *
 * @author Ahmad Monther Issa Shoblaq
 */

// Orders page
public class OrdersController implements Initializable {

    @FXML private TableView<Order> tableViewOrders;
    @FXML private TableColumn<Order, Integer> columnOrderId;
    @FXML private TableColumn<Order, Integer> columnTableNumber;
    @FXML private TableColumn<Order, String> columnItems;
    @FXML private TableColumn<Order, Double> columnTotal;
    @FXML private TableColumn<Order, String> columnStatus;
    @FXML private Button buttonBack;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        // hook colums to Order fields
        columnOrderId.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        columnTableNumber.setCellValueFactory(new PropertyValueFactory<>("tableNumber"));
        columnItems.setCellValueFactory(new PropertyValueFactory<>("items"));
        columnTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        columnStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        // fake orders
        ObservableList<Order> orders = FXCollections.observableArrayList(
            new Order(101, 2, "Margherita Pizza, Coca-Cola", 15.49, "Pending"),
            new Order(102, 5, "Beef Burger, Orange Juice", 17.49, "Preparing"),
            new Order(103, 3, "Caesar Salad, Tomato Soup", 13.49, "Served"),
            new Order(104, 7, "Grilled Chicken, Ice Cream", 20.98, "Paid"),
            new Order(105, 1, "Cheesecake, Coca-Cola", 9.00, "Pending")
        );
        
        tableViewOrders.setItems(orders);
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneManager.switchScene(buttonBack, "Dashboard.fxml");
    }
}