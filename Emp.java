class Employee{
    int ID;
    String name;
    double salary;
    void raisesalary(double percent){
        salary=salary+(salary*percent/100);
    }
    void display(){
        System.out.println("ID: "+ID);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }
}
public class Emp {
    public static void main(String[] args) {
        Employee emp[]=new Employee[10];
        int i=0;
        while(true){
            System.out.println("1. Add Employee");
            System.out.println("2. Raise Salary");
            System.out.println("3. Display Employee Details");
            System.out.println("4. Exit");
            java.util.Scanner sc=new java.util.Scanner(System.in);
            int choice=sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID:");
                    int id=sc.nextInt();
                    System.out.print("Enter Employee Name:");
                    String name=sc.next();
                    System.out.print("Enter Employee Salary:");
                    double salary=sc.nextDouble();
                    emp[i].ID=id;
                    emp[i].name=name;
                    emp[i].salary=salary;
                    System.out.println("Employee Added Successfully");
                    i++;
                    break;
                case 2:
                    System.out.print("\nEnter Employee ID to raise salary: ");
                    int empId=sc.nextInt();
                    int foundIndex=-1;
                    for(int j=0;j<i;j++){
                        if(emp[j].ID==empId){
                            foundIndex=j;
                            break;
                        }
                    }
                    if(foundIndex==-1){
                        System.out.println("Employee Not Found");
                        break;
                    }
                    System.out.print("\nEnter percentage to raise salary of "+emp[foundIndex]+" : ");
                    double percent=sc.nextDouble();
                    emp[foundIndex].raisesalary(percent);
                    System.out.println("Salary Raised Successfully");
                    break;
                case 3:
                    System.out.print("\nEnter Employee ID to display details: ");
                    int empIdDisplay=sc.nextInt();
                    int foundIndexDisplay=-1;
                    for(int j=0;j<i;j++){
                        if(emp[j].ID==empIdDisplay){
                            foundIndexDisplay=j;
                            break;
                        }
                    }
                    if(foundIndexDisplay==-1){
                        System.out.println("Employee Not Found");
                        break;
                    }
                    emp[foundIndexDisplay].display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    break;

                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
    }
	
}
