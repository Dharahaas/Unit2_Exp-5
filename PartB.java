package Unit2exp5;
import java.io.*;
public class PartB{
    public static void main(String[] args){
        Students stl=new Students(1,"John");
        String filename="student.ser";
        try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(filename))){
            oos.writeObject(stl);
            System.out.println("Student object serialized successfully");
        }catch(IOException e){
            e.printStackTrace();
        }
        try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(filename))){
            Students deserializedStudent=(Students) ois.readObject();
            deserializedStudent.display(); 
        } catch(IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }
}
class Students implements Serializable{
    int id;
    String name;
    Students(int id,String name){
        this.id=id;
        this.name=name;
    }
    void display(){
        System.out.println("Id: "+id+", Name: "+name);
    }
}
