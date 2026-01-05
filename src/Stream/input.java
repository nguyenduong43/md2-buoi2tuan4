package Stream;
import java.io.*;
public class input {
    public static void main(String[] args) {
        try{
            FileInputStream fis=new FileInputStream("product.txt");
            ObjectInputStream ois=new ObjectInputStream(fis);
            Product p=(Product)ois.readObject();
            System.out.println(p);
            ois.close();
    }catch(Exception e){
        System.out.println("file rong");}
    }
}
