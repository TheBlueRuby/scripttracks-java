package xyz.avi.scripttracks.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory.IntegerSpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import xyz.avi.scripttracks.types.FaderList;
import xyz.avi.scripttracks.types.FaderState;
import xyz.avi.scripttracks.types.IModalController;
import xyz.avi.scripttracks.types.ScriptLine;

public class EditRowController implements IModalController<ScriptLine> {
    private ScriptLine currLine;

    @Override
    public void init() {
        lineNumSpinner.setValueFactory(new IntegerSpinnerValueFactory(0, Integer.MAX_VALUE)); // TODO: unique
        lineNumSpinner.getValueFactory().setValue(currLine.getLineNumber());
        cueTextbox.setText(currLine.getCue());
        lineTextbox.setText(currLine.getLineContents());
        notesTextbox.setText(currLine.getNotes());
        initDropdowns();
        initBandFader();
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

        FaderList faderStates = currLine.getFaders();

        faderDropdown1.getSelectionModel().select(faderStates.numGetFader(1));
        faderDropdown2.getSelectionModel().select(faderStates.numGetFader(2));
        faderDropdown3.getSelectionModel().select(faderStates.numGetFader(3));
        faderDropdown4.getSelectionModel().select(faderStates.numGetFader(4));
        faderDropdown5.getSelectionModel().select(faderStates.numGetFader(5));
        faderDropdown6.getSelectionModel().select(faderStates.numGetFader(6));
        faderDropdown7.getSelectionModel().select(faderStates.numGetFader(7));
        faderDropdown8.getSelectionModel().select(faderStates.numGetFader(8));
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
        this.currLine = new ScriptLine(currLine.getId(), cueTextbox.getText(), lineNumSpinner.getValue(),
                lineTextbox.getText(), notesTextbox.getText(), faders);

        Stage stage = (Stage) submitButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    private Slider bandFader;

    private void initBandFader() {
        double sliderMin = -12;
        double sliderMax = 4;
        final double MIN_DB = -65;
        final double MAX_DB = 10;

        bandFader.setLabelFormatter(new StringConverter<Double>() {
            @Override
            public String toString(Double sliderValue) {
                if (sliderValue == -10.0) {
                    return "-∞ dB";
                }
                double sliderValAbs = Math.abs(sliderValue);
                double dBValAbs;
                if (sliderValAbs <= 2) {
                    dBValAbs = sliderValAbs * 2.5;
                } else {
                    dBValAbs = Math.pow(2, sliderValAbs / 2) * 2.5;
                }
                double dBValue = Math.copySign(dBValAbs, sliderValue);
                return String.format("%.1f dB", dBValue);
            }

            @Override
            public Double fromString(String str) {
                return Double.valueOf(str);
            }
        });
    }
}
