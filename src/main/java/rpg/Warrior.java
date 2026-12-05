package rpg;

import java.util.Random;

public class Warrior extends Hero {

    private final Random random = new Random();

    public Warrior(String name, int lifePoints, int strength) {
        super(name, lifePoints, strength);
    }

    @Override
    protected int calculateDamage() {
        if (random.nextInt(4) == 0) {
            System.out.println("KRYTYK!");
            return getStrength() * 2;
        }
        return getStrength();
    }

}
