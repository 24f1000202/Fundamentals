// this demo shows when loops and choices help in plant tasks
public class ControlFlowDemo {

    public static void main(String[] args) {
        // all garden entries are objects with different starting states
        Plant[] garden = {
            new Plant("Tulsi", 30, 20),
            new Plant("Cactus", 90, 5),
            new Plant("Rose", 0, 15)
        };

// if else chooses one action and returns only the matching result
        waterThirstyPlants(garden);
        countDaysUntilThirsty(garden[1]);
        printCareTip("Cactus");
        fillWateringCan();
        checkPlant(garden[1]);
    }

// if else chooses one action based on the plant state
    private static void checkPlant(Plant plant) {
        if (plant.isThirsty()) {
            System.out.println("Time to water this plant");
        } else {
            System.out.println("No water needed today");
        }
    }

// for each is useful when every item matters and no index is needed
    // continue skips only the current plant and resumes with the next one
    private static void waterThirstyPlants(Plant[] garden) {
        for (Plant plant : garden) {
            // the exclamation mark negates the thirsty check
            if (!plant.isThirsty()) {
                continue;
            }
            // watering is limited to plants that passed the check above
            plant.addWater(50);
            plant.printStatus();
        }
    }


// a while loop is useful when the number of repetitions is not known
    private static void countDaysUntilThirsty(Plant plant) {
        int days = 0;
        // each pass advances one day and increases the count
        while (!plant.isThirsty()) {
            plant.spendDay();
            days++;
        }
        System.out.println("Days until thirsty: " + days);
    }

// switch compares the name against fixed options and default handles the rest
    private static void printCareTip(String plantName) {
        switch (plantName) {
            // this exact match selects cactus care advice
            case "Cactus":
                System.out.println("Water rarely");
                break;
            case "Tulsi":
                System.out.println("Keep in sunlight");
                break;
            // default is the fallback for names outside the listed cases
            default:
                System.out.println("Water regularly");
        }
    }

// do while always performs one pass because the condition is checked at the end
    private static void fillWateringCan() {
        int litres = 0;
        // litres is increased before the loop checks whether to continue
        do {
            litres++;
            System.out.print("Filling: ");
            for (int i = 0; i < litres; i++) {
                System.out.print("#");
            }
            System.out.println();
        } while (litres < 3);
    }
}

/*output
Tulsi (water: 80) is happy
Rose (water: 50) is happy
Days until thirsty: 11
Water rarely
Filling: #
Filling: ##
Filling: ###
*/