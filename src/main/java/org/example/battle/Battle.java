package org.example.battle;

import org.example.gamecharacters.GameCharacter;

public class Battle {
    private final GameCharacter hero;
    private final GameCharacter monster;

    public Battle(GameCharacter hero, GameCharacter monster) {
        this.hero = hero;
        this.monster = monster;
    }

    public void startBattle() {
        while (hero.isAlive() && monster.isAlive()) {
            int damageToMonster = hero.attack(monster);
            System.out.println(hero.getName() + " inflige " + damageToMonster + " dégâts à " + monster);

            if (monster.isAlive()) {
                int damageToHero = monster.attack(hero);
                System.out.println(monster.getName() + " inflige " + damageToHero + " dégâts à " + hero);
            }
        }

        System.out.println(hero.isAlive() ? "Victoire" : "Défaite");
    }
}
