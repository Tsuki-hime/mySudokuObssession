package org.tsuki;

public class Cell {

    byte value;
    boolean given;
    short candidatesMask;

    public Cell() {
    }

    public byte getValue() {
        return value;
    }

    public void setValue(byte value) {
        this.value = value;
    }

    public boolean isGiven() {
        return given;
    }

    public void setGiven(boolean given) {
        this.given = given;
    }

    public short getCandidatesMask() {
        return candidatesMask;
    }

    public void setCandidatesMask(short candidatesMask) {
        this.candidatesMask = candidatesMask;
    }
}
