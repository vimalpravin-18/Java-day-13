class Employee {
    int salary = 40_000;
}

class Manager extends Employee {
    void Showsalary() {
        System.out.println("My salary is "+salary);
    }
    public static void main(String[] args) {
        Manager m = new Manager();
        m.Showsalary();
    }
}
