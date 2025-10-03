package tn.esprit.gestionzoo.entities;

/**
 * Classe Animal : attributs privés, validation de l'âge (non négatif).
 */
public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    // Constructeur : validation de l'âge
    public Animal(String family, String name, int age, boolean isMammal) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'animal ne doit pas être vide.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("L'âge d'un animal ne peut pas être négatif.");
        }

        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    // Getters (pas de setters publics pour protéger les attributs)
    public String getFamily() { return family; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isMammal() { return isMammal; }

    @Override
    public String toString() {
        return String.format("%s (nom=%s, âge=%d, mammifère=%s)",
                family == null ? "?" : family,
                name,
                age,
                isMammal ? "oui" : "non");
    }

    // equals/hashCode basés sur le name (insensible à la casse)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Animal)) return false;
        Animal other = (Animal) o;
        return this.name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }
}
