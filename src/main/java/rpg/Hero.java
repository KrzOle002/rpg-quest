package rpg;

import java.util.ArrayList;
import java.util.List;

public abstract class Hero extends GameCharacter {

    private int experience = 0;
    private final List<Usable> inventory = new ArrayList<>();

    public Hero(String name, int lifePoints, int strength) {
        super(name, lifePoints, strength);
    }

    public void gainExperience(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Otrzymane doświadczenie nie może być ujemne");
        }
        experience = experience + amount;

    }

    public void fight(Monster monster) {
        int round = 1;
        while (this.isAlive() && monster.isAlive()) {
            System.out.println("\n--- Runda " + round + " ---");
            this.attack(monster);
            if (monster.isAlive()) {
                monster.attack(this);
            }
            System.out.println(this);
            System.out.println(monster);
            regenerateIfPossible(this);
            regenerateIfPossible(monster);
            round++;
        }
        if (this.isAlive()) {
            this.gainExperience(monster.getExperienceReward());
            System.out.println("\n" + this.getName() + " pokonuje " + monster.getName());
        } else {
            System.out.println("\n" + monster.getName() + " pokonuje " + this.getName());
        }
    }

    public void addItem(Usable item) {
        inventory.add(item);
    }

    public  boolean hasItem(String name) {
        for (Usable item : inventory) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public void useItem(String name) {
        for (Usable item : inventory) {
            if (item.getName().equals(name)) {
                item.use(this);
                inventory.remove(item);
                return;
            }
        }
        System.out.println("Brak przedmiotu: " + name);
    }

    private void regenerateIfPossible(GameCharacter character) {
        if (character.isAlive() && character instanceof Regenerating r) {
            r.regenerate();
        }
    }

    @Override
    public String toString() {
        return super.toString() + " XP: " + this.experience;
    }
}
