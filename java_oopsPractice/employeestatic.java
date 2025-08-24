public class employeestatic {
    int emp_id ;
    String emp_name ;
    void display(){
        System.out.println("Employee id is : "+emp_id);
        System.out.println("Employee name is : "+emp_name);
    }
     
    public static void main(String[] args){
        employeestatic obj = new employeestatic();
        obj.emp_id = 101;
        obj.emp_name = "Ravi";
        obj.display();
        employeestatic obj2 = new employeestatic();
        obj2.emp_id = 102;
        obj2.emp_name = "Sita";
        obj2.display();
    }
}
