package org.example.bankapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BankApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/bankapp/bank.fxml"));
                Scene scene = new Scene(loader.load(), 650, 450);
                stage.setTitle("سیستم بانکی");
                stage.setScene(scene);
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
