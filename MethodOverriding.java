class Vechicle {
    void run() {
        System.out.println("Vechicle is running");
    }
}

class Bike extends Vechicle {

    @Override
    void run() {
        System.out.println("Bike is Running");
    }

    public static void main(String[] args) {
        Vechicle v = new Bike();
        v.run();
    }
}