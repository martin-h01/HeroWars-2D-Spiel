package herowars;

public class Opponent {
    private int life;

    public Opponent(int initialLife) {
        life = initialLife;
    }

    public void takeDamage() {
        life = 0; // Hier wird angenommen, dass der Gegner sofort besiegt wird
    }

    public int getLife() {
        return life;
    }
}
