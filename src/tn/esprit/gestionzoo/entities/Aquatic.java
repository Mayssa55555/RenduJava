package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal {
    protected String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        if (habitat == null || habitat.trim().isEmpty()) habitat = "Unknown";
        this.habitat = habitat;
    }

    public String getHabitat() { return habitat; }

    // Méthode abstraite : doit être redéfinie dans les sous-classes
    public abstract void swim();

    @Override
    public String toString() {
        return super.toString() + ", habitat='" + habitat + "'";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Aquatic)) return false;
        Aquatic other = (Aquatic) o;
        return this.getName().equalsIgnoreCase(other.getName())
                && this.getAge() == other.getAge()
                && this.habitat.equalsIgnoreCase(other.habitat);
    }

    @Override
    public int hashCode() {
        int result = getName().toLowerCase().hashCode();
        result = 31 * result + Integer.hashCode(getAge());
        result = 31 * result + habitat.toLowerCase().hashCode();
        return result;
    }
}
