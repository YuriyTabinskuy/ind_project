
package org.example.demo4;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SimpleBookApp extends Application {

    private static final String APP_TITLE = "Простий Каталог Книг";

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(SimpleBookApp.class.getResource("simple-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600); // Фіксований розмір

        stage.setTitle(APP_TITLE);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}