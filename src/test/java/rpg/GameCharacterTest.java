package rpg;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameCharacterTest {

    @Test
    void takeDamageReducesLifePoints() {
        Troll troll = new Troll("Troll", 50, 10, 0);
        troll.takeDamage(20);
        assertEquals(30, troll.getLifePoints());
    }

    @Test
    void negativeDamageThrowsException() {
        Troll troll = new Troll("Troll", 50, 10, 0);
        assertThrows(IllegalArgumentException.class, () -> troll.takeDamage(-5));
    }

    @Test
    void notTakingMoreDamageThanHp(){
        Troll troll = new Troll("Troll", 50, 10, 0);
        troll.takeDamage(60);
        assertEquals(0, troll.getLifePoints());
    }

    @Test
    void notHealingAboveMaximum(){
        Troll troll = new Troll("Troll", 50, 10, 0);
        troll.heal(100);
        assertEquals(50, troll.getLifePoints());
    }

    @Test
    void healingDeadCharacterThrowsException() {
        Troll troll = new Troll("Troll", 50, 10, 0);
        troll.takeDamage(60);
        assertThrows(IllegalStateException.class, () -> troll.heal(20));
    }

    @Test
    void createCharacterThrowsExceptions(){
        assertThrows(IllegalArgumentException.class, () -> new Troll("", 50, 10, 0));
        assertThrows(IllegalArgumentException.class, () -> new Troll("Troll", 0, 10, 0));
        assertThrows(IllegalArgumentException.class, () -> new Troll("Troll", 50, -10, 0));
    }
}