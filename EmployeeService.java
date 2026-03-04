import java.util.*;
public class EmployeeService{
    private ArrayList<Employee> empDetails = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public void loadEmployees() {

    empDetails.add(new Employee(1,"Sriram",45,"Management","CEO","-"));
    empDetails.add(new Employee(2,"Mukund",42,"HR","HR Manager","Sriram"));
    empDetails.add(new Employee(3,"Sebastian",38,"Finance","Finance Manager","Sriram"));
    empDetails.add(new Employee(4,"Aashritha",32,"Product Management","Dev Manager","Sriram"));
    empDetails.add(new Employee(5,"Mohammad Rafi",35,"HR","HR Lead","Mukund"));
    empDetails.add(new Employee(6,"Anjali Kumar",29,"HR","HR Associate","Mohammad Rafi"));
    empDetails.add(new Employee(7,"Joseph",40,"Finance","Finance Associate","Sebastian"));
    empDetails.add(new Employee(8,"Ramachandran",27,"Product Development","Tech Lead","Aashritha"));
    empDetails.add(new Employee(9,"Abhinaya Shankar",23,"Product Development","System Developer","Ramachandran"));
    empDetails.add(new Employee(10,"Imran Khan",28,"Product Testing","QA Lead","Ramachandran"));


    System.out.println("Employees added successfully");

    }

    public void viewEmployee(){

        for(Employee emp :  empDetails){
            System.out.println(emp);
        }
        
    }

    public List<Employee> searchEmp (String name){
        List<Employee> ans = new ArrayList<>();

        for(Employee e : empDetails){
            if(e.getName().equalsIgnoreCase(name)){
                ans.add(e);
                break;
            }
        }

        return ans;
    }

    public void updateEmp(int id ,String field ,String value){
        for(Employee e : empDetails){
            if(e.getId() == id){
                switch(field){
                    case "name":
                        e.setName(value);
                        break;
                    
                    case "department":
                        e.setDepartment(value);
                        break;
                    case "designation":
                        e.setDesignation(value);
                        break;
                    case "reporting to":
                        e.setReportingTo(value);
                        break;
                }
            }
        }
    }

    public void removeEmp(int id){
        String removedEmp =  "";
        for(Employee e : empDetails){

            if(e.getId() == id){
                removedEmp = e.getName();
                break;
            }
        }

        empDetails.removeIf(e -> e.getId() == id);

        System.out.println("Enter the name of the replacement manager ");

        String replacement = sc.nextLine();

        for(Employee e : empDetails){
            if(e.getReportingTo().equals(removedEmp)){
                if(replacement != null){
                    e.setReportingTo(replacement);
                }
            }
        }
    }


}