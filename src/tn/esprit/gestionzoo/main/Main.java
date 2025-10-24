package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Carthage Zoo", "Tunis");

        Dolphin d1 = new Dolphin("Delphinidae", "Dolly", 6, true, "Sea", 12.5f);
        Penguin p1 = new Penguin("Spheniscidae", "Pingu", 3, false, "Coast", 30.0f);
        Dolphin d2 = new Dolphin("Delphinidae", "Flipper", 8, true, "Ocean", 15.0f);

        zoo.addAquaticAnimal(d1);
        zoo.addAquaticAnimal(p1);
        zoo.addAquaticAnimal(d2);

        zoo.displayAnimals();

        zoo.swimAllAquatics();

        System.out.println("Profondeur max des pingouins : " + zoo.maxPenguinSwimmingDepth() + " m");
        zoo.displayNumberOfAquaticsByType();

        Penguin p2 = new Penguin("Spheniscidae", "Pingu", 3, false, "Coast", 25.0f);
        System.out.println("p1.equals(p2) ? " + p1.equals(p2));
    }
}
