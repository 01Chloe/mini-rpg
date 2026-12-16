package org.example.streamexercises;

import org.example.gamecharacters.GameCharacter;
import org.example.gamecharacters.Goblin;
import org.example.gamecharacters.Warrior;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExercises {
    public static void main(String[] args) {
        List<GameCharacter> characters = List.of(
                new Warrior(150, 10, "Conan"),
                new Warrior(120, 14, "Aria"),
                new Goblin(60, 8, "Grub"),
                new Goblin(80, 12, "Snaga"),
                new Goblin(40, 6, "Zik")
        );

        // La liste des noms de tous les personnages
        List<String> names = characters.stream().map(GameCharacter::getName).toList();
        System.out.println("Nom de tous les personnages :");
        for (String name : names) {
            System.out.println(name);
        }

        // Les noms de ceux dont la force est d'au moins 10
        List<String> strongestNames = characters.stream().filter(x -> x.getStrength() >= 10).map(GameCharacter::getName).toList();
        System.out.println("\nNoms des personnages dont la force est d'au moins 10 :");
        for (String strong : strongestNames) {
            System.out.println(strong);
        }

        // Les personnages triés par PV max décroissants
        List<String> biggestHp = characters.stream().sorted(Comparator.comparingInt(GameCharacter::getMaxHp).reversed()).map(GameCharacter::getName).toList();
        System.out.println("\nNoms des personnages triés par PV max décroissants :");
        for (String bigHp : biggestHp) {
            System.out.println(bigHp);
        }

        // Le total des PV max de tous les personnages
        int totalHp = characters.stream().mapToInt(GameCharacter::getMaxHp).sum();
        System.out.println("\nLe total des PV max de tous les personnages est de : " + totalHp);

        // La force moyenne
        double averageStrength = characters.stream().mapToInt(GameCharacter::getStrength).average().orElse(Double.NaN);
        System.out.println("\nLa force moyenne est de : " + averageStrength);

        // Le nom du personnage le plus fort
        characters.stream().max(Comparator.comparingInt(GameCharacter::getStrength)).map(GameCharacter::getName).ifPresent(name -> System.out.println("\nLe personnage le plus fort : " + name));

        // Est-ce que tous ont plus de 30 PV
        boolean manyHp = characters.stream().allMatch(x -> x.getMaxHp() > 30);
        if (manyHp) {
            System.out.println("\nTous les personnages ont plus de 30 PV");
        } else {
            System.out.println("\nAu moins un des personnage 30 PV ou moins");
        }

        // Y a-t-il au moins un Goblin avec une force supérieure à 11
        boolean hasStrongGoblin = characters.stream().anyMatch(x -> {
            if (x instanceof Goblin) {
                return x.getStrength() > 11;
            }
            return false;
        });
        if (hasStrongGoblin) {
            System.out.println("\nAu moins un Goblin a une force supérieure à 11");
        } else {
            System.out.println("\nTous les Goblins ont une force inférieure ou égale à 11");
        }

        // Un résumé par type
        Map<String, List<String>> namesByType = characters.stream().collect(Collectors.groupingBy(x -> x.getClass().getSimpleName(), Collectors.mapping(GameCharacter::getName, Collectors.toList())));
        namesByType.forEach((type, typeNames) ->
                System.out.println("\nNoms des " + type + " : " + String.join(", ", typeNames)));


        // Tous les noms sur une seule ligne, séparés par des virgules
        String allNames = characters.stream().map(GameCharacter::getName).collect(Collectors.joining(", "));
        System.out.println("\nLes noms de tous les personnages : " + allNames);
    }
}
