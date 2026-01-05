import java.util.*;
import java.io.*;
public class Copy {
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        System.out.println("duong link lay du lieu la");
        String link=sc.nextLine();
        System.out.println("duong link cop du lieu la");
        String link2=sc.nextLine();
         FileOutputStream fos = new FileOutputStream(link2);
            //OutputStream oos = new FileOutputStream(link);
            ObjectOutputStream oos2 = new ObjectOutputStream(fos);
            InputStream is = new FileInputStream(link);

            byte[] buffer=new byte[1024];
            int line;

            while((line=is.read(buffer))!=-1){
                oos2.write(buffer,0,line);
            }
            is.close();
            oos2.close();
           // oos.close();
    }
}
