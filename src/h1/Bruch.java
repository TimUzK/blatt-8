package h1;

public class Bruch {

    private int zaehler;
    private int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y) {
        if (y == 0) {
            return x;
        } else {
            return ggT(y, x % y);
        }
    }

    public void shorten() {
        int absGGT = Math.abs(ggT(zaehler, nenner));

        if (absGGT != 0) {
            this.zaehler /= absGGT;
            this.nenner /= absGGT;
        }
    }

    public boolean hasSameValueAs (Bruch b) {
        long rechteSeite = (long) this.zaehler * b.nenner; 
        long linkeSeite = (long) this.nenner * b.zaehler;
        return rechteSeite == linkeSeite; 
    }

    @Override
    public String toString() {
        return zaehler + "/" + nenner;
    }
}
