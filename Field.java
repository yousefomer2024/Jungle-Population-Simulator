import java.util.*;

/**
 * Represent a rectangular grid of field positions.
 * Each position is able to store a single animal/object.
 * 
 * @author David J. Barnes and Michael Kölling
 * @version 7.0
 */
public class Field
{
    // A random number generator for providing random locations.
    private static final Random rand = Randomizer.getRandom();
    // The dimensions of the field.
    private final int depth, width;
    // Animals mapped by location.
    private final Map<Location, Animal> field = new HashMap<>();
    // The animals.
    private final List<Animal> animals = new ArrayList<>();
    // The plants
    private final Map<Location, Plant> plants = new HashMap<>();

    /**
     * Represent a field of the given dimensions.
     * @param depth The depth of the field.
     * @param width The width of the field.
     */
    public Field(int depth, int width)
    {
        this.depth = depth;
        this.width = width;
    }

    /**
     * Returns all plant objects in the plants map
     */
    public Collection<Plant> getAllPlants() {
        return plants.values(); // Return all plants in the field
    }

    /**
     * Place a plant at the given location.
     * If there is already a plant at the location it will
     * be replaced.
     * @param plant The plant to be placed.
     * @param location Where to place the plant.
     */
    public void placePlant(Plant plant, Location location) {
        assert location != null; // Ensure the location is not null
        plants.put(location, plant); // Add or replace the plant at the location
    }

    /**
     * Return the plant at the given location, if any.
     * @param location location in the field.
     * @return The plant at the given location, or null if there is none.
     */
    public Plant getPlantAt(Location location) {
        return plants.get(location); // Return the plant at the given location or null.
    }


    /**
     * Place an animal at the given location.
     * If there is already an animal at the location it will
     * be lost.
     * @param anAnimal The animal to be placed.
     * @param location Where to place the animal.
     */
    public void placeAnimal(Animal anAnimal, Location location)
    {
        assert location != null; // Ensure the location is not null
        Object other = field.get(location); // Check is there's another animal at the location.
        if(other != null) {
            animals.remove(other); // Remove the previous animal from the list.
        }
        field.put(location, anAnimal); // Place the new animal in the field.
        animals.add(anAnimal); // Add the animal to the list of animals.
    }
    
    /**
     * Return the animal at the given location, if any.
     * @param location Where in the field.
     * @return The animal at the given location, or null if there is none.
     */
    public Animal getAnimalAt(Location location)
    {
        return field.get(location); // Return the animal at the given location or null.
    }

    /**
     * Get a shuffled list of the free adjacent locations.
     * @param location Get locations adjacent to this.
     * @return A list of free adjacent locations.
     */
    public List<Location> getFreeAdjacentLocations(Location location) // Get adjacent locations.
    {
        List<Location> free = new LinkedList<>();
        List<Location> adjacent = getAdjacentLocations(location);
        for(Location next : adjacent) {
            Animal anAnimal = field.get(next);
            if(anAnimal == null) {
                free.add(next);
            }
            else if(!anAnimal.isAlive()) {
                free.add(next);
            }
        }
        return free; // Return the list of free adjacent locations.
    }

    /**
     * Return a shuffled list of locations adjacent to the given one.
     * The list will not include the location itself.
     * All locations will lie within the grid.
     * @param location The location from which to generate adjacencies.
     * @return A list of locations adjacent to that given.
     */
    public List<Location> getAdjacentLocations(Location location)
    {
        // The list of locations to be returned.
        List<Location> locations = new ArrayList<>();
        if(location != null) {
            int row = location.row();
            int col = location.col();
            for(int roffset = -1; roffset <= 1; roffset++) {
                int nextRow = row + roffset;
                if(nextRow >= 0 && nextRow < depth) {
                    for(int coffset = -1; coffset <= 1; coffset++) {
                        int nextCol = col + coffset;
                        // Exclude invalid locations and the original location.
                        if(nextCol >= 0 && nextCol < width && (roffset != 0 || coffset != 0)) {
                            locations.add(new Location(nextRow, nextCol));
                        }
                    }
                }
            }
            
            // Shuffle the list. Several other methods rely on the list
            // being in a random order.
            Collections.shuffle(locations, rand);
        }
        return locations;
    }

    /**
     * Print out the number predators, prey and plants in the field.
     */
    public void fieldStats()
    {
        int numLions = 0, numDeer = 0, numJaguars = 0, numMonkeys = 0, numFrogs = 0, numPlants = 0;
        
        for(Animal anAnimal : field.values()) {
            if(anAnimal instanceof Lion Lion) {
                if(Lion.isAlive()) {
                    numLions++; // Count alive Lions.
                }
            }
            else if(anAnimal instanceof Deer Deer) {
                if(Deer.isAlive()) {
                    numDeer++; // Count alive Deer.
                }
            }
            else if(anAnimal instanceof Jaguar Jaguars){
                if(Jaguars.isAlive()){
                    numJaguars++; // Count alive Jaguars.
                }
            }
            else if(anAnimal instanceof Monkey Monkey){
                if(Monkey.isAlive()){
                    numMonkeys++; // Count alive Monkeys.
                }
            }
            else if(anAnimal instanceof Frog Frog){
                if(Frog.isAlive()){
                    numFrogs++; // Count alive Frogs.
                }
            }
        }
        
        for (Plant pl : plants.values()) {
            if (pl.isAlive()) {
               numPlants ++; // Count plants in the field. 
            }
        }
        
        System.out.printf("Deers: %d  Lions: %d  Jaguars: %d  Monkeys: %d  Frogs: %d Plants: %d %n", 
                  numDeer, numLions, numJaguars, numMonkeys, numFrogs, numPlants); // print stats.

    }

    /**
     * Empty the field.
     */
    public void clear()
    {
        field.clear(); // Remove all animals from the field
        plants.clear(); // Remove all plants from the field.
    }

    /**
     * Check if the field is still viable
     * @return true if the field is viable, false otherwise
     */
    public boolean isViable()
    {
        for (Animal anAnimal : animals) {
            if (anAnimal.isAlive()) {
                return true; // If there is at least one animal alive, continue the simulation.
            }
        }
        return false; // If no animals are alive, stop the simulation.
    }
    
    /**
     * Get the list of animals.
     * @return The list of animals in the field
     */
    public List<Animal> getAnimals()
    {
        return animals;
    }

    /**
     * Return the depth of the field.
     * @return The depth of the field.
     */
    public int getDepth()
    {
        return depth;
    }
    
    /**
     * Return the width of the field.
     * @return The width of the field.
     */
    public int getWidth()
    {
        return width;
    }

    /**
     * Check if the loation is valid within the field boundaries.
     * @param location The location to check
     * @return true if the location is valid, false otherwise.
     */
    public boolean isLocationValid(Location location) {
        int row = location.row();
        int col = location.col();
        return row >= 0 && row < getDepth() && col >= 0 && col < getWidth();
    }

    /**
     * Remove an animal from the field and the list of animals.
     * @param animal The animal to remove.
     */
    public void removeAnimal(Animal animal) {
        field.remove(animal.getLocation()); // Remove from field map using the animal's location
        animals.remove(animal); // Remove from the list of animals
    }
    
    public void removePlant(Plant plant) {
        plants.remove(plant.getLocation()); // Remove from field map using the plants location
    }
}
