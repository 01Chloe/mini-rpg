package org.example.gamecharacters;

import java.util.Random;

public abstract class GameCharacter {
    private final int maxHp;
    private int hp;
    private final int strength;
    private final String name;

    private static final int INITIAL_POTIONS = 1;
    private static final int POTION_MIN_HEAL_PERCENT = 10;
    private static final int POTION_MAX_HEAL_PERCENT = 30;
    private int potions = INITIAL_POTIONS;
    private final Random random = new Random();

    public GameCharacter(int maxHp, int strength, String name) {
        this.maxHp = maxHp;
        this.hp = this.maxHp;
        this.strength = strength;
        this.name = name;
    }

    public abstract int randomDamage();

    public int attack(GameCharacter target) {
        if (!isAlive()) {
            throw new IllegalStateException(name + " est mort et ne peut pas attaquer");
        }
        int damage = randomDamage();
        target.takeDamage(damage);
        return damage;
    }

    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Les dégâts ne peuvent pas être négatifs : " + damage);
        }
        hp = Math.max(0, hp - damage);
    }

    public boolean hasPotions() {
        return potions > 0;
    }

    public int usePotion() {
        if (!hasPotions()) {
            throw new IllegalStateException(name + " n'a plus de potion");
        }
        potions--;

        int minHeal = maxHp * POTION_MIN_HEAL_PERCENT / 100;
        int maxHeal = maxHp * POTION_MAX_HEAL_PERCENT / 100;

        int hpBefore = hp;
        heal(random.nextInt(minHeal, maxHeal + 1));
        return hp - hpBefore;
    }

    public int getHpPercent() {
        return hp * 100 / maxHp;
    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Le soin ne peux pas être négatif : " + amount);
        }
        hp = Math.min(maxHp, hp + amount);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getHp() {
        return hp;
    }

    public int getStrength() {
        return strength;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + hp + "/" + maxHp + " PV)";
    }
}
