package xyz.avi.scripttracks.types;

import java.util.Arrays;

import xyz.avi.scripttracks.types.Fader.FaderState;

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
            fadeArr[i] = Fader.fromString(String.valueOf(faderString.toCharArray()[i]));
        }
        return new FaderList(fadeArr);
    }

    @Override
    public String toString() {
        StringBuilder outString = new StringBuilder("");
        for (FaderState state : faders) {
            outString.append(Fader.asString(state));
        }
        return outString.toString();
    }

    public String logString() {
        StringBuilder outString = new StringBuilder("Faders: ");
        for (FaderState state : faders) {
            outString.append(Fader.asString(state));
        }
        return outString.toString();
    }

    public FaderState[] getFaders() {
        return faders;
    }

    public void setFaders(FaderState[] faders) {
        this.faders = faders;
    }

    public FaderState getFader(int faderNum) {
        if (faderNum >= 0 && faderNum < 8) {
            return faders[faderNum];
        } else {
            return FaderState.IDLE;
        }
    }

    public FaderState numGetFader(int faderNum) {
        return getFader(faderNum - 1);
    }

    public void setFader(int faderNum, FaderState state) {
        if (faderNum >= 0 && faderNum < 8) {
            faders[faderNum] = state;
        }
    }

    public void numSetFader(int faderNum, FaderState state) {
        setFader(faderNum - 1, state);
    }
}