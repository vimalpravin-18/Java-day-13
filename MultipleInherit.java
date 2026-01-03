class GrandParent{
    void House() {
      System.out.println("This is Grandparent House");
    }
}

class Parent extends GrandParent {
    void Car() {
        System.out.println("This is Parent car");
    }
}

class Child extends Parent {
    void Bike() {
        System.out.println("This is Child Bike");
    }

    public static void main(String[] args) {
        Child ch = new Child();
        ch.House();
        ch.Car();
        ch.Bike();
    }
}