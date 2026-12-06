package rpg;

public class ManaPotion implements Usable {

    private final int manaAmount;
    private final String name;

    public ManaPotion(String name, int manaAmount){
        this.manaAmount = manaAmount;
        this.name=name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void use(Hero hero) {
        if (hero instanceof Mage mage) {
            mage.restoreMana(manaAmount);
            System.out.println(mage.getName() + " pije " + name + " i odzyskuje " + manaAmount + " many");
        } else {
            System.out.println(hero.getName() + " pije " + name + ", ale nic nie czuje");
        }
    }
}
