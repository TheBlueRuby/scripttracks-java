package xyz.avi.scripttracks;

import java.io.File;
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import xyz.avi.scripttracks.types.IModalController;
import xyz.avi.scripttracks.types.ScriptTable;

/**
 * JavaFX App
 */
public class App extends Application {
    public static ScriptTable appScriptTable;
    public static File currentFile;

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        setAppScriptTable(new ScriptTable());

        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("TableView.fxml"));
        scene = new Scene(fxmlLoader.load(), 1280, 720);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public static <T> IModalController<T> showModal(String fxml, Window owner, T modalItem, int width, int height) throws IOException {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        Parent root = fxmlLoader.load(); 
        IModalController<T> controller = fxmlLoader.getController();
        controller.setModalItem(modalItem);
        controller.init();

        scene = new Scene(root, width, height);
        stage.setScene(scene);

        stage.initOwner(owner);
        stage.initModality(Modality.WINDOW_MODAL);

        stage.showAndWait();
        
        return controller;

    }

    public static ScriptTable getAppScriptTable() {
        return appScriptTable;
    }

    public static void setAppScriptTable(ScriptTable appScriptTable) {
        App.appScriptTable = appScriptTable;
    }

    public static File getCurrentFile() {
        return currentFile;
    }

    public static void setCurrentFile(File currentFile) {
        App.currentFile = currentFile;
    }

}