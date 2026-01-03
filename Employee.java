class Employee {
    int salary;
    void Showsalary(int salary) {
        salary = 50_000;
    }
}

class Manager extends Employee {
        void Emplyee2() {
            salary = 60_000;
        }
        public static void main(String[] args) {
            Manager m = new Manager();
            m.Showsalary(0);
            m.Emplyee2();
        }
}