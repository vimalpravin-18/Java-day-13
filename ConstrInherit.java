class Person {
    Person() {
        System.out.println("Parent Created");
    }
}

class Student extends Person {
    Student() {
        System.out.println("Student created");
    }
}

    public class ConstrInherit {
    public static void main(String[] args) {
        Student s = new Student();
    }
}