class Vehicle {
    double baseRate = 50.0;

    double calculateRent(int days) {
        return baseRate * days;
    }
}

class Car extends Vehicle {
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + (20.0 * days);
    }
}

class LuxuryCar extends Car {
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + 100.0;
    }
}

public class Problem03 {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle(),
            new Car(),
            new LuxuryCar()
        };

        int days = 3;
        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + " Rent for " + days + " days: " + v.calculateRent(days));
        }
    }
}
