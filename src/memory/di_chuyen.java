package memory;

public class di_chuyen {
    public int moves = 0;

    public void tangLuot(ui ui) {
        moves++;
        ui.Move.setText(" Lượt: "+moves);
    }

    public void reset(ui ui) {
        moves = 0;
        ui.Move.setText(" Lượt: "+moves);
    }

    public int getMoves() {
        return moves;
    }
}
