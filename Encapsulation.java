class Student {
    private int age;

    public void SetAge(int a) {
        if(a > 0) {
            age = a;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public int GetAge() {
        return age;
    }
}   

public class Encapsulation {
    public static void main(String[] args) {
        Student s = new Student();
            s.SetAge(12);
            System.out.println(s.GetAge());
    }
}