// this demo combines inheritance abstraction polymorphism and interfaces
public class OopConceptsDemo {

    public static void main(String[] args) {
        // the array uses the shared parent type while each element keeps its real subclass
        CarePlant[] garden = {new RosePlant(), new CactusPlant()};

        // polymorphism allows one call to use the method implementation of each object
        // the loop uses one shared method call for every subclass
        for (CarePlant plant : garden) {
            plant.printStatus();

            // instanceof prevents casting objects that do not support blooming
            if (plant instanceof Bloomable) {
                ((Bloomable) plant).bloom();
            }
        }
    }
}

// an interface describes behavior a class can add without defining how it is inherited
interface Bloomable {
    void bloom();
}

// this abstract parent shares plant setup and status code while deferring care tips to subclasses
abstract class CarePlant extends Plant {

    CarePlant(String plantName) {
        super(plantName); // reuse the parent constructor instead of duplicating setup
    }

    // subclasses must supply this missing behavior
    abstract String getCareTip();

    // overriding extends the inherited status method with care advice
    @Override
    public void printStatus() {
        super.printStatus();
        System.out.println("  Tip: " + getCareTip());
    }
}

// the rose is a careplant and it additionally promises blooming behavior
class RosePlant extends CarePlant implements Bloomable {

    RosePlant() {
        super("Rose");
    }

    @Override
    String getCareTip() {
        // this method supplies the abstract care tip required by the parent
        return "Needs morning sunlight";
    }

    @Override
    // this implementation fulfills the interface promise
    public void bloom() {
        System.out.println("  The rose is blooming");
    }
}

// the cactus shares the careplant behavior but does not promise blooming
class CactusPlant extends CarePlant {

    CactusPlant() {
        super("Cactus");
    }

    @Override
    String getCareTip() {
        // this subclass replaces the abstract method with cactus specific advice
        return "Water very little";
    }
}


/*output
Rose (water: 100) is happy
  Tip: Needs morning sunlight
  The rose is blooming
Cactus (water: 100) is happy
  Tip: Water very little
  */