package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("MiniZoo", "Tunis");

        try {
            Animal a1 = new Animal("Felidae", "Lion", 5, true);
            Animal a2 = new Animal("Canidae", "Chien", 3, true);
            Animal a3 = new Animal("Ursidae", "Ours", 7, true);
            Animal a4 = new Animal("Delphinidae", "Dauphin", 10, true);

            zoo.addAnimal(a1);
            System.out.println("Nombre d’animaux : " + zoo.getAnimalCount());

            zoo.addAnimal(a2);
            System.out.println("Nombre d’animaux : " + zoo.getAnimalCount());

            zoo.addAnimal(a3);
            System.out.println("Nombre d’animaux : " + zoo.getAnimalCount());

            // 4th animal triggers ZooFullException
            zoo.addAnimal(a4);
            System.out.println("Nombre d’animaux : " + zoo.getAnimalCount());

        } catch (InvalidAgeException e) {
            System.err.println("⚠️ Âge invalide : " + e.getMessage());
        } catch (ZooFullException e) {
            System.err.println("⚠️ Zoo plein : " + e.getMessage());
        }
    }
}
