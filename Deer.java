import java.util.List;
import java.util.Iterator;
import java.util.Random;

/**
 * A simple model of a Deer.
 * Deer age, move, eat, and die.
 *
 * @author David J. Barnes and Michael Kölling
 * @version 7.1
 */
public class Deer extends Prey implements Herbivore {
    // Characteristics shared by all Deer (class variables).
    // The age at which a Deer can start to breed.
    private static final int BREEDING_AGE = 15;
    // The age to which a Deer can live.
    private static final int MAX_AGE = 80;
    // The likelihood of a Deer breeding.
    private static final double BREEDING_PROBABILITY = 0.08;
    // The maximum number of births.
    private static final int MAX_LITTER_SIZE = 8;
    // The food value of a single Deer.
    private static final int Deer_FOOD_VALUE = 40;
    // Max distance to find a mate
    private static final int MAX_MATE_DISTANCE = 4;
    // A shared random number generator to control breeding.
    private static final Random rand = Randomizer.getRandom();



    /**
     * Create a Deer. A Deer can be created as a newborn (age zero
     * and not hungry) or with a random age and food level.
     *
     * @param randomAge If true, the Deer will have random age.
     * @param location  The location within the field.
     */
    public Deer(boolean randomAge, Location location, Field field)
    {
        super(location, field);
        age = 0;
        if(randomAge) {
            age = rand.nextInt(MAX_AGE); // Set random age
        }
        else {
            age = 0;
        }
        nocturnal = true; // Deer are nocturnal
    }
    
    

    public void eatIfPossible(Field field) {
        if (this instanceof Herbivore) {
            eatPlants(field, getLocation()); // Deer eat plants.
        }
    }

    @Override
    public String toString() {
        return "Deer{" +
                "age=" + age +
                ", gender=" + getGender() +
                ", alive=" + isAlive() +
                ", location=" + getLocation() +
                ", foodLevel=" + getFoodLevel() +
                '}'; // String representation of the Deer object.
    }


    @Override
    protected Animal createOffspring(Location location) {
        return new Deer(false, location, field);  // Create a new Deer (offspring).
    }
    
    @Override
    protected int getMaxAge() {
        return MAX_AGE; // Maximum age of a Deer.
    }

    @Override
    protected int getBreedingAge() {
        return BREEDING_AGE;  // Deer breeding year.
    }

    @Override
    protected int getMaxLitterSize() {
        return MAX_LITTER_SIZE; // Max litter size for Deer.
    }

    @Override
    protected double getBreedingProbability() {
        return BREEDING_PROBABILITY; // Breeding probability for Deer.
    }


    protected int getFoodValue() {
        return 0; // Default if no prey is found.
    }

    @Override
    protected int matingDistance(){
        return MAX_MATE_DISTANCE; // Max distance at which Deer can find a mate.
    }


}



