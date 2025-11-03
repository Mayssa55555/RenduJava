package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal {
    private int nbrLegs;

    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs)
            throws InvalidAgeException {
        super(family, name, age, isMammal);
        this.nbrLegs = Math.max(0, nbrLegs);
    }

    public int getNbrLegs() { return nbrLegs; }

    @Override
    public String toString() {
        return super.toString() + ", nbrLegs=" + nbrLegs;
    }
}
