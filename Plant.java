import java.util.*;
/**
 * Plants grow at a constant rate and cannot move. Plants
 * can be consumed by herbivores.
 * 
 * 
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class Plant {
    
    private int growthStage; // The current growth Stage
    
    private static final int MAX_GROWTH_STAGE = 50; //
    
    private boolean alive; //A flag to track whether the animal is alive or not
    private Random rand;
    private Field field; //reference to the field the plant is in
    private Location location; //The location of the plant in the field

    public Plant(Location location, Field field) {
        this.alive = true;
        this.location = location;
        this.rand = new Random();
        //set the initial growth stage to a random value between 1 and 50
        growthStage = rand.nextInt(50) + 1; 
    }
    
    /**
     * Return the plant's location.
     * @return The plant's location.
     */
    public Location getLocation()
    {
        return location;
    }

    /**
     * Check whether the plant is alive or not.
     * @return true if the plant is still alive.
     */
    public boolean isAlive() {
        return alive; 
    }
    /**
     * Return the plant's growth stage.
     * @return The plant's current growth stage.
     */
    public int getGrowthStage() {
        return growthStage;
    }

    /**
     * Simules plant consumption by herbivores.
     * A random amount of the plant is eaten between 1 and its current growth stage (inclusive)
     * @return The amount of the plant that was eaten
     */
    public int consume() {
        if (growthStage > 0) {
            int eaten = rand.nextInt(growthStage) + 1;
            decrementEaten(eaten);
            return eaten;
        }
        return 0;
    }
    
    /**
     * Reduce the plants growth stage by amount eaten
     * If the growth stage of the plant reaches 0, it is set to dead
     * @param 
     */
    public void decrementEaten(int eaten) {
        growthStage -= eaten;
        //if the plant has been entirely eaten set to dead
        if (growthStage <= 0) { 
            setDead();
        }
    }

    /**
     * Causes the plant to grow
     * If the weather is rainy the plant grows by 5 units
     * If the weather is sunny the plant grows by 3 units
     * For any other weather condition the plant growth 
    **/
    public void grow(Weather weather, boolean isDaytime) {
        //Plants only grow if they haven't reached the max growth stage
            if (!isDaytime) {
                return; //plants do not grow at night
            }
            
            if (growthStage < MAX_GROWTH_STAGE) {
                //if it is rainy, plants grow by 5 units but do not exceed max growth stage
                if (weather.isRainy()) {
                    growthStage = Math.min(growthStage + 5, MAX_GROWTH_STAGE);
                }
                 //if it is sunny, plants grow by 3 units but do not exceed max growth stag
                else if (weather.isSunny()){
                    growthStage = Math.min(growthStage + 3, MAX_GROWTH_STAGE); ;
                }
                // in any other weather conditions (e.g. fog) plant growth is decremented
                else {
                    growthStage --;
                    //if growth stage reaches 0, plant dies
                    if (growthStage <= 0) {
                        setDead();
                    }
                }
            }
            else {
                return; //Plant does not grow if it is at the maximum growth stage
            }
    }
    
    
    /**
     * Indicate that the plant is no longer alive.
     */
    public void setDead() {
        alive = false;
        location = null;
        if (field != null) {
            field.removePlant(this);  // Remove this plant from the field.
        }
    }
}
