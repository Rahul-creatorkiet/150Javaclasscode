public class employeecoss {
    int id;
    String name;
    String organization = "kiet";

    void details(){
        System.out.println("Employee id is : "+id);
        System.out.println("Employee name is : "+name);
        System.out.println("Employee organization is : "+organization);
    }
    class faculty{
        String subject;
        String department;

    }
    class inheritance extends faculty{
        void display(){
            System.out.println("Employee id is : "+id);
            System.out.println("Employee name is : "+name);
            System.out.println("Employee organization is : "+organization);
        }
    }
    public static void main(String[] args) {
        employeecoss emp = new employeecoss();
        emp.id = 101;
        emp.name = "Ravi";
        emp.details();
        emp.organization = "ABC Corp";
        employeecoss.faculty fac = emp.new faculty();
        fac.subject = "Mathematics";
        fac.department = "Science";
        System.out.println("Updated Employee organization is : "+emp.organization);
    }
}
