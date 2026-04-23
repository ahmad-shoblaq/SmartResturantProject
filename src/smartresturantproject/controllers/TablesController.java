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
import smartresturantproject.models.Table;
import smartresturantproject.utils.SceneManager;

/**
 *
 * @author Ahmad Monther Issa Shoblaq
 */
// Tables page
public class TablesController implements Initializable {

    @FXML private TableView<Table> tableViewTables;
    @FXML private TableColumn<Table, Integer> columnTableNumber;
    @FXML private TableColumn<Table, Integer> columnCapacity;
    @FXML private TableColumn<Table, String> columnStatus;
    @FXML private Button buttonBack;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        // hook columns to the Table fields
        columnTableNumber.setCellValueFactory(new PropertyValueFactory<>("tableNumber"));
        columnCapacity.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        columnStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        // dummy data 
        ObservableList<Table> tables = FXCollections.observableArrayList(
            new Table(1, 2, "Available"),
            new Table(2, 4, "Occupied"),
            new Table(3, 4, "Reserved"),
            new Table(4, 6, "Available"),
            new Table(5, 2, "Occupied"),
            new Table(6, 8, "Available"),
            new Table(7, 4, "Reserved")
        );
        
        tableViewTables.setItems(tables);
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneManager.switchScene(buttonBack, "Dashboard.fxml");
    }
}