package tn.esprit.gestionzoo.entities;

public class Zoo {
    public static final int NBR_CAGES = 25;

    private Animal[] animals;
    private String name;
    private String city;
    private int animalCount;

    private Aquatic[] aquaticAnimals;
    private int aquaticCount;

    public Zoo(String name, String city) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Le nom du zoo ne doit pas être vide !");
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.aquaticAnimals = new Aquatic[10];
        this.animalCount = 0;
        this.aquaticCount = 0;
    }

    public boolean isZooFull() {
        return animalCount >= NBR_CAGES;
    }

    public boolean addAnimal(Animal animal) {
        if (animal == null) return false;
        if (isZooFull()) {
            System.out.println("Zoo plein. Impossible d'ajouter " + animal.getName());
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("Animal déjà présent : " + animal.getName());
            return false;
        }
        animals[animalCount++] = animal;
        return true;
    }

    public int searchAnimal(Animal animal) {
        if (animal == null || animal.getName() == null) return -1;
        for (int i = 0; i < animalCount; i++) {
            if (animals[i] != null && animals[i].getName().equalsIgnoreCase(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) return false;
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[--animalCount] = null;
        return true;
    }

    public void displayAnimals() {
        System.out.println("=== Animaux du Zoo '" + name + "' ===");
        for (int i = 0; i < animalCount; i++) {
            System.out.println(animals[i]);
        }
    }

    public void addAquaticAnimal(Aquatic aquatic) {
        if (aquatic == null) return;
        if (aquaticCount >= aquaticAnimals.length) {
            System.out.println("Capacité aquatique atteinte !");
            return;
        }
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] != null && aquaticAnimals[i].equals(aquatic)) {
                System.out.println("Aquatic déjà présent : " + aquatic.getName());
                return;
            }
        }
        aquaticAnimals[aquaticCount++] = aquatic;
        addAnimal(aquatic);
    }

    public void swimAllAquatics() {
        System.out.println("=== swimAllAquatics ===");
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] != null) aquaticAnimals[i].swim();
        }
    }

    public float maxPenguinSwimmingDepth() {
        float max = -1f;
        for (int i = 0; i < aquaticCount; i++) {
            Aquatic a = aquaticAnimals[i];
            if (a instanceof Penguin) {
                Penguin p = (Penguin) a;
                if (p.getSwimmingDepth() > max) max = p.getSwimmingDepth();
            }
        }
        return max;
    }

    public void displayNumberOfAquaticsByType() {
        int dolphins = 0, penguins = 0, others = 0;
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) dolphins++;
            else if (aquaticAnimals[i] instanceof Penguin) penguins++;
            else others++;
        }
        System.out.println("Dolphins: " + dolphins + " | Penguins: " + penguins + " | Others: " + others);
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1 == null) return z2;
        if (z2 == null) return z1;
        return z1.animalCount >= z2.animalCount ? z1 : z2;
    }
}
