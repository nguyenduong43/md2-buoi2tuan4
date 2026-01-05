package Stream;
import java.io.*;

public class output {
    public static void main(String[] args) {
        try{
            FileOutputStream file = new FileOutputStream("product.txt");
            ObjectOutputStream oos=new ObjectOutputStream(file);
            Product pr=new Product(1,"duong",2800000,"aaaaaa");
            oos.writeObject(pr);
            oos.flush();
            oos.close();
    }catch(Exception e){
        e.printStackTrace();}
    }

}
