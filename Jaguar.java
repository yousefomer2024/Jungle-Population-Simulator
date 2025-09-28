import java.util.List;
import java.util.Iterator;
import java.util.Random;

/**
 * A simple model of a Jaguar.
 * Jaguars are nocturnal (active at night and rest during the day).
 * Jaguars can age, move, eat  deer, frogs, and die.
 *
 * @author
 * @version 7.1
 */
public class Jaguar extends Predator
{
    // The age at which a jaguar can start to breed.
    private static final int BREEDING_AGE = 15;
    // The age to which a jaguar can live.
    private static final int MAX_AGE = 40;
    // The likelihood of a jaguar breeding.
    private static final double BREEDING_PROBABILITY = 0.1;
    // The maximum number of births.
    private static final int MAX_LITTER_SIZE = 2;
    // A shared random number generator to control breeding.
    private static final Random rand = Randomizer.getRandom();
    // Max distance to find a mate
    private static final int MAX_MATE_DISTANCE = 4;


    /**
     * Create a jaguar. A jaguar can be created as a newborn (age zero
     * and not hungry) or with a random age and food level.
     *
     * @param randomAge If true, the jaguar will have random age.
     * @param location The location within the field.
     * @param field The field the jaguar is placed in.
     */
    public Jaguar(boolean randomAge, Location location, Field field)
    {
        super(location, field); // Call the Predator Constructor.
        if(randomAge) {
            age = rand.nextInt(MAX_AGE);
        }
        else {
            age = 0;
        }
        foodLevel = rand.nextInt(Deer_FOOD_VALUE); // Jaguars start with a random age and food level.
        nocturnal = true; // Jaguars are nocturnal
    }

    /**
     * Defines the jaguar's behavior during each simulation step.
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

    /**
     * Determines if the jaguar is nocturnal.
     * @return true because jaguars are nocturnal.
     */
    @Override
    public boolean isNocturnal() {
        return nocturnal; // Jaguars are nocturnal animals
    }

    /**
     * Provides a string representation of the jaguar's current state.
     * @return A string describing the jaguar's attributes.
     */
    @Override
    public String toString() {
        return "jaguar{" +
                "age=" + age +
                ", gender = "+ getGender() +
                ", alive=" + isAlive() +
                ", location=" + getLocation() +
                ", foodLevel=" + getFoodLevel() +
                '}';
    }


    /**
     * Creates a new Jaguar object as offspring.
     * @param location The location where the new jaguar will be placed.
     * @return A new Jaguar object.
     */
    @Override
    protected Animal createOffspring(Location location) {
        return new Jaguar(false, location,field);  // Create a new Jaguar
    }

    @Override
    protected int getMaxAge(){
        return MAX_AGE;
    }

    @Override
    protected int getBreedingAge() {
        return BREEDING_AGE;  // Jaguars breed at 12 years
    }

    @Override
    protected int getMaxLitterSize() {
        return MAX_LITTER_SIZE;
    } // Maximum litter size for jaguars.

    @Override
    protected double getBreedingProbability() {
        return BREEDING_PROBABILITY;  // Breeding probability for jaguars.
    }

    /**
     * Determines the food value of the prey the jaguar consumes.
     *
     * @param prey The animal being consumed by the jaguar.
     * @return The food value of the prey, or 0 if it cannot be eaten.
     */
    @Override
    protected int getPreyFoodValue(Prey prey){
        if (prey instanceof Deer){
            return Deer_FOOD_VALUE;
        }
        if(prey instanceof Frog){
            return Frog_FOOD_VALUE;
        }

        return 0; // cannot eat other animals
    }

    @Override
    protected int getFoodValue(){
        //default food value for Jaguar: can either be a Deer or Frog
        return 0; // default if no prey is found
    }

    @Override
    protected int matingDistance(){
        return MAX_MATE_DISTANCE;
    }

}