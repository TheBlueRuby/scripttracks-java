package xyz.avi.scripttracks.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory.IntegerSpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import xyz.avi.scripttracks.types.FaderList;
import xyz.avi.scripttracks.types.FaderState;
import xyz.avi.scripttracks.types.IModalController;
import xyz.avi.scripttracks.types.ScriptLine;

public class EditRowController implements IModalController<ScriptLine> {
    private ScriptLine currLine;

    @Override
    public void init() {
        lineNumSpinner.setValueFactory(new IntegerSpinnerValueFactory(0, Integer.MAX_VALUE)); //TODO: unique vals
        cueTextbox.setText(currLine.getCue());
        lineTextbox.setText(currLine.getLineContents());
        notesTextbox.setText(currLine.getNotes());
        initDropdowns();
    }

    @Override
    public void setModalItem(ScriptLine line) {
        System.out.println(line);
        this.currLine = line;
    }

    @Override
    public ScriptLine getModalItem() {
        return this.currLine;
    }


    @FXML
    private Spinner<Integer> lineNumSpinner;
    @FXML
    private TextField cueTextbox;
    @FXML
    private TextArea lineTextbox;
    @FXML
    private TextArea notesTextbox;

    @FXML
    private ChoiceBox<FaderState> faderDropdown1;
    @FXML
    private ChoiceBox<FaderState> faderDropdown2;
    @FXML
    private ChoiceBox<FaderState> faderDropdown3;
    @FXML
    private ChoiceBox<FaderState> faderDropdown4;
    @FXML
    private ChoiceBox<FaderState> faderDropdown5;
    @FXML
    private ChoiceBox<FaderState> faderDropdown6;
    @FXML
    private ChoiceBox<FaderState> faderDropdown7;
    @FXML
    private ChoiceBox<FaderState> faderDropdown8;

    private void initDropdowns() {
        faderDropdown1.getItems().addAll(FaderState.values());
        faderDropdown2.getItems().addAll(FaderState.values());
        faderDropdown3.getItems().addAll(FaderState.values());
        faderDropdown4.getItems().addAll(FaderState.values());
        faderDropdown5.getItems().addAll(FaderState.values());
        faderDropdown6.getItems().addAll(FaderState.values());
        faderDropdown7.getItems().addAll(FaderState.values());
        faderDropdown8.getItems().addAll(FaderState.values());

        faderDropdown1.getSelectionModel().selectFirst();
        faderDropdown2.getSelectionModel().selectFirst();
        faderDropdown3.getSelectionModel().selectFirst();
        faderDropdown4.getSelectionModel().selectFirst();
        faderDropdown5.getSelectionModel().selectFirst();
        faderDropdown6.getSelectionModel().selectFirst();
        faderDropdown7.getSelectionModel().selectFirst();
        faderDropdown8.getSelectionModel().selectFirst();
    }
    
    @FXML
    private Button submitButton;

    @FXML
    public void submit() {
        System.out.println("Submit");

        FaderState[] faderStates = {
            faderDropdown1.getSelectionModel().getSelectedItem(),
            faderDropdown2.getSelectionModel().getSelectedItem(),
            faderDropdown3.getSelectionModel().getSelectedItem(),
            faderDropdown4.getSelectionModel().getSelectedItem(),
            faderDropdown5.getSelectionModel().getSelectedItem(),
            faderDropdown6.getSelectionModel().getSelectedItem(),
            faderDropdown7.getSelectionModel().getSelectedItem(),
            faderDropdown8.getSelectionModel().getSelectedItem()
        };

        FaderList faders = new FaderList(faderStates);
        this.currLine = new ScriptLine(currLine.getId(), cueTextbox.getText(), lineNumSpinner.getValue(), lineTextbox.getText(), notesTextbox.getText(), faders);

        Stage stage = (Stage) submitButton.getScene().getWindow();
        stage.close();
    }
}
