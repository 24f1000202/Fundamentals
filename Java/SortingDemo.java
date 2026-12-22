import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// this demo shows ascending descending and custom sorting
public class SortingDemo {

    public static void main(String[] args) {
        // number sorting is shown first because its rule is built in
        sortNumbers();
        sortPlants();
    }

    // this method sorts the same number list in both directions
    private static void sortNumbers() {
        // aslist provides the starting values for the arraylist
        List<Integer> waterLevels = new ArrayList<>(Arrays.asList(70, 20, 90));
        // collections sort uses the natural ascending order for integers
        Collections.sort(waterLevels);
        System.out.println("Ascending: " + waterLevels);
        // reverseorder changes the natural order to descending
        waterLevels.sort(Comparator.reverseOrder());
        System.out.println("Descending: " + waterLevels);
    }

    // plant objects need a sorting rule to decide which comes first
    private static void sortPlants() {
        List<Plant> plants = new ArrayList<>();
        // the list starts in this insertion order before sorting changes it
        plants.add(new Plant("Tulsi"));
        plants.add(new Plant("Cactus"));
        plants.add(new Plant("Rose"));

        // comparable is the default rule stored inside plant
        // collections sort uses the plant compareto result
        Collections.sort(plants);
        printPlants("By name", plants);

        // comparator provides a separate rule without editing plant
        // this comparator extracts each plant id as the sort value
        plants.sort(Comparator.comparingInt(Plant::getPlantId));
        printPlants("By ID", plants);
    }

    // this helper prints the current order with the chosen title
    private static void printPlants(String title, List<Plant> plants) {
        System.out.println(title + ":");
        // each loop pass prints one plant id and name
        for (Plant plant : plants) {
            System.out.println("  " + plant.getPlantId() + " " + plant.getPlantName());
        }
    }
}

/* output
Ascending: [20, 70, 90]
Descending: [90, 70, 20]
By name:
  2 Cactus
  3 Rose
  1 Tulsi
By ID:
  1 Tulsi
  2 Cactus
  3 Rose
*/
