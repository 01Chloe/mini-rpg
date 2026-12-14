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
            hero.attack(monster);
            System.out.println(hero.getName() + " attaque " + monster);

            if (monster.isAlive()) {
                monster.attack(hero);
                System.out.println(monster.getName() + " attaque " + hero);
            }
        }

        System.out.println(hero.isAlive() ? "Victoire" : "Défaite");
    }
}