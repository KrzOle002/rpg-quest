package rpg;

public class Troll extends Monster implements Regenerating {
    public Troll(String name, int lifePoints, int strength, int experienceReward) {
        super(name, lifePoints, strength, experienceReward);
    }

    @Override
    public void attack(GameCharacter target) {
        target.calculateDamage();
        regenerate();
        System.out.println( this.getName() + " leczy się za 5 HP" );
    }

    @Override
    protected int calculateDamage() {
        return 0;
    }

    @Override
    public void regenerate() {
        heal(5);
    }
}
