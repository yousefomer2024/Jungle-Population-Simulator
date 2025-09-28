import java.util.*;
/**
 * Represents a Frog in the stimulation.
 * Frogs are herbivorous prey with specific breeding and survival characteristics.
 * They are only active during the daytime.
 */
public class Frog extends Prey implements Herbivore
{
    // Minimum age at which frog can breed.
    private static final int BREEDING_AGE = 2;
    // Maximum lifespan of a frog.
    private static final int MAX_AGE = 8; //
    // Probability that a frog will successfully breed
    private static final double BREEDING_PROBABILITY = 0.15 ;
    // Maximum number of offspring a frog can produce at once
    private static final int MAX_LITTER_SIZE = 18;
    // Maximum distance frogs can search for a mate
    private static final int MAX_MATE_DISTANCE = 4;

    private static final Random rand = Randomizer.getRandom();


    /**
     * Constructor for objects of class Frog
     * @param randomAge If true, the frog is assigned a random age.
     * @param location The frog's initial location on the field.
     * @param field The field where the frog is placed.
     */
    public Frog(boolean randomAge, Location location, Field field)
    {
        super(location, field); // Call the Prey constructor
        age = 0; // Initialize age to zero
        if (randomAge) {
            age = rand.nextInt(MAX_AGE); // Assign a random age.
        }
        nocturnal = false;
    }


    @Override
    public void act(Field currentField, Field nextFieldState, boolean isDaytime, Weather weather) {
        // First the common prey behavior is executed
        super.act(currentField, nextFieldState, isDaytime, weather);  // Call Prey superclass' act method

        //Frogs are only active during daytime
        if (isDaytime && isAlive()) {
            // Herbivores eat plants during the day
            eatPlants(currentField, getLocation());  // Implementing Herbivore behavior
        }
    }


    /**
     * Provides a string representation of the Frog's state
     * @return A string describing the frog's attributes
     */
    @Override
    public String toString() {
        return "Frog{" +
                "age=" + age +
                ", gender=" + getGender() +
                ", alive=" + isAlive() +
                ", location=" + getLocation() +
                ", foodLevel=" + getFoodLevel() +
                '}';
    }


    /**
     * Creates a new Frog object as offspring.
     * @param location The location where the new frog is placed.
     * @return A new Frog object.
     */
    @Override
    protected Animal createOffspring(Location location) {
        return new Frog(false, location, field); // Create a new Frog
    }

    @Override
    protected int getMaxAge() {
        return MAX_AGE;
    }

    @Override
    protected int getMaxLitterSize() {
        return MAX_LITTER_SIZE;
    }

    @Override
    protected int getBreedingAge() {
        return BREEDING_AGE;
    }

    @Override
    protected double getBreedingProbability() {
        return BREEDING_PROBABILITY;
    }

    @Override
    protected int matingDistance() {
        return MAX_MATE_DISTANCE;
    }
}
