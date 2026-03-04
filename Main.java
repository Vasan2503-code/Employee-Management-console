import java.util.*;
public class Main{
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        service.loadEmployees();

        while(true){
            System.out.println("----Employee Menu-----");
            System.out.println(" 1 . Show All Records ");
            System.out.println(" 2 . Search and Update Employee ");
            System.out.print(" 3 . Remove Employee ");
            System.out.println(" 4 . exit ");

            int option = sc.nextInt();
            sc.nextLine(); 

            switch(option){
                case 1:
                    System.out.println("Showing Employees");
                    service.viewEmployee();
                    break;

                case 2:
                    System.out.print("Enter the name of the employee to search");
                    String name = sc.nextLine();
                    List<Employee> ans = service.searchEmp(name);
                    for(Employee e : ans) System.out.print(e + " ");

                    System.out.println("Enter id number to update the employee Record");

                    int id = sc.nextInt();
                    sc.nextLine(); 

                    System.out.println("Enter the field name to update the Employee");

                    String field = sc.nextLine();
                    System.out.println("Enter the value to update the field");

                    String value = sc.nextLine();
                    service.updateEmp(id , field , value);

                    break;

                case 3:

                    System.out.println("Enter the Employee id to remove from the Records");

                    int Id = sc.nextInt();
                    sc.nextLine(); 

                    service.removeEmp(Id);
                    break;
                
                case 4:
                    System.exit(0);
            }
        }
    }
}