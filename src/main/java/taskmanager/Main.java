package taskmanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/taskmanager/view/MainWindow.fxml"));

        Scene scene = new Scene(loader.load(), 950, 600);
        scene.getStylesheets().add(
                getClass().getResource("/taskmanager/style.css").toExternalForm());

        stage.setTitle("Task Manager");
        stage.setScene(scene);
        stage.setMinWidth(700);
        stage.setMinHeight(450);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
