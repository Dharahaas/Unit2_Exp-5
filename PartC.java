package Unit2exp5;
import java.io.*;
import java.util.*;
public class PartC{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String filename="employees.ser";
        while(true){
            System.out.println("1.Add Employee\n2.Display All Employees\n3.Exit");
            int choice=sc.nextInt();
            sc.nextLine();
            if(choice==1){
                System.out.print("Enter ID: ");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name=sc.nextLine();
                System.out.print("Enter Designation: ");
                String desig=sc.nextLine();
                System.out.print("Enter Salary: ");
                double salary=sc.nextDouble();
                sc.nextLine();
                Employee emp=new Employee(id,name,desig,salary);
                List<Employee> list=new ArrayList<>();
                try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(filename))){
                    list=(List<Employee>)ois.readObject();
                }catch(Exception e){}
                list.add(emp);
                try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(filename))){
                    oos.writeObject(list);
                }catch(IOException e){e.printStackTrace();}
            }else if(choice==2){
                try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(filename))){
                    List<Employee> list=(List<Employee>)ois.readObject();
                    for(Employee emp:list){
                        emp.display();
                    }
                }catch(Exception e){System.out.println("No records found");}
            }else if(choice==3){
                System.out.println("Exiting..."); break;
            }else{
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
class Employee implements Serializable{
    int id;
    String name;
    String designation;
    double salary;
    Employee(int id,String name,String designation,double salary){
        this.id=id; this.name=name; this.designation=designation; this.salary=salary;
    }
    void display(){
        System.out.println("ID: "+id+", Name: "+name+", Designation: "+designation+", Salary: "+salary);
    }
}