import java.util.List;
import java.util.Random;
import java.util.Iterator;

/**
 * Represents a generic predator in the simulation.
 * Predators hunt prey, breed, age, and may die due to starvation, old age, or disease.
 * This class extends the Animal class and implements the basic behavior for all predator species.
 */
public abstract class Predator extends Animal
{
    
    // Random number generator shared by all predators to introduce randomness in behavior.
    private static final Random rand = Randomizer.getRandom();
    // Food value constants representing how much energy is gained from eating each type of prey.
    protected static final int Frog_FOOD_VALUE = 20;
    protected static final int Deer_FOOD_VALUE = 50;
    protected static final int Monkey_FOOD_VALUE = 40;

    /**
     * Constructor for objects of class Predator
     * Initializes the predator's location, field, and starting food level.
     *
     * @param location The predator's initial location in the simulation field.
     * @param field The field where the predator exists.
     */
    public Predator(Location location, Field field)
    {
        super(location, field);
        int foodValue = getFoodValue();
        if(foodValue<=0){
            foodValue = 1; //Ensures food value is positive
        }
        foodLevel = rand.nextInt(foodValue); //Start with a random food level

    }


    /**
     * This is what the Predator does most of the time: it hunts for
     * Prey. In the process, it might breed, die of hunger,
     * or die of old age.
     * The predator ages, handles disease, hunts for food, breeds, and moves.
     * @param currentField The field currently occupied.
     * @param nextFieldState The updated field.
     * @param isDaytime Whether it is currently daytime (affects behavior for nocturnal animals).
     * @param weather The current weather conditions (affects hunting success).
     */
    @Override
    public void act(Field currentField, Field nextFieldState, boolean isDaytime, Weather weather)
    {
        incrementAge(); //Increase age
        incrementHunger(); //Reduce food level
        handleDisease(); //Check and handle disease progression


        if(isAlive()) {     
            List<Location> freeLocations = nextFieldState.getFreeAdjacentLocations(getLocation());
                
            //If there are free spaces attempt to breed
            if(!freeLocations.isEmpty()) {
                giveBirth(nextFieldState, freeLocations);
            }
            
            if (!isNocturnal() && !isDaytime && foodLevel >= 20) {
                sleep();
            }
            
            if (isNocturnal() && isDaytime && foodLevel >= 20) {
                sleep();
            }   

    
            // Move towards a source of food if found.
            Location nextLocation = findFood(currentField, weather);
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

    /**
     * This method is executed when the animal is sleeping (day time for nocturnal animals
     * and day time for diurnal animals).
     * foodLevel is incremented as animals do not gain hunger while they are asleep
     * effectively counteracting the incrementHunger() method call in the act method.
     */
    public void sleep() {
        foodLevel++; 
    }
    
    public void incrementHunger() {
        foodLevel-= 0.2;
        if (foodLevel <= 0) {
            setDead(); //die due to starvation
        }
    
    }

    /**
     * Look for Prey adjacent to the current location.
     * Only the first live Prey is eaten.
     * @param field The field currently occupied.
     * @return Where food was found, or null if it wasn't.
     */
    private Location findFood(Field field, Weather weather)
    {
        List<Location> adjacent = field.getAdjacentLocations(getLocation());
        Iterator<Location> it = adjacent.iterator();
        Location foodLocation = null;

        while(foodLocation == null && it.hasNext()) {
            Location loc = it.next();
            Animal animal = field.getAnimalAt(loc);
            if(animal instanceof Prey prey && prey.isAlive()) {
                int foodValue = getPreyFoodValue(prey); //get food value depending on food type
                if(foodValue>0) {
                    if(weather.isFoggy() && rand.nextDouble() < 0.5){
                        continue; //50% chance to fail hunting in fog
                    }
                    prey.setDead(); //Prey is eaten
                    foodLevel += foodValue; //Predator gains food value
                    foodLocation = loc;

                }
            }
        }
        return foodLocation;
    }
    
    
    /**
     * Look for Prey at the current location when the Predator is resting.
     * If Prey is found at the current location, it is eaten.
     * @param field The field currently occupied.
     * @return Where food was found, or null if it wasn't.
     */
    protected Location eatIfPossible(Field field, Weather weather)
    {
        // Get the current location of the predator
        Location currentLocation = getLocation();
        Location foodLocation = null;
    
        // Check for a prey animal in the current location
        Animal animal = field.getAnimalAt(currentLocation);
        if(animal instanceof Prey prey && prey.isAlive()) {
            int foodValue = getPreyFoodValue(prey); // Get food value depending on food type
            if(foodValue > 0) {
                if(weather.isFoggy() && rand.nextDouble() < 0.5) {
                    return null; // 50% chance to fail hunting in fog
                }
                prey.setDead(); // Prey is eaten
                foodLevel = foodValue; // Predator gains food value
                foodLocation = currentLocation;
            }
        }
        return foodLocation; 
    }
    

    /**
     * Each predator defines which prey it eats and how much food it gains.
     * @param prey The prey animal found.
     * @return The food value of the prey (or 0 if this predator cannot eat it).
     */
    protected abstract int getPreyFoodValue(Prey prey); //Each predator defines its food value

    /**
     * Defines the food value a predators starts with
     * @return The initial food value of the predator
     */
    protected abstract int getFoodValue();





    
}
