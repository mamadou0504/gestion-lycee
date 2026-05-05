package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        try {

            Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));

            Scene scene = new Scene(root);

            // 🔥 LIGNE IMPORTANTE (ajout du CSS)
            scene.getStylesheets().add(getClass().getResource("/view/style.css").toExternalForm());
           // scene.getStylesheets().add(getClass().getResource("/Style.css").toExternalForm());

            primaryStage.setTitle("Gestion de Lycée");
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        launch(args);
    }
}