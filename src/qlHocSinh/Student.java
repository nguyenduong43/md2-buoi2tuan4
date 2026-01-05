package qlHocSinh;
import java.util.*;
import java.io.*;
public class Student  implements Serializable {
    private int id;
    private String name;
    private String address;
   public Student(){}
    public Student(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public void writedata(String path,List<Student> students){
        try {
            FileOutputStream fos = new FileOutputStream(path);
            ObjectOutputStream oos=new ObjectOutputStream(fos);
            oos.writeObject(students);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public List<Student> readdata(String path){
       List<Student> students=new ArrayList<Student>();
       try{
           FileInputStream fis=new FileInputStream(path);
           ObjectInputStream ois=new ObjectInputStream(fis);
           students=(ArrayList<Student>)ois.readObject();
           ois.close();
       }catch(Exception e){
           e.printStackTrace();
       }
       return students;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
