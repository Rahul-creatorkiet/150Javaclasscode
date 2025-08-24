public class Employee {
     String name;
     int age;
     String position;

    public Employee(String name, int age, String position) {
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public void Info() {
        System.out.println("Detail of the Employee are: " + name + ", " + age + ", " + position);
    }
    // copy(Employee emp) {
    //     this.name = emp.name;
    //     this.age = emp.age;
    //     this.position = emp.position;
    // }
public static void main(String[] args) {
    Employee emp1 = new Employee("John", 30, "Software Engineer");
    emp1.Info();
    
    Employee emp2 = new Employee("Jane", 28, "Data Analyst");
    emp2.Info();

    Employee emp3 = new Employee("ravi", 52, "Manager");
    // emp3.copy(emp1);
    emp3.name = "Rahul";
    emp3.Info();
}
}