package org.example.gamecharacters;

public abstract class GameCharacter {
    private final int maxHp;
    private int hp;
    private final int strength;
    private final String name;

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
