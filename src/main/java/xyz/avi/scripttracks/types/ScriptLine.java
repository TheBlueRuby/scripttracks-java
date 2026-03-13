package xyz.avi.scripttracks.types;

import java.util.UUID;

import javafx.beans.property.SimpleStringProperty;

public class ScriptLine {
    private UUID id;
    private String cue;
    private int lineNumber;
    private String lineContents;
    private String notes;
    private FaderList faders;

    public ScriptLine(UUID id, String cue, int lineNumber, String lineContents, String lineNotes, FaderList faders) {
        this.id = id;
        this.lineNumber = lineNumber;
        this.cue = cue;
        this.lineContents = lineContents;
        this.notes = lineNotes;
        this.faders = faders;
    }

    public ScriptLine(UUID id, String cue, String lineContents, FaderList faders) {
        this(id, cue, 0, lineContents, "", faders);
    }

    public ScriptLine(UUID id, String cue, String lineContents, String faderString) {
        this(id, cue, lineContents, FaderList.fromString(faderString));
    }

    public ScriptLine(UUID id, String cue, String lineContents) {
        this(id, cue, lineContents, new FaderList());
    }

    public ScriptLine(UUID id, String cue, int lineNumber, String lineContents, String lineNotes) {
        this(id, cue, lineNumber, lineContents, lineNotes, new FaderList());
    }

    public ScriptLine(UUID id, String cue, int lineNumber, String lineContents, String lineNotes, String faderString) {
        this(id, cue, lineNumber, lineContents, lineNotes, FaderList.fromString(faderString));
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
        outString.append("Number: ").append(lineNumber).append("\n");
        outString.append("Cue: ").append(cue).append("\n");
        outString.append("Line Contents: ").append(lineContents).append("\n");
        outString.append("Notes: ").append(notes).append("\n");
        outString.append("Faders: ").append(faders.toString()).append("\n");

        return outString.toString();
    }

    @Override
    public String toString() {
        StringBuilder outString = new StringBuilder();
        outString.append("ID: ").append(id.toString()).append(", ");
        outString.append("Number: ").append(lineNumber).append(", ");
        outString.append("Cue: ").append(cue).append(", ");
        outString.append("Line Contents: ").append(lineContents).append(", ");
        outString.append("Notes: ").append(notes).append(", ");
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

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
