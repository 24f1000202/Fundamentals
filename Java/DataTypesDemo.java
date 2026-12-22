// this file compares simple java values with plant objects
public class DataTypesDemo {

    public static void main(String[] args) {
        // primitive values come first then object values
        showBasicTypes();
        showPlantObjects();
    }

    // java has eight primitive types and these examples show how they store plant data
    private static void showBasicTypes() {
        // byte is enough for a small count and uses less memory than int
        byte leafCount = 12;
        // short and int hold whole numbers but int is the usual default
        short heightInMm = 450;
        int seedCount = 100000;
        // the l suffix tells java this big whole number is a long
        long cellCount = 5000000000L;
        // float needs the f suffix but double is the usual decimal type
        float potSizeInLitres = 2.5f;
        double soilPh = 6.8;
        // char stores one character in this case a sunlight grade
        char sunlightGrade = 'A';
        // boolean is used for a yes or no value
        boolean isIndoor = true;

        // plus joins the text and the variable values into printed output
        System.out.println("Leaves: " + leafCount + ", Height: " + heightInMm + " mm");
        System.out.println("Seeds: " + seedCount + ", Cells: " + cellCount);
        System.out.println("Pot: " + potSizeInLitres + " L, Soil pH: " + soilPh);
        System.out.println("Sunlight: " + sunlightGrade + ", Indoor: " + isIndoor);
    }

    // objects store several related values and behavior together
    private static void showPlantObjects() {
        // this constructor uses the default water level and daily use
        Plant moneyPlant = new Plant("Money Plant");
        // this constructor supplies a custom starting water level and daily use
        Plant cactus = new Plant("Cactus", 50, 5);

        // the same method name runs with each object's own state
        moneyPlant.printStatus();
        cactus.printStatus();

        // this method reads the cactus id but does not change it
        System.out.println("Cactus ID: " + cactus.getPlantId());
        // this belongs to the whole class so it is called through the class name
        System.out.println("Total plants: " + Plant.getPlantCount());
    }
}

/*
output
Leaves: 12, Height: 450 mm
Seeds: 100000, Cells: 5000000000
Pot: 2.5 L, Soil pH: 6.8
Sunlight: A, Indoor: true
Money Plant (water: 100) is happy
Cactus (water: 50) is happy
Cactus ID: 2
Total plants: 2
 */