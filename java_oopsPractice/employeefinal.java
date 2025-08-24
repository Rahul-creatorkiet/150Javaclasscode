public class employeefinal {
    int emp_id;
    String name;
    final String org  = "kiet";
    void display(){
        System.out.println("Employee id is : "+emp_id);
        System.out.println("Employee name is : "+name);
    }
    public static void main(String[] args){
        employeefinal obj = new employeefinal();
        obj.emp_id = 101;
        obj.name = "Ravi";
        obj.display();
        System.out.println("Employee organization is : "+obj.org);
        // obj.org = "abc"; // we cannot change the value of final variable
    }
}
