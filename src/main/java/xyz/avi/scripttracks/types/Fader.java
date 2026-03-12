package xyz.avi.scripttracks.types;

public class Fader {
    public enum FaderState {
        IDLE,
        MOVE_UP,
        MOVE_DOWN,
        CUT
    }

    public static FaderState fromString(String stateStr) {
        FaderState val;
        switch (stateStr) {
            case "I" -> val = FaderState.IDLE;
            case "U" -> val = FaderState.MOVE_UP;
            case "D" -> val = FaderState.MOVE_DOWN;
            case "X" -> val = FaderState.CUT;
            default -> val = FaderState.IDLE;
        }
        return val;
    }

    public static String asString(FaderState state) {
        String val;
        switch (state) {
            case FaderState.IDLE -> val = "I";
            case FaderState.MOVE_UP -> val = "U";
            case FaderState.MOVE_DOWN -> val = "D";
            case FaderState.CUT -> val = "X";
            default -> throw new AssertionError();
        }
        return val;
    }

    public static String dispString(FaderState state) {
        String val;
        switch (state) {
            case FaderState.IDLE -> val = " ";
            case FaderState.MOVE_UP -> val = "↑";
            case FaderState.MOVE_DOWN -> val = "↓";
            case FaderState.CUT -> val = "X";
            default -> throw new AssertionError();
        }
        return val;
    }
}
