import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
    int empId;
    String name;
    transient double salary;//not included in serialization 
    public Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }
    public Employee() { }
    public String toString(){
        return "Emp-Id: "+empId+"\nEmp-name: "+name+"\nEmp-Salary: "+salary;
    }
}

public class SerializationDemo {
    public static void main(String[] args) throws Exception{
        //Serialization
        FileOutputStream fos = new FileOutputStream("emp.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        Employee emp = new Employee(101, "Dhiraj", 22000);
        oos.writeObject(emp);
        oos.close();
        fos.close();

        //Deserialization
        FileInputStream fis = new FileInputStream("emp.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Employee employee = (Employee) ois.readObject();
        System.out.println(employee);
        ois.close();
        fis.close();
    }
}
