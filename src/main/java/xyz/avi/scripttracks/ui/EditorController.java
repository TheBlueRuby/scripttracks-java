package xyz.avi.scripttracks.ui;

import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;

public class EditorController {

    // -------- Menu --------

    // File
    @FXML
    private MenuItem menuFileOpen;
    @FXML
    public void openFile() { //TODO: impl
        System.out.println("Open File...");
    }

    @FXML
    private MenuItem menuFileSave;
    @FXML
    public void saveFile() {//TODO: impl
        System.out.println("Save File...");    
    }
    
    @FXML
    private MenuItem menuFileSaveAs;
    @FXML
    public void saveAsFile() {//TODO: impl
        System.out.println("Save File As...");    
    }

    // Edit    
    @FXML
    private MenuItem menuEditInsert;
    public void insertRow() {
        System.out.println("Insert");
    }

    @FXML
    private MenuItem menuEditDelete;
    public void deleteRow() {
        System.out.println("Delete");
    }
    
}
