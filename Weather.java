import java.util.*;

/**
 * The Weather class stimulates changing weather conditions in the stimulation.
 * Weather affects various aspects of the ecosystem, such as plant growth
 * and predator-prey interactions.
 */
public class Weather {

    // Enum representing different weather conditions
    public enum Condition {SUNNY, RAINY, FOGGY}

    // Random object to generate weather changes
    public static final Random rand = new Random();

    // Stores the current weather condition
    private Condition currentWeather;

    /**
     * Constructor for objects of class Weather
     * Initializes the weather by randomly setting the starting condition.
     */
    public Weather()
    {
        changeWeather(); // Randomly set initial weather condition.
    }

    /**
     * Randomly changes the weather condition
     * The new weather is chosen randomly from the available conditions.
     */
    public void changeWeather(){
        int weatherIndex = rand.nextInt(3); //0=SUNNY, 1=RAINY, 2=FOGGY
        currentWeather=Condition.values()[weatherIndex]; // Set the new weather
    }

    /**
     * Returns the current weather condition.
     * @return The current weather as a Condition enum
     */
    public Condition getCurrentCondition(){
        return currentWeather;
    }

    /**
     * Checks if the current weather is rainy.
     * @return True if the weather is RAINY, false otherwise,
     */
    public boolean isRainy(){
        return currentWeather == Condition.RAINY;
    }

    /**
     * Checks if the current weather is foggy
     * @return True of the weather is FOGGY, false otherwise.
     */
    public boolean isFoggy(){
        return currentWeather == Condition.FOGGY;
    }

    /**
     * Checks if the current weather is sunny.
     * @return True if the weather is SUNNY, false otherwise
     */
    public boolean isSunny(){
        return currentWeather == Condition.SUNNY;
    }
}
