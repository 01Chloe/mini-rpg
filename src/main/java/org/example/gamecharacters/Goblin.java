package org.example.gamecharacters;

import java.util.Random;

public class Goblin extends GameCharacter {
    private final Random random = new Random();

    public Goblin(int maxHp, int strength, String name) {
        super(maxHp, strength, name);
    }

    // 0% - 100%
    @Override
    public int randomDamage() {
        return random.nextInt(getStrength() + 1);
    }
}
