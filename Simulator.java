import java.util.*;

/**
 * A simple predator-prey stimulator, based on a rectangular field containing
 * animals such as Lions, Jaguars, Monkeys, Deer, Frogs and plants (grass).
 *
 * @author David J. Barnes and Michael Kölling
 * @version 7.1
 */
public class Simulator
{
    // Constants representing configuration information for the simulation.

    // The default width and depth for the grid.
    private static final int DEFAULT_WIDTH = 120;
    private static final int DEFAULT_DEPTH = 80;

    // The probability of grass growing in each location at the start.
    private static final double DEFAULT_GRASS_DENSITY = 0.6;

    // Probability of animal creation in a given grid location.
    private static final double Lion_CREATION_PROBABILITY = 0.02;
    private static final double Jaguar_CREATION_PROBABILITY = 0.08;
    private static final double Monkey_CREATION_PROBABILITY = 0.06;
    private static final double Deer_CREATION_PROBABILITY = 0.04;
    private static final double Frog_CREATION_PROBABILITY = 0.03;

    // The simulation begins at daytime
    private boolean isDaytime = true;
    // The current state of the field.
    private Field field;
    // The current step of the simulation.
    private int step;
    // A graphical view of the simulation.
    private final SimulatorView view;
    // The weather system affecting the stimulation
    private Weather weather; //Add weather object



    /**
     * Construct a simulation field with default size.
     */
    public Simulator()
    {
        this(DEFAULT_DEPTH, DEFAULT_WIDTH, DEFAULT_GRASS_DENSITY);
    }

    /**
     * Create a simulation field with the given size.
     * @param depth Depth of the field. Must be greater than zero.
     * @param width Width of the field. Must be greater than zero.
     */
    public Simulator(int depth, int width, double grassDensity)
    {
        if(width <= 0 || depth <= 0) {
            System.out.println("The dimensions must be >= zero.");
            System.out.println("Using default values.");
            depth = DEFAULT_DEPTH;
            width = DEFAULT_WIDTH;
            grassDensity = DEFAULT_GRASS_DENSITY;
        }

        // Initialize field, view, and weather system.
        field = new Field(depth, width);
        view = new SimulatorView(depth, width);
        weather = new Weather(); //Initialise weather

        reset();
    }

    /**
     * Run the simulation from its current state for a reasonably long
     * period (500 steps).
     */
    public void runLongSimulation()
    {
        simulate(500);
    }
    
    public String displayTime() {
        if (isDaytime) {
            return "Day";
        }
        else {
            return "Night";
        }
    }

    /**
     * Run the simulation for the given number of steps.
     * Stop before the given number of steps if it ceases to be viable.
     * @param numSteps The number of steps to run for.
     */
    public void simulate(int numSteps)
    {
        reportStats();
        for(int n = 1; n <= numSteps && field.isViable(); n++) {
            simulateOneStep();
            delay(50); // Adjust this to change execution speed
        }
    }

    /**
     * Run the simulation from its current state for a single step.
     * Handles time of day, weather changes, animal actions, and plant growth
     */
    public void simulateOneStep()
    {
        step++;

        //Time of day alternates between day and night after every three steps
        if (step % 3 == 0 && step > 0) {
            isDaytime = !isDaytime;
        }

        // Change weather every 20 steps
        if(step % 20 == 0){
            weather.changeWeather();
        }

        // Create a new field to store the next state
        Field nextFieldState = new Field(field.getDepth(), field.getWidth());

        List<Animal> animalsCopy = new ArrayList<>(field.getAnimals()); //Prepare next step
        List<Animal> deadAnimals = new ArrayList<>(); //Store dead animals

        //Iterate over all animals and allow them to act
        for (Animal anAnimal : animalsCopy) {
            anAnimal.act(field, nextFieldState, isDaytime, weather);

            // Collect dead animals for removal
            if (!anAnimal.isAlive()) { // Collect dead animals for removal
                deadAnimals.add(anAnimal);
            }
        }

        //Remove dead animals after iteration to avoid errors
        field.getAnimals().removeAll(deadAnimals);

        // Replace the old field with the updated state.
        field = nextFieldState;

        // Grow plants in the field
        growPlants();

        reportStats();
        view.showStatus(step, field);
    }


    /**
     * Allows plants to grow in the field.
     * Plants only grow when it rains.
     */
    public void growPlants() {
        Random rand = new Random();

        //Grow existing plants
        for (Plant plant: field.getAllPlants()) {
            plant.grow(weather, isDaytime);
        }

        //Randomly row plants in empty locations
        for (int row = 0; row < field.getDepth(); row++) {
            for (int col = 0; col < field.getWidth(); col++) {
                Location location = new Location(row, col);

                // Place a new plant only if no plant exists and the probability is met
                if (field.getPlantAt(location) == null && rand.nextDouble() <= DEFAULT_GRASS_DENSITY) {
                    field.placePlant(new Plant(location, field), location);
                }
            }
        }
    }




    /**
     * Reset the simulation to a starting position.
     * Clears the field and populates it with animals and plants
     */
    public void reset()
    {
        step = 0;
        populate();
        view.showStatus(step, field);
    }

    /**
     * Populate the field with animals and plants
     */
    private void populate()
    {
        Random rand = Randomizer.getRandom();
        field.clear();
        for(int row = 0; row < field.getDepth(); row++) {
            for(int col = 0; col < field.getWidth(); col++) {
                Location location = new Location(row, col);

                // Add grass to some locations
                if(rand.nextDouble() <= DEFAULT_GRASS_DENSITY) {
                    field.placePlant(new Plant(location, field), location);
                }

                // Add animals based on creation probabilities
                if(rand.nextDouble() <= Lion_CREATION_PROBABILITY) {

                    Lion Lion = new Lion(true, location, field);
                    field.placeAnimal(Lion, location);
                }
                else if(rand.nextDouble() <= Deer_CREATION_PROBABILITY) {

                    Deer Deer = new Deer(true, location, field);
                    field.placeAnimal(Deer, location);
                }
                else if(rand.nextDouble() <= Jaguar_CREATION_PROBABILITY){

                    Jaguar Jaguar = new Jaguar(true, location, field);
                    field.placeAnimal(Jaguar, location);
                }
                else if(rand.nextDouble() <= Monkey_CREATION_PROBABILITY){

                    Monkey Monkey = new Monkey(true, location, field);
                    field.placeAnimal(Monkey, location);
                }
                else if(rand.nextDouble() <= Frog_CREATION_PROBABILITY){

                    Frog Frog = new Frog(true, location, field);
                    field.placeAnimal(Frog, location);
                }
                //Else leave the location empty.

            }
        }
    }

    /**
     * Report on the number of each type of animal in the field.
     */
    public void reportStats()
    {
        //System.out.print("Step: " + step + " ");
        field.fieldStats();
    }

    /**
     * Pause for a given time.
     * @param milliseconds The time to pause for, in milliseconds
     */
    private void delay(int milliseconds)
    {
        try {
            Thread.sleep(milliseconds);
        }
        catch(InterruptedException e) {
            // ignore
        }
    }
}
