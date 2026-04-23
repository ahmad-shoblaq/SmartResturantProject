/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartresturantproject.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

/**
 *
 * @author Ahmad Monther Issa Shoblaq
 */

// Handles page switching so I dont repeat FXNLLoader everywhere
public class SceneManager {

    public static void switchScene(Node source, String fxmlFileName) {
        try {
            // load the new fxml
            Parent root = FXMLLoader.load(
                SceneManager.class.getResource("/smartresturantproject/views/" + fxmlFileName)
            );
            
            // grab the currnet window and swap scene
            Stage stage = (Stage) source.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
            
        } catch (Exception e) {
            System.out.println("Error loading scene: " + fxmlFileName);
            e.printStackTrace();
        }
    }
}