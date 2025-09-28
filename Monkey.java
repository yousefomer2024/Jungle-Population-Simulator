import java.util.*;
/**
 * Represents a Monkey in the simulation.
 *Monkeys are herbivorous prey that can age, breed, and eat plants.
 * They are only active during the daytime.
 */
public class Monkey extends Prey implements Herbivore
{
    //Age at which a Monkey can start breeding
    private static final int BREEDING_AGE = 3;
    //Maximum age that a monkey can live
    private static final int MAX_AGE = 12;
    //The likelihood of a Monkey breeding each cycle
    private static final double BREEDING_PROBABILITY = 0.15;
    //Maximum number of offspring in a single litter
    private static final int MAX_LITTER_SIZE = 7;
    //Maximum distance for age assignment
    private static final int MAX_MATE_DISTANCE = 7;
    //Random number generator for age assignment
    private static final Random rand = Randomizer.getRandom();

    //Individual Monkey's age
    private int age;


    /**
     * Constructor for objects of class Monkey
     * @param randomAge If true, the Monkey is assigned a random age
     * @param location The Monkey's initial location in the field
     * @param field The field in which the Monkey is placed
     */
    public Monkey(boolean randomAge, Location location, Field field)
    {
        super(location, field);
        age = 0;
        if(randomAge) {
            age = rand.nextInt(MAX_AGE);
        }
        nocturnal = false; //Monkeys are not nocturnal
    }


    /**
     * Defines the Monkey's behavior during each simulation step.
     * Monkeys are only active during the daytime and eat plants.
     *
     * @param currentField The current field state.
     * @param nextFieldState The next field state where the Monkey might move.
     * @param isDaytime Whether it is currently daytime.
     * @param weather The current weather condition.
     */
    @Override
    public void act(Field currentField, Field nextFieldState, boolean isDaytime, Weather weather) {
        // First the common prey behavior is executed
        super.act(currentField, nextFieldState, isDaytime, weather);  // Call Prey superclass' act method

        //Monkeys are noct nocturnal so are only active during the day
        if (isDaytime && isAlive()) {
            eatPlants(currentField, getLocation());  // Implementing Herbivore behavior
        }
    }


    /**
     * @return Returns a string representation
     */@Override
    public String toString() {
        return "Monkey{" +
                "age=" + age +
                ", gender=" + getGender() +
                ", alive=" + isAlive() +
                ", location=" + getLocation() +
                ", foodLevel=" + getFoodLevel() +
                '}';
    }

    @Override
    protected int getMaxAge(){
        return MAX_AGE; // Returns maximum age of a Monkey
    }

    /**
     * Creates a new Monkey object as offspring.
     *
     * @param location The location where the new Monkey is placed.
     * @return A new Monkey object.
     */
    @Override
    protected Animal createOffspring(Location location) {
        return new Monkey(false, location, field);  // Create a new Monkey
    }

    @Override
    protected int getMaxLitterSize() {
        return MAX_LITTER_SIZE; // Returns maximum litter size for Monkeys
    }


    @Override
    protected int getBreedingAge() {
        return BREEDING_AGE; // Returns breeding age of monkeys
    }


    @Override
    protected double getBreedingProbability() {
        return BREEDING_PROBABILITY; // Returns the breeding probability of monkeys
    }

    @Override
    protected int matingDistance(){
        return MAX_MATE_DISTANCE; // Returns the maximum mating distance for monkeys.
    }
}

