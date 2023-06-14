package herowars;

public class Player {

    private int life;

    public Player(int initialLife) {
        life = initialLife;
    }

    public void attack(Opponent opponent) {
        // Reduziere die Lebenspunkte des Gegners
        opponent.takeDamage();

        // Füge dem Leben des Helden die Lebenspunkte des besiegten Gegners hinzu
        life += opponent.getLife();
    }

    public int getLife() {
        return life;
    }

}
