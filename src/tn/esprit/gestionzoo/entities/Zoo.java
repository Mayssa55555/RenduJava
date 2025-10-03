package tn.esprit.gestionzoo.entities;

/**
 * Classe Zoo : tableau d'Animal, compteur et constantes.
 */
public class Zoo {
    // Instruction 14 : constante (25 cages maximum)
    public static final int NBR_CAGES = 25;

    private Animal[] animals;
    private String name;
    private String city;
    private int animalCount;

    // Constructeur : validation du nom du zoo (non vide)
    public Zoo(String name, String city) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du Zoo ne doit pas être vide.");
        }
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.animalCount = 0;
    }

    // Instruction 15 : isZooFull()
    public boolean isZooFull() {
        return animalCount >= NBR_CAGES;
    }

    // Instruction 10 + 17 + 12 : addAnimal utilise isZooFull() et vérifie unicité
    public boolean addAnimal(Animal animal) {
        if (animal == null) return false;

        // Utiliser la méthode isZooFull() (Instruction 17)
        if (isZooFull()) {
            System.out.println("Impossible d'ajouter " + animal.getName() + " : le zoo est plein.");
            return false;
        }

        // Interdire doublon (unicité par nom)
        if (searchAnimal(animal) != -1) {
            System.out.println("Impossible d'ajouter " + animal.getName() + " : animal déjà présent.");
            return false;
        }

        // Accéder case par case (compteur non strictement nécessaire pour trouver la case,
        // mais on l'utilise pour respecter la consigne)
        for (int i = 0; i < animals.length; i++) {
            if (animals[i] == null) {
                animals[i] = animal;
                animalCount++;
                return true;
            }
        }
        return false;
    }

    // Instruction 11 : affichage des animaux
    public void displayAnimals() {
        System.out.println("Zoo '" + name + "' (" + city + ") — " + animalCount + "/" + NBR_CAGES + " animaux :");
        if (animalCount == 0) {
            System.out.println("  Aucun animal.");
            return;
        }
        for (int i = 0; i < animals.length; i++) {
            if (animals[i] != null) {
                System.out.printf("  [%02d] %s%n", i, animals[i].toString());
            }
        }
    }

    // Instruction 11 : recherche par nom -> retourne indice ou -1
    public int searchAnimal(Animal animal) {
        if (animal == null || animal.getName() == null) return -1;
        String target = animal.getName();
        for (int i = 0; i < animals.length; i++) {
            if (animals[i] != null && animals[i].getName().equalsIgnoreCase(target)) {
                return i;
            }
        }
        return -1;
    }

    // Instruction 13 : removeAnimal (supprime et décale)
    public boolean removeAnimal(Animal animal) {
        int idx = searchAnimal(animal);
        if (idx == -1) return false;

        for (int i = idx; i < animals.length - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[animals.length - 1] = null;
        animalCount--;
        return true;
    }

    // Instruction 16 : comparerZoo (méthode statique renvoyant le zoo avec le plus d'animaux)
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1 == null) return z2;
        if (z2 == null) return z1;
        return z1.animalCount >= z2.animalCount ? z1 : z2;
    }

    // Getters
    public String getName() { return name; }
    public String getCity() { return city; }
    public int getAnimalCount() { return animalCount; }

    @Override
    public String toString() {
        return String.format("Zoo '%s' (%s) — animaux=%d", name, city, animalCount);
    }
}
