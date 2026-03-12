package xyz.avi.scripttracks.types;

import java.util.UUID;

import javafx.beans.property.SimpleStringProperty;

public class ScriptLine {
    private UUID id;
    private String cue;
    private String lineContents;
    private FaderList faders;

    public ScriptLine(UUID id, String cue, String lineContents, FaderList faders) {
        this.id = id;
        this.cue = cue;
        this.lineContents = lineContents;
        this.faders = faders;
    }

    public ScriptLine(UUID id, String cue, String lineContents, String faderString) {
        this(id, cue, lineContents, FaderList.fromString(faderString));
    }

    public ScriptLine(UUID id, String cue, String lineContents) {
        this(id, cue, lineContents, new FaderList());
    }

    public ScriptLine(String cue, String lineContents, FaderList faders) {
        this(UUID.randomUUID(), cue, lineContents, faders);
    }    

    public ScriptLine(String cue, String lineContents, String faderString) {
        this(cue, lineContents, FaderList.fromString(faderString));
    }

    public ScriptLine(String cue, String lineContents) {
        this(cue, lineContents, new FaderList());
    }

    public ScriptLine(String cue) {
        this(cue, "Lorem Ipsum...");
    }

    public ScriptLine() {
        this("Cue Name");
    }

    public String logString() {
        StringBuilder outString = new StringBuilder();
        outString.append("ID: ").append(id.toString()).append("\n");
        outString.append("Cue: ").append(cue).append("\n");
        outString.append("Line Contents: ").append(lineContents).append("\n");
        outString.append("Faders: ").append(faders.toString()).append("\n");

        return outString.toString();
    }

    @Override
    public String toString() {
        StringBuilder outString = new StringBuilder();
        outString.append("ID: ").append(id.toString()).append(", ");
        outString.append("Cue: ").append(cue).append(", ");
        outString.append("Line Contents: ").append(lineContents).append(", ");
        outString.append("Faders: ").append(faders.toString());

        return outString.toString();
    }

    public SimpleStringProperty getFaderProp(int faderNum) {
        return new SimpleStringProperty(faders.numGetFader(faderNum).dispString());
    }


    public String getLineContents() {
        return lineContents;
    }

    public void setLineContents(String lineContents) {
        this.lineContents = lineContents;
    }

    public String getCue() {
        return cue;
    }

    public void setCue(String cue) {
        this.cue = cue;
    }

    public FaderList getFaders() {
        return faders;
    }

    public void setFaders(FaderList faders) {
        this.faders = faders;
    }

    public UUID getId() {
        return id;
    }
}
