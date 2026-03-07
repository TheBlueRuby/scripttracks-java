package xyz.avi.scripttracks.types;

import java.util.Arrays;

public class FaderList {
    private FaderState[] faders = new FaderState[8];

    public FaderList() {
        Arrays.fill(faders, FaderState.IDLE);
    }

    public FaderList(FaderState[] faders) {
        this.faders = faders;
    }

    public static FaderList fromString(String faderString) {
        FaderState[] fadeArr = new FaderState[8];
        for (int i = 0; i < 8; i++) {
            switch (faderString.toCharArray()[i]) {
                case 'I' -> fadeArr[i] = FaderState.IDLE;
                case 'U' -> fadeArr[i] = FaderState.MOVE_UP;
                case 'D' -> fadeArr[i] = FaderState.MOVE_DOWN;
                default -> fadeArr[i] = FaderState.IDLE;
            }
        }
        return new FaderList(fadeArr);
    }

    @Override
    public String toString() {
        StringBuilder outString = new StringBuilder("");
        for (FaderState state : faders) {
            switch (state) {
                case FaderState.IDLE -> outString.append("I");
                case FaderState.MOVE_UP -> outString.append("U");
                case FaderState.MOVE_DOWN -> outString.append("D");
                default -> throw new AssertionError();
            }
        }
        return outString.toString();
    }

    public String logString() {
        StringBuilder outString = new StringBuilder("Faders: ");
        for (FaderState state : faders) {
            switch (state) {
                case FaderState.IDLE -> outString.append("I");
                case FaderState.MOVE_UP -> outString.append("U");
                case FaderState.MOVE_DOWN -> outString.append("D");
                default -> throw new AssertionError();
            }
        }
        return outString.toString();
    }

    public FaderState[] getFaders() {
        return faders;
    }

    public void setFaders(FaderState[] faders) {
        this.faders = faders;
    }
}