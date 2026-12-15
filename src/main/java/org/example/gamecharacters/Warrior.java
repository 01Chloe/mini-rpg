package org.example.gamecharacters;

import java.util.Random;

public class Warrior extends GameCharacter {
    private final Random random = new Random();

    public Warrior(int maxHp, int strength, String name) {
        super(maxHp, strength, name);
    }

    // 30% - 100%
    @Override
    public int randomDamage() {
        int min = getStrength() * 30 / 100;
        return random.nextInt(min, getStrength() + 1);
    }
}
