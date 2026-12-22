public class Plant implements Comparable<Plant> {

    // these values are shared settings for every plant
    private static final int MAX_WATER_LEVEL = 100;
    private static final int THIRSTY_BELOW = 40;

    // this count belongs to the class rather than one plant object
    private static int plantCount = 0;

    // these fields hold the different state of each plant
    private final int plantId;       // this id is assigned once and should not change
    private String plantName;        // non-primitive type
    private int waterLevel;          // primitive type
    private int dailyWaterUse;

    // the short constructor provides normal starting values
    public Plant(String plantName) {
        // this passes defaults to the main constructor so setup stays in one place
        this(plantName, MAX_WATER_LEVEL, 10);
    }

    public Plant(String plantName, int waterLevel, int dailyWaterUse) {
        plantCount++;
        this.plantId = plantCount;
        this.plantName = plantName;
        this.waterLevel = waterLevel;
        this.dailyWaterUse = dailyWaterUse;
    }

    public void addWater(int amount) {
        // this temporary value is used only while calculating the new level
        int newLevel = waterLevel + amount;
        waterLevel = Math.min(newLevel, MAX_WATER_LEVEL);
    }

    public void spendDay() {
        waterLevel = Math.max(waterLevel - dailyWaterUse, 0);
    }

    public boolean isThirsty() {
        return waterLevel < THIRSTY_BELOW;
    }

    public void printStatus() {
        String mood = isThirsty() ? "needs water" : "is happy";
        System.out.println(plantName + " (water: " + waterLevel + ") " + mood);
    }

    public String getPlantName() {
        return plantName;
    }

    // sets and maps use equals and hashcode together to recognize matching plants
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Plant)) {
            return false;
        }
        return plantName.equals(((Plant) other).plantName);
    }

    @Override
    public int hashCode() {
        return plantName.hashCode();
    }

    // this gives the plant class a normal sort order based on name
    @Override
    public int compareTo(Plant other) {
        return plantName.compareTo(other.plantName);
    }

    public int getPlantId() {
        return plantId;
    }

    public static int getPlantCount() {
        return plantCount;
    }
}