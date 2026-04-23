/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package smartresturantproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Ahmad Monther Issa Shoblaq
 */
public class SmartResturantProject extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        
        // load login as first interface
        Parent root = FXMLLoader.load(getClass().getResource("/smartresturantproject/views/Login.fxml"));
        
        Scene scene = new Scene(root);
        
        stage.setTitle("Smart Restaurant");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}