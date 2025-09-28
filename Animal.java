import java.util.*;
/**
 * This class contains the common elements of all animals.
 * All animals have a location, gender and food level.
 *
 * @author David J. Barnes and Michael Kölling
 * @version 7.0
 */
public abstract class Animal
{
    // Whether the animal is alive or not.
    private boolean alive;
    // The animal's position.
    private Location location;
    // The age of the animal.
    protected int age;
    // Whether the animal is nocturnal.
    protected boolean nocturnal;
    // The gender or the animal.
    private Gender gender;
    // Gender enumeration.
    protected enum Gender {MALE, FEMALE}
    // Animal's food level.
    protected int foodLevel;
    // Reference to the field that the animal is in.
    protected Field field; // Reference to field.


    private static final Random rand = Randomizer.getRandom();
    // Weather conditions (Challenge task).
    protected Weather weather;
    
    
    //Disease-related attributes (Challenge task).
    private boolean infected = false; //Indicates if the animal is infected.
    private int infectionDuration = 0; //Number of steps the animal has been infected.
    private static final int DISEASE_DEATH_TIME = 10; //Time before infected animals die.
    private static final double INFECTION_PROBABILITY = 0.1; //Probability of spreading disease.

    /**
     * Constructor for objects of class Animal.
     * Initializes the animal at a given location and assigns a random gender and age 0.
     * @param location The animal's location.
     * @param field The field the animal exists in.
     */
    public Animal(Location location, Field field)
    {
        this.alive = true;
        this.location = location;
        this.gender = (Math.random() < 0.5) ? Gender.MALE : Gender.FEMALE;
        this.age = 0; // All newborns start at age 0.
        this.field = field;
    }

    // Getter for gender.
    public Gender getGender(){
        return gender;
    }

    // Getter for nocturnal status.
    public boolean isNocturnal() {
        return nocturnal;
    }


    //Method to increment hunger.
    public void incrementHunger() {
        foodLevel--;
        if (foodLevel <= 0) {
            setDead(); // Die due to starvation.
        }
    }

    // Method to increase food level.
    protected void incrementFoodLevel(int foodLevel) {
        this.foodLevel += foodLevel;
    }

    // Abstract method for eating, to be implemented in subclasses.
    protected abstract Location eatIfPossible(Field field, Weather weather);
    
    /**
     * Act.
     * @param currentField The current state of the field.
     * @param nextFieldState The new state being built.
     * @param isDaytime Whether it is day or night.
     * @param weather The weather conditions.
     */
    public abstract void act(Field currentField, Field nextFieldState, boolean isDaytime, Weather weather);

    /**
     * Check whether the animal is alive or not.
     * @return true if the animal is still alive.
     */
    public boolean isAlive()
    {
        return alive;
    }

    /**
     * Sets the food level of the animal.
     */
    public void setFoodLevel(int level){
        foodLevel = level;
    }


    /**
     * Indicate that the animal is no longer alive.
     */
    public void setDead()
    {
        alive = false;
        location = null;
        if (field != null) {
            field.removeAnimal(this);  // Remove this animal from the field.
        }
    }

    /**
     * Return the animal's location.
     * @return The animal's location.
     */
    public Location getLocation()
    {
        return location;
    }

    /**
     * Set the animal's location.
     * @param location The new location.
     */
    public void setLocation(Location location)
    {
        this.location = location;
    }

    // Method to increment the animal's age and check for maximum age.
    public void incrementAge(){
        age++ ;
        if(age > getMaxAge()){
            setDead();
        }
    }

    /**
     * Handle the process of giving birth for female animals.
     * @param nextFieldState The state of the field for the next step.
     * @param freeLocations List of available locations for birth.
     */

    protected void giveBirth(Field nextFieldState, List<Location> freeLocations)
    {
        if (getGender() == Gender.FEMALE) {  // Only females can give birth.
            Location mateLocation = findMate(nextFieldState);  // Look for a mate.
            if (mateLocation != null) {  // A male is nearby
                int births = breed(); // Number of offspring
                for (int b = 0; b < births && !freeLocations.isEmpty(); b++) {
                    Location loc = freeLocations.remove(0);
                    Animal young = createOffspring(loc);  // Create offspring using a generic method.
                    nextFieldState.placeAnimal(young, loc);
                }
            }
        }
    }

    /**
     * Generate a number representing the number of births,
     * if it can breed.
     * @return The number of births (may be zero).
     */
    protected int breed()
    {
        int births;
        if(canBreed() && rand.nextDouble() <= getBreedingProbability()) {
            births = rand.nextInt(getMaxLitterSize()) + 1; // Random number of births.
        }
        else {
            births = 0;
        }
        return births;
    }

    /**
     * An animal can breed if it has reached the breeding age.
     * @return true if the animal can breed, false otherwise.
     */
    protected boolean canBreed()
    {
        return getGender() == Gender.FEMALE && age >= getBreedingAge();
    } // Females can breed when old enough.

    // Method to find a mate within a specified distance in the field.
    protected Location findMate(Field field) {
        int currentRow = location.row();
        int currentCol = location.col();

        // Loop over a square grid around the animal, up to MAX_MATE_DISTANCE.
        for (int row = currentRow - matingDistance(); row <= currentRow + matingDistance(); row++) {
            for (int col = currentCol - matingDistance(); col <= currentCol + matingDistance(); col++) {
                Location loc = new Location(row, col);  // Create a new location.

                // Ensure the location is valid and not the same as the current location.
                if (field.isLocationValid(loc) && !loc.equals(location)) {
                    Animal animal = field.getAnimalAt(loc);
                    if (animal != null && animal.getGender() != this.gender) {  // Opposite gender found.
                        return loc;  // Found a mate within range.
                    }
                }
            }
        }
        return null;  // No mate found.
    }

    public int getFoodLevel() {
        return foodLevel;
    }


    /**
     * Infects the animal if it is not already infected.
     */
    public void infect() {
        if (!infected) {
            infected = true;
            infectionDuration = 0; // Reset infection timer.
        }
    }

    /**
     * Handles disease spread and death due to infection.
     */
    protected void handleDisease() {
        if (infected) {
            infectionDuration++;

            if (infectionDuration >= DISEASE_DEATH_TIME) {
                dieFromDisease(); // Kill the animal due to the disease.
            } else {
                spreadDisease(); // Spread disease to nearby animals.
            }
        }
    }

    /**
     * Spreads the disease to nearby animals.
     */
    private void spreadDisease() {
        List<Location> adjacentLocations = field.getAdjacentLocations(getLocation());
        for (Location loc : adjacentLocations) {
            Animal nearbyAnimal = field.getAnimalAt(loc);
            if (nearbyAnimal != null && !nearbyAnimal.infected) {
                if (rand.nextDouble() < INFECTION_PROBABILITY) {
                    nearbyAnimal.infect(); // Infect the nearby animal.
                }
            }
        }
    }

    /**
     * Kills the animal due to disease.
     */
    public void dieFromDisease() {
        setDead(); // The infected animal dies.
    }

    // Abstract method to be implemented in each subclass.
    protected abstract int getMaxAge();  // Each animal subclass must implement its own lifespan.
    protected abstract Animal createOffspring(Location location); // Method to create offspring.
    protected abstract int getBreedingAge(); // Method to get the animal's breeding age.
    protected abstract int getMaxLitterSize(); // Method to get the max litter size.
    protected abstract double getBreedingProbability(); // Method to get the breeding probability.
    protected abstract int matingDistance(); // Method to get the mating distance.



}
