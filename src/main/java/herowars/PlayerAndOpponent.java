package herowars;

import java.util.Random;

public abstract class PlayerAndOpponent {

    Random r = new Random();
    protected int playerhealth = 20+r.nextInt(10); // zwischen 20 und 30 --> da 20+10 //kleinste ist 20
    protected int opphealth1 = r.nextInt(playerhealth);  //kleinste ist 1 --> also 21      größte ist 59
    protected int opphealth2 = r.nextInt(40);
    protected int opphealth3 = 30+r.nextInt(40);;
    protected int opphealth4 = 15+r.nextInt(15);
    protected int opphealth5 = 20+r.nextInt(40);
    protected int opphealth6 = 20+r.nextInt(70);
    protected int opphealth7 = 100+r.nextInt(20);
    protected int opphealth8 = 200+r.nextInt(150);
    protected int opphealth9 = 100+r.nextInt(100);
    protected int opphealth10 = 500+r.nextInt(200);
    protected int opphealth11 = 500+r.nextInt(1000);
    protected int opphealth12 = 1000+r.nextInt(2000);
    protected int opphealth13 = 1000+r.nextInt(500);
    protected int opphealth14 = 1000+r.nextInt(1000);
    public abstract void initialize();
}
