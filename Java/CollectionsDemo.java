import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// this demo compares list set and map with the same kind of plant data
public class CollectionsDemo {

    public static void main(String[] args) {
        // number collections are simple to inspect before object collections
        showNumberCollections();

        Plant tulsi = new Plant("Tulsi");
        Plant cactus = new Plant("Cactus");
        Plant sameTulsi = new Plant("Tulsi");

        showPlantList(tulsi, cactus, sameTulsi);
        showPlantSet(tulsi, cactus, sameTulsi);
        showPlantMap(tulsi, cactus);
    }

    // generic collections store objects so java uses integer instead of int
    private static void showNumberCollections() {
        // arraylist keeps insertion order and allows repeated values
        List<Integer> waterLevels = new ArrayList<>();
        waterLevels.add(70);
        waterLevels.add(50);
        waterLevels.add(70);
        System.out.println("List: " + waterLevels);
        // get reads a position without removing the stored value
        System.out.println("First: " + waterLevels.get(0));
        // contains checks for a matching value
        System.out.println("Has 50: " + waterLevels.contains(50));
        // integer valueof makes remove search for the value fifty instead of an index
        waterLevels.remove(Integer.valueOf(50));
        System.out.println("After remove: " + waterLevels);
        // hashset removes duplicate values when building the set
        System.out.println("Set: " + new HashSet<>(waterLevels));

        // a map links each key to one value
        Map<String, Integer> levelByName = new HashMap<>();
        levelByName.put("Tulsi", 70);
        // reusing a key replaces its old value instead of adding another entry
        levelByName.put("Tulsi", 90);
        System.out.println("Map: " + levelByName);
    }

    // list preserves order and can hold the same object more than once
    private static void showPlantList(Plant first, Plant second, Plant third) {
        // generic type plant makes this list accept only plant objects
        List<Plant> plants = new ArrayList<>();
        plants.add(first);
        plants.add(second);
        plants.add(third);
        // remove deletes the matching cactus object from the list
        plants.remove(second);

        System.out.println("List size: " + plants.size());
        // for each shows one remaining plant at a time
        for (Plant plant : plants) {
            plant.printStatus();
        }
    }

    // set ignores repeated objects instead of keeping separate entries
    private static void showPlantSet(Plant first, Plant second, Plant third) {
        Set<Plant> plants = new HashSet<>();
        plants.add(first);
        plants.add(second);
        // this tulsi duplicate is ignored because both objects have the same name
        plants.add(third);

        System.out.println("Set size: " + plants.size());
        // contains returns true when set equality finds this plant
        System.out.println("Has Tulsi: " + plants.contains(third));
    }

    // this map stores a backup plant for every plant key
    private static void showPlantMap(Plant first, Plant second) {
        // both sides of the pair use the plant type
        Map<Plant, Plant> backupPlants = new HashMap<>();
        backupPlants.put(first, second);
        backupPlants.put(second, first);

        // entryset exposes each key and value pair for the loop
        for (Map.Entry<Plant, Plant> entry : backupPlants.entrySet()) {
            System.out.println(entry.getKey().getPlantName() + " -> "
                    + entry.getValue().getPlantName());
        }
    }
}
/* output
List: [70, 50, 70]
First: 70
Has 50: true
After remove: [70, 70]
Set: [70]
Map: {Tulsi=90}
List size: 2
Tulsi (water: 100) is happy
Tulsi (water: 100) is happy
Set size: 2
Has Tulsi: true
Tulsi -> Cactus
Cactus -> Tulsi
*/