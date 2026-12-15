class Vehicle {
    double calculateRent(int days) {
        return 500 * days;
    }
}

class Car extends Vehicle {
    double calculateRent(int days) {
        return super.calculateRent(days) + 1000;
    }
}

class LuxuryCar extends Car {
    double calculateRent(int days) {
        return super.calculateRent(days) + 2000;
    }
}

public class c3p3 {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle(),
            new Car(),
            new LuxuryCar()
        };

        int days = 3;

        for (Vehicle v : vehicles) {
            System.out.println(
                v.getClass()
                + " Rent: Rs. "
                + v.calculateRent(days)
            );
        }
    }
}
