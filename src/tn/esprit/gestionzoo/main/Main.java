package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {
        try {
            Zoo myZoo = new Zoo("Carthage Zoo", "Tunis");

            // création d'un animal valide
            Animal simba = new Animal("Felidae", "Simba", 5, true);
            System.out.println("Ajout Simba -> " + myZoo.addAnimal(simba));

            // tentative d'ajout d'un doublon (même nom)
            Animal simba2 = new Animal("Felidae", "Simba", 3, true);
            System.out.println("Ajout doublon Simba -> " + myZoo.addAnimal(simba2));

            // test d'une création d'animal invalide (âge négatif) : provoque une exception
            try {
                Animal invalid = new Animal("Unknown", "BadAge", -2, false);
            } catch (IllegalArgumentException ex) {
                System.out.println("Erreur création animal : " + ex.getMessage());
            }

            // Remplir le zoo jusqu'à la capacité
            for (int i = 1; i <= Zoo.NBR_CAGES - 1; i++) {
                myZoo.addAnimal(new Animal("Fam" + i, "A" + i, i, i % 2 == 0));
            }

            // Essayer d'ajouter un de plus (doit échouer via isZooFull())
            System.out.println("Ajout overflow -> " + myZoo.addAnimal(new Animal("Overflow", "TooMany", 1, false)));

            // Affichage
            myZoo.displayAnimals();

            // Suppression et test
            Animal toRemove = new Animal("Fam5", "A5", 5, false);
            System.out.println("Suppression A5 -> " + myZoo.removeAnimal(toRemove));
            System.out.println("Is full ? " + myZoo.isZooFull());

            // Comparaison de zoo
            Zoo other = new Zoo("Small Zoo", "Sousse");
            other.addAnimal(new Animal("F", "X1", 1, false));
            other.addAnimal(new Animal("F", "X2", 2, true));
            Zoo res = Zoo.comparerZoo(myZoo, other);
            System.out.println("Le zoo avec le plus d'animaux est : " + res.getName() + " (" + res.getAnimalCount() + ")");

            Aquatic aquatic = new Aquatic();
            Terrestrial terrestrial = new Terrestrial();
            Dolphin dolphin = new Dolphin();
            Penguin penguin = new Penguin();

            System.out.println("Instances créées avec succès !");
        } catch (IllegalArgumentException e) {
            System.err.println("Erreur initialisation: " + e.getMessage());
        }
    }






}


