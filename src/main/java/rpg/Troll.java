package rpg;

public class Troll extends Monster implements Regenerating {
    public Troll(String name, int lifePoints, int strength, int experienceReward) {
        super(name, lifePoints, strength, experienceReward);
    }

    @Override
    public void regenerate() {
        heal(5);
        System.out.println( this.getName() + " leczy się za 5 HP" );
    }
}
