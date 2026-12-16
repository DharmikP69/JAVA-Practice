interface Engine {
    String start();
}

class PetrolEngine implements  Engine { 
    @Override 
    public String start() { 
        return "Petrol engine started";
    }
}

class ElectricEngine implements Engine {
    @Override
    public String start() {
        return "Electric motor started";
    }
}

class Car {
    private final Engine engine;          // Car HAS-A Engine

    Car(Engine engine) {                  // the engine comes in from outside
        this.engine = engine;
    }

    String drive() {
        return engine.start() + " -> car moving";
    }
    //P8 : I do not know this
}

public class J0156 {
    public static void main(String[] args) {
        Car c1 = new Car(new PetrolEngine()); 
        Car c2 = new Car(new ElectricEngine());
        System.out.println(c1.drive());                        // P1 Petrol engine started -> car moving
        System.out.println(c2.drive());                        // P2 Electric motor started -> car moving

        Engine e = new ElectricEngine();
        Car c3 = new Car(e);
        Car c4 = new Car(e);
        System.out.println(c3.drive().equals(c4.drive()));     // P3 true both have same engine "e" no there is no problem sharing 
                                                               // one engine object between two cars
        System.out.println(e instanceof PetrolEngine);         // P4 yes it is compile false 

        // Car c5 = new Car();                                 // P5 compile time error, No value passes to the constructor
        // Car c6 = new Car(null); c6.drive();                 // P6 NullPoiterException cause the engine is null and it is run time error
    }
}
//Output : 
// Petrol engine started -> car moving
// Electric motor started -> car moving
// true
// false