package rpg;

public class Mage extends Hero implements Regenerating {
    private static final int SPELL_COST = 10;
    private static final int MAX_MANA = 30;
    private static final int MANA_REGEN = 5;

    private int mana = MAX_MANA;

    public Mage(String name, int lifePoints, int strength) {
        super(name, lifePoints, strength);
    }

    @Override
    protected int calculateDamage() {
        if (mana >= SPELL_COST) {
            mana -= SPELL_COST;
            System.out.println("Atak magiczny! (mana: " + mana + ")");
            return getStrength() * 2;
        }
        System.out.println("Brak many, atak kosturem!");
        return getStrength() / 2;
    }

    @Override
    public void regenerate() {
        restoreMana(MANA_REGEN);
    }

    public void restoreMana(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Mana nie może być ujemna");
        }
        mana = Math.min(MAX_MANA, mana + amount);
    }

    public boolean isLowMana() {
        return mana < SPELL_COST;
    }

}
