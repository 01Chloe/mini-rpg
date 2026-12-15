package org.example.battle;

import org.example.gamecharacters.GameCharacter;

import java.util.Random;
import java.util.Scanner;

public class Battle {
    private static final int HEAL_HP_THRESHOLD_PERCENT = 50;
    private static final int HEAL_CHANCE_PERCENT = 10;

    private final GameCharacter hero;
    private final GameCharacter monster;
    private final Scanner scanner = new Scanner(System.in);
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

        System.out.println(hero.isAlive() ? "Victoire de " + hero.getName() : "Défaite de " + hero.getName());
    }

    private void playTurn(GameCharacter actor, GameCharacter opponent) {
        if (wantsToHeal(actor)) {
            int healed = actor.usePotion();
            System.out.println(actor.getName() + " boit une potion et récupère " + healed + " PV : " + actor);
        } else {
            int damage = actor.attack(opponent);
            System.out.println(actor.getName() + " inflige " + damage + " dégâts à " + opponent);
        }
    }

    private boolean wantsToHeal(GameCharacter actor) {
        if (!actor.hasPotions()) {
            return false;
        }
        if (actor.getHpPercent() > HEAL_HP_THRESHOLD_PERCENT) {
            return false;
        }
        if (random.nextInt(100) >= HEAL_CHANCE_PERCENT) {
            return false;
        }

        if (actor == hero) {
            return askYesNo(actor + " est blessé. Boire une potion ?");
        }
        return true;
    }

    private boolean askYesNo(String question) {
        while (true) {
            System.out.print(question + " (o/n) : ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("o")) {
                return true;
            }
            if (answer.equals("n")) {
                return false;
            }
            System.out.println("Réponse invalide taper o ou n");
        }
    }
}
