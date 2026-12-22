public class ClassObjectDemo {

    public static void main(String[] args) {
        // these two objects come from the same plant class but keep separate state
        Plant tulsi = new Plant("Tulsi", 70, 20);
        Plant cactus = new Plant("Cactus", 50, 5);

        System.out.println("Monday morning");
        printBoth(tulsi, cactus);

        // spending two days lowers each plant independently
        tulsi.spendDay();
        tulsi.spendDay();
        cactus.spendDay();
        cactus.spendDay();

        System.out.println("\nWednesday morning");
        printBoth(tulsi, cactus);

        // only tulsi is watered here so the cactus value should stay unchanged
        if (tulsi.isThirsty()) {
            tulsi.addWater(60);
        }

        System.out.println("\nAfter watering");
        printBoth(tulsi, cactus);
    }

    // a helper method keeps the repeated printing in one place
    private static void printBoth(Plant first, Plant second) {
        first.printStatus();
        second.printStatus();
    }
}

/** output
Monday morning
Tulsi (water: 70) is happy
Cactus (water: 50) is happy

Wednesday morning
Tulsi (water: 30) needs water
Cactus (water: 40) is happy

After watering
Tulsi (water: 90) is happy
Cactus (water: 40) is happy
 */