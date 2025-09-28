import java.util.List;
import java.util.Random;
import java.util.Iterator;

/**
 * Represents a generic prey animal in the simulation.
 * Prey animals can age, move, breed, and die due to overcrowding or disease
 * This class extends the Animal class and implements the basic behavior for all prey species.
 */
public abstract class Prey extends Animal
{
    private static final Random rand = Randomizer.getRandom();
    private static final int START_FOOD_LEVEL = 50;
    
    
    /**
     * Constructor for objects of class Prey
     * @param location The initial location of the prey in the field.
     * @param field The field in which the prey exists.
     */
    public Prey(Location location, Field field)
    {
        super(location,field);
        this.foodLevel = rand.nextInt(START_FOOD_LEVEL) + 1; //The prey's starting food value is set to a random integer up to 50
    }

    

    
    public void eatPlants(Field field, Location location) {
        Plant plant = field.getPlantAt(location);

        if (plant != null) {
            //increase the food level of the herbivore
            int eatenAmount = plant.consume();
            this.incrementFoodLevel(eatenAmount);
        }
    }

    
    /**
     * Prey animals can act - usually by moving and possibly breeding.
     * The prey ages, handles disease, attempts to breed, and moves if possible.
     * @param currentField The current field state.
     * @param nextFieldState The updated field state.
     * @param isDaytime Boolean indicating whether it is daytime or nighttime.
     * @param weather The current weather conditions affecting behavior.
     */
    @Override
    public void act(Field currentField, Field nextFieldState, boolean isDaytime, Weather weather)
    {
        incrementAge();  //Increase the age of the prey
        incrementHunger(); //Increments hunger
        handleDisease(); //Check and handle disease progression

        
        if (isAlive()) { //Ensure the prey is still alive before continuing actions
            
            List<Location> freeLocations = nextFieldState.getFreeAdjacentLocations(getLocation());

            //Attempt to breed if there are free spaces and if the prey is female
            if (!freeLocations.isEmpty() && getGender() == Gender.FEMALE) {
                giveBirth(nextFieldState, freeLocations);
            }

            
            if (!isNocturnal() && !isDaytime && foodLevel >= 20) {
                sleep();
            }
            
            if (isNocturnal() && isDaytime && foodLevel >= 20) {
                sleep();
            }   
            
            //Move towards a source of food if found
            Location nextLocation = findPlant(currentField);
            if(nextLocation == null && ! freeLocations.isEmpty()) {
                // No food found - try to move to a free location.
                nextLocation = freeLocations.remove(0);
            }

            // See if it was possible to move
            if(nextLocation != null) {
                setLocation(nextLocation);
                nextFieldState.placeAnimal(this, nextLocation);
            }
            else {
                // Overcrowding.
                setDead();
            }
        }
    }
    
    
    public void sleep() {
        foodLevel ++;
    }
    /**
     * Look for Plants adjacent to the current location.
     * Only the first live found plant is eaten from.
     * @param field The field currently occupied.
     * @return Where food was found, or null if it wasn't.
     */
    protected Location findPlant(Field field)
    {
        List<Location> adjacent = field.getAdjacentLocations(getLocation());
        Iterator<Location> it = adjacent.iterator();
        Location foodLocation = null;
        
        while(foodLocation == null && it.hasNext()) {
            Location loc = it.next();
            Plant plant = field.getPlantAt(loc);
            if (this instanceof Herbivore herbivore) {
                eatPlants(field, loc);
                foodLocation = loc;
            }
        }
        return foodLocation;
    }
    
    /**
     * Look for Plants at the current location.
     * If Prey is found at the current location, it is eaten.
     * @param field The field currently occupied.
     * @param weather The current weather conditions affecting behavior.
     * @return Where food was found, or null if it wasn't.
     */
    
    public Location eatIfPossible(Field field, Weather weather) {
        // Herbivores eat plants (grass)
        if (this instanceof Herbivore herbivore) {
            eatPlants(field, getLocation());
        }
        
        return getLocation();
    }

    //Abstract methods to be implemented by specific prey subclasses
    @Override
    protected abstract int getMaxAge(); // Return the maximum age of the prey.
    @Override
    protected abstract int getBreedingAge(); // Return the breeding age of the prey
    @Override
    protected abstract int getMaxLitterSize(); // Return the maximum litter size
    @Override
    protected abstract double getBreedingProbability(); // Return the breeding probability.

}