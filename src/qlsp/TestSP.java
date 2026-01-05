package qlsp;
import qlHocSinh.Student;

import java.io.*;

import java.util.*;

public class TestSP {
    public static void main(String[] args) throws IOException{
        List<qlSanPham> ql = new ArrayList<>();
        ql.add(new qlSanPham(1, "xe may", 10000.0, "toyota", "xe xang"));
        ql.add(new qlSanPham(2, "oto", 100000.0, "vin", "xe dien"));
        ql.add(new qlSanPham(3, "may bay", 3000000.0, "nha lam", "xe dau"));
        try{
           FileOutputStream fos = new FileOutputStream("QLSP.txt");
           ObjectOutputStream oos = new ObjectOutputStream(fos);
           oos.writeObject(ql);
           oos.close();
        }catch(Exception e){
            e.printStackTrace();
        }
        try{
           FileInputStream fos = new FileInputStream("QLSP.txt");
           ObjectInputStream ois = new ObjectInputStream(fos);
            List<qlSanPham> list = (List<qlSanPham>) ois.readObject();
            System.out.println(list);
           ois.close();

        }
        catch(Exception e){
            e.printStackTrace();
        }
        System.out.println(qlSanPham.timkiem(ql,2).toString());
    }
}
