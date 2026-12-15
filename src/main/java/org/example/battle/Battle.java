package org.example.battle;

import org.example.gamecharacters.GameCharacter;

import java.util.Random;

public class Battle {
    private final GameCharacter hero;
    private final GameCharacter monster;
    private final Random random = new Random();
    private boolean heroTurn = random.nextBoolean();

    public Battle(GameCharacter hero, GameCharacter monster) {
        this.hero = hero;
        this.monster = monster;
    }

    public void startBattle() {
        while (hero.isAlive() && monster.isAlive()) {
            if (heroTurn) {
                playTurn(hero, monster);
            } else {
                playTurn(monster, hero);
            }
            heroTurn = !heroTurn;
        }

        System.out.println(hero.isAlive() ? "Victoire de Warrior" : "Défaite de Warrior");
    }

    private void playTurn(GameCharacter actor, GameCharacter opponent) {
        int damage = actor.attack(opponent);
        System.out.println(actor.getName() + " inflige " + damage + " dégâts à " + opponent);
    }
}
