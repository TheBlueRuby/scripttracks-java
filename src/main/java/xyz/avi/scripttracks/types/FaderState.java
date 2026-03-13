package xyz.avi.scripttracks.types;

public enum FaderState {
    IDLE,
    MOVE_UP,
    MOVE_DOWN,
    LEAD_LEVEL,
    ENS_LEVEL,
    SPEECH_LEVEL,
    CUT;

    public static FaderState fromString(String stateStr) {
        FaderState val;
        switch (stateStr) {
            case "I" -> val = IDLE;
            case "U" -> val = MOVE_UP;
            case "D" -> val = MOVE_DOWN;
            case "L" -> val = LEAD_LEVEL;
            case "E" -> val = ENS_LEVEL;
            case "S" -> val = SPEECH_LEVEL;
            case "X" -> val = CUT;
            default  -> val = IDLE;
        }
        return val;
    }

    public String asString() {
        String val;
        switch (this) {
            case IDLE -> val = "I";
            case MOVE_UP -> val = "U";
            case MOVE_DOWN -> val = "D";
            case LEAD_LEVEL -> val = "L";
            case ENS_LEVEL -> val = "E";
            case SPEECH_LEVEL -> val = "s";
            case CUT -> val = "X";
            default -> throw new AssertionError();
        }
        return val;
    }

    public String dispString() {
        String val;
        switch (this) {
            case IDLE -> val = " ";
            case MOVE_UP -> val = "↑";
            case MOVE_DOWN -> val = "↓";
            case LEAD_LEVEL -> val = "^";
            case ENS_LEVEL -> val = "&";
            case SPEECH_LEVEL -> val = "=";
            case CUT -> val = "✕";
            default -> throw new AssertionError();
        }
        return val;
    }
}
