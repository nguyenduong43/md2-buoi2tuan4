package qlHocSinh;
import java.io.*;
import java.util.*;

public class TestStudent {
    public static void main(String[] args) throws IOException {

        List<Student> students = new ArrayList<>();
        students.add(new Student(1,"duong","nam dinh"));
        students.add(new Student(2,"son","ha nam"));
        students.add(new Student(3,"long","ha noi"));
       try{
           FileOutputStream fos=new FileOutputStream("student.txt");
           ObjectOutputStream oos=new ObjectOutputStream(fos);
           oos.writeObject(students);
           oos.close();
       }catch (IOException e)
           {
           e.printStackTrace();
           }
       try{
           FileInputStream fis=new FileInputStream("student.txt");
           ObjectInputStream ois=new ObjectInputStream(fis);
           List<Student> list = (List<Student>) ois.readObject();
           System.out.println(list);

           ois.close();

    } catch(IOException | ClassNotFoundException e)
    {
            e.printStackTrace();
    }


}}
