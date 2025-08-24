package KIET;

public class employe__k {
    public String Emp_name;
    private int salary;
    protected int employe_id;
    String organization;
    void employeeDetails(){
        System.out.println("Details of the employee : \n" + Emp_name + " " + salary + " " + employe_id + " " + organization );
    }
    public static void main(String[] args){
        employe__k ek = new employe__k();
        ek.Emp_name = "rahul";
        ek.employe_id = 150;
        ek.organization = "Nasa";
        ek.salary = 1000000000;
    }
}
