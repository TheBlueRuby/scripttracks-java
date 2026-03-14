package xyz.avi.scripttracks.ui;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;
import xyz.avi.scripttracks.App;
import xyz.avi.scripttracks.FileIO;
import xyz.avi.scripttracks.types.FaderList;
import xyz.avi.scripttracks.types.ScriptLine;
import xyz.avi.scripttracks.types.ScriptTable;

public class TableViewController implements Initializable {
    @FXML
    private VBox root;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        initTable();

        lineColumn.maxWidthProperty().bind(scriptTable.widthProperty().multiply(0.8));
        lineColumn.prefWidthProperty().bind(scriptTable.widthProperty().multiply(0.5));

        notesColumn.maxWidthProperty().bind(scriptTable.widthProperty().multiply(0.8));
        notesColumn.prefWidthProperty().bind(scriptTable.widthProperty().multiply(0.5));
    }

    // -------- Menu --------

    // File
    @FXML
    private MenuItem menuFileOpen;

    @FXML
    public void openFile() {
        System.out.println("Open File...");

        Stage stage = (Stage) root.getScene().getWindow();

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open ScriptTrack File");
        fileChooser.getExtensionFilters().addAll(
                new ExtensionFilter("ScriptTrack File", "*.xst"),
                new ExtensionFilter("XML File", "*.xml"),
                new ExtensionFilter("All Files", "*.*"));
        File chosenFile = fileChooser.showOpenDialog(stage);
        App.setCurrentFile(chosenFile);
        App.setAppScriptTable(FileIO.readFile(chosenFile.toPath()));
        refreshTable();
    }

    @FXML
    private MenuItem menuFileSave;

    @FXML
    public void saveFile() {
        System.out.println("Save File...");
        if (App.getCurrentFile() == null) {
            saveFileAs();
        } else {
            FileIO.saveFile(App.getAppScriptTable(), App.getCurrentFile().toPath());
        }
    }

    @FXML
    private MenuItem menuFileSaveAs;

    @FXML
    public void saveFileAs() {
        System.out.println("Save File As...");

        Stage stage = (Stage) root.getScene().getWindow();

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save ScriptTrack File");
        fileChooser.getExtensionFilters().addAll(
                new ExtensionFilter("ScriptTrack File", "*.xst"),
                new ExtensionFilter("XML File", "*.xml"),
                new ExtensionFilter("All Files", "*.*"));
        fileChooser.setInitialFileName("New Script");
        File chosenFile = fileChooser.showSaveDialog(stage);
        FileIO.saveFile(App.getAppScriptTable(), chosenFile.toPath());
    }

    @FXML
    MenuItem menuFileClose;

    @FXML
    public void closeFile() {
        System.out.println("Close");
        App.setCurrentFile(null);
        App.setAppScriptTable(new ScriptTable());
        refreshTable();
    }

    // Edit
    @FXML
    private MenuItem menuEditInsert;

    @FXML
    public void insertRow() {
        System.out.println("Insert");
        ScriptTable appTable = App.getAppScriptTable();
        appTable.add(new ScriptLine());
        App.setAppScriptTable(appTable);
        refreshTable();
        scriptTable.getSelectionModel().clearAndSelect(appTable.size() - 1);
        editRow();

    }

    @FXML
    private MenuItem menuEditModify;

    @FXML
    public void editRow() {
        refreshTable();
        ScriptLine currItem = scriptTable.getSelectionModel().getSelectedItem();
        System.out.println("Editing: " + currItem);
        try {
            EditRowController controller = (EditRowController) App.showModal("EditRow", root.getScene().getWindow(),
                    currItem, 960, 800);
            ScriptTable appTable = App.getAppScriptTable();
            appTable.set(appTable.indexOf(currItem), controller.getModalItem());
            App.setAppScriptTable(appTable);

        } catch (IOException ex) {
            System.getLogger(TableViewController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        refreshTable();
    }

    @FXML
    private MenuItem menuEditDelete;

    @FXML
    public void deleteRow() {
        ScriptLine currItem = scriptTable.getSelectionModel().getSelectedItem();
        System.out.println("Deleting: " + currItem);
        App.getAppScriptTable().remove(currItem);
        refreshTable();
    }

    // View
    @FXML
    private MenuItem menuViewRefresh;

    @FXML
    public void refreshTable() {
        ScriptTable table = App.getAppScriptTable();
        System.out.println("Refresh " + table.toString());
        scriptList = FXCollections.observableArrayList(table);
        scriptTable.setItems(scriptList);
    }

    // -------- Toolbar --------
    @FXML
    private Button toolbarAdd;
    @FXML
    private Button toolbarEdit;
    @FXML
    private Button toolbarDelete;

    // -------- Table --------

    private void initTable() {
        numColumn.setCellValueFactory(new PropertyValueFactory<>("lineNumber"));
        cueColumn.setCellValueFactory(new PropertyValueFactory<>("cue"));
        lineColumn.setCellValueFactory(new PropertyValueFactory<>("lineContents"));
        notesColumn.setCellValueFactory(new PropertyValueFactory<>("notes"));

        dca1Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(1));
        dca2Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(2));
        dca3Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(3));
        dca4Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(4));
        dca5Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(5));
        dca6Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(6));
        dca7Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(7));
        dca8Col.setCellValueFactory(cellData -> cellData.getValue().getFaderProp(8));

        scriptTable.setItems(scriptList);
    }

    @FXML
    private TableView<ScriptLine> scriptTable;
    @FXML
    private TableColumn<ScriptLine, Integer> numColumn;
    @FXML
    private TableColumn<ScriptLine, String> cueColumn;
    @FXML
    private TableColumn<ScriptLine, String> lineColumn;
    @FXML
    private TableColumn<ScriptLine, String> notesColumn;

    @FXML
    private TableColumn<ScriptLine, FaderList> faderColumn;
    @FXML
    private TableColumn<ScriptLine, String> dca1Col;
    @FXML
    private TableColumn<ScriptLine, String> dca2Col;
    @FXML
    private TableColumn<ScriptLine, String> dca3Col;
    @FXML
    private TableColumn<ScriptLine, String> dca4Col;
    @FXML
    private TableColumn<ScriptLine, String> dca5Col;
    @FXML
    private TableColumn<ScriptLine, String> dca6Col;
    @FXML
    private TableColumn<ScriptLine, String> dca7Col;
    @FXML
    private TableColumn<ScriptLine, String> dca8Col;
    @FXML
    private TableColumn<ScriptLine, String> bandCol;

    public ObservableList<ScriptLine> scriptList = FXCollections.observableArrayList(App.getAppScriptTable());

}
