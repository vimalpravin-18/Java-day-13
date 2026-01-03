 class Parent {
    void show() {
        System.out.println("This is parent class");
    }
}

  class Child extends Parent {
    void display() {
        System.out.println("This is child class");
    }

    public static void main(String[] args) {
        Child c = new Child();
        c.show();     // parent method
        c.display();  // child method
    }
}
