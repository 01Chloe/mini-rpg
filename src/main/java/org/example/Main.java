package org.example;

import org.example.gamecharacters.GameCharacter;
import org.example.gamecharacters.Goblin;
import org.example.gamecharacters.Warrior;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GameCharacter hero = new Warrior(150, 10, "Warrior");
        GameCharacter monster = new Goblin(150, 10, "Goblin");

        while (hero.isAlive() && monster.isAlive()) {
            int monsterDamage = hero.attack(monster);
            System.out.println(hero.getName() + " attaque " + monster + ". Il perd " + monsterDamage + " PV");

            if (monster.isAlive()) {
                int heroDamage = monster.attack(hero);
                System.out.println(monster.getName() + " attaque " + hero + ". Il perd " + heroDamage + " PV");
            }
        }

        System.out.println(hero.isAlive() ? "Victoire" : "Défaite");
    }
}