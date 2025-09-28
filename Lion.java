import java.util.List;
import java.util.Iterator;
import java.util.Random;

/**
 * A simple model of a Lion.
 * Lions age, move, eat, and die.
 * Lions are active during the day.
 *
 * @author David J. Barnes and Michael Kölling
 * @version 7.1
 */
public class Lion extends Predator {
    // Characteristics shared by all Lions (class variables).
    // The age at which a Lion can start to breed.
    private static final int BREEDING_AGE = 10;
    // The age to which a Lion can live.
    private static final int MAX_AGE = 30;
    // The likelihood of a Lion breeding.
    private static final double BREEDING_PROBABILITY = 0.08;
    // The maximum number of births.
    private static final int MAX_LITTER_SIZE = 4;
    //max distance to find a mate
    private static final int MAX_MATE_DISTANCE = 4;
    // A shared random number generator to control random behaviours.
    private static final Random rand = Randomizer.getRandom();



    /**
     * Create a Lion. A Lion can be created as a newborn (age zero
     * and not hungry) or with a random age and food level.
     *
     * @param randomAge If true, the Lion will have random age.
     * @param location  The location within the field.
     * @param field The field where the Lion is placed
     */
    public Lion(boolean randomAge, Location location, Field field) {
        super(location, field); // Call the superclass Constructor
        if (randomAge) {
            age = rand.nextInt(MAX_AGE);
        } else {
            age = 0;
        }
        foodLevel = rand.nextInt(50);
        nocturnal = false; // Lions are not nocturnal animals
    }

    /**
     * Returns a string representation of the Lion's state.
     * @return A string describing the Lion's attributes.
     */
    @Override
    public String toString() {
        return "Lion{" +
                "age=" + age +
                ", gender = " + getGender() +
                ", alive=" + isAlive() +
                ", location=" + getLocation() +
                ", foodLevel=" + getFoodLevel() +
                '}';
    }


    
    @Override
    protected int getMaxAge() {
        return MAX_AGE; // Returns the maximum age of a lion
    }

    /**
     * Creates a new Lion object as offspring.
     * @param location The location where the new Lion is placed.
     * @return A new Lion object.
     */
    @Override
    protected Animal createOffspring(Location location) {
        return new Lion(false, location, field);  // Create a new Lion
    }

    @Override
    protected int getBreedingAge() {
        return BREEDING_AGE;  // Lions breed at 10 years
    }

    @Override
    protected int getMaxLitterSize() {
        return MAX_LITTER_SIZE;  // Max litter size for lions
    }

    @Override
    protected double getBreedingProbability() {
        return BREEDING_PROBABILITY;  // Low breeding probability for lions
    }

    @Override
    protected int getPreyFoodValue(Prey prey) {
        if (prey instanceof Deer) {
            return Deer_FOOD_VALUE; //  Lions eat deer
        }
        if (prey instanceof Monkey) {
            return Monkey_FOOD_VALUE; // Lions also eat monkey
        }
        return 0;
    }

    @Override
    protected int getFoodValue() {
        //default food value for Lion: can either be a Deer or Monkey
        return foodLevel;   // default if no prey is found
    }

    @Override
    protected int matingDistance(){
        return MAX_MATE_DISTANCE; // Maximum mating distance for Lions.
    }

    /**
     * Determines if the lion is nocturnal.
     * @return true because lion are NOT nocturnal.
     */
    @Override
    public boolean isNocturnal() {
        return nocturnal; // Lions are not nocturnal animals
    }

    /**
     * Defines the lion's behavior during each simulation step.
     * Jaguars are only active at night and hunt for prey.
     *
     * @param currentField The current state of the field.
     * @param nextFieldState The next state of the field where the jaguar might move.
     * @param isDaytime Whether it is currently daytime.
     * @param weather The current weather condition.
     */
    @Override
    public void act(Field currentField, Field nextFieldState, boolean isDaytime, Weather weather) {
        super.act(currentField, nextFieldState, isDaytime, weather);
    }
}


