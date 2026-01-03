class sides {
    int sides = 0;
}

class Triangle extends sides {
    int sides = 3;

    void PrintSides() {
        System.out.println("Parent Sides : "+ super.sides);
        System.out.println("Trinangle Sides : " + sides);
    }
    public static void main(String[] args) {
        Triangle t = new Triangle();
        t.PrintSides();
    }
}