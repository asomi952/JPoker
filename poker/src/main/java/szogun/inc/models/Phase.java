package szogun.inc.models;

public enum Phase {
    PREFLOP(1),
    FLOP(2),
    TURN(3),
    RIVER(4),
    SHOWDOWN(5);
    private int turn;

    Phase(int turn) {
        this.turn = turn;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

}
