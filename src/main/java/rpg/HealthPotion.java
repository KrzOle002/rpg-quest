package rpg;

public class HealthPotion implements  Usable{

    private final int healAmount;
    private final String name;

    public HealthPotion(String name, int healAmount){
        this.name = name;
        this.healAmount = healAmount;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void use(Hero hero) {
        hero.heal(healAmount);
    }
}
