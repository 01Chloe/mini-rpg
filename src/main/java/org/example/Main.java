package org.example;

import org.example.battle.Battle;
import org.example.gamecharacters.GameCharacter;
import org.example.gamecharacters.Goblin;
import org.example.gamecharacters.Warrior;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GameCharacter hero = new Warrior(150, 10, "Warrior");
        GameCharacter monster = new Goblin(150, 10, "Goblin");

        Battle battle = new Battle(hero, monster);
        battle.startBattle();
    }
}