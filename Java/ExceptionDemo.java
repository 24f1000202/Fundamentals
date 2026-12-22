/*
 * Hierarchy:
 * Throwable
 *   : Error                 (serious JVM problems, e.g. OutOfMemoryError)
 *   : Exception             (checked: must be handled or declared)
 *         : RuntimeException (unchecked, e.g. ArithmeticException)
 */


// this demo shows how a problem is raised caught and marked to the caller
public class ExceptionDemo {

    public static void main(String[] args) {
        // the valid and invalid calls show both normal and failure paths
        Plant tulsi = new Plant("Tulsi", 30, 20);

        waterSafely(tulsi, 40);
        waterSafely(tulsi, -10);
        findPlant(new Plant[] {tulsi}, 5);
    }

    // try runs risky code catch handles a known error and finally always runs
    private static void waterSafely(Plant plant, int amount) {
        // a thrown error jumps here to the matching catch block
        try {
            waterPlant(plant, amount);
            plant.printStatus();
        } catch (InvalidWaterException exception) {
            // getmessage shows the reason supplied when the exception was created
            System.out.println("Error: " + exception.getMessage());
        } finally {
            // finally is useful for cleanup or a guaranteed final action
            System.out.println("Watering attempt finished");
        }
    }

    // throws declares a possible checked failure so the caller must handle or forward it
    private static void waterPlant(Plant plant, int amount) throws InvalidWaterException {
        // zero or negative water is rejected before it changes plant state
        if (amount <= 0) {
            // throw creates the failure and stops this method immediately
            throw new InvalidWaterException("Water amount must be positive");
        }
        // this line runs only after the amount has passed validation
        plant.addWater(amount);
    }

    // unchecked exceptions do not require catch or throws in the method declaration
    private static void findPlant(Plant[] garden, int position) {
        // an invalid array position would throw the caught runtime exception
        try {
            garden[position].printStatus();
        } catch (ArrayIndexOutOfBoundsException exception) {
            // the catch turns an invalid position into a readable message
            System.out.println("No plant at position " + position);
        }
    }
}

// this custom exception is checked because it extends exception
class InvalidWaterException extends Exception {

    // the constructor stores the caller supplied explanation in exception
    InvalidWaterException(String message) {
        super(message);
    }
}

/* output
Tulsi (water: 70) is happy
Watering attempt finished
Error: Water amount must be positive
Watering attempt finished
No plant at position 5
*/