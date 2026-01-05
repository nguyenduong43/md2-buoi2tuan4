package qlsp;
import java.io.*;
import java.util.*;
public class qlSanPham implements Serializable  {
    private int ma;
    private String name;
    private Double gia;
    private String hang;
    private String mota;

    public qlSanPham(int ma, String name, Double gia, String hang, String mota) {
        this.ma = ma;
        this.name = name;
        this.gia = gia;
        this.hang = hang;
        this.mota = mota;
    }

    public int getMa() {
        return ma;
    }

    static qlSanPham timkiem(List<qlSanPham> ql, int ma)
    {
        for (qlSanPham q:ql)
        {
            if (q.getMa()==ma)
            {
                return q;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "qlSanPham{" +
                "ma=" + ma +
                ", name='" + name + '\'' +
                ", gia=" + gia +
                ", hang='" + hang + '\'' +
                ", mota='" + mota + '\'' +
                '}';
    }
}
