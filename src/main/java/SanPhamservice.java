import java.util.ArrayList;
import java.util.List;

public class SanPhamservice {
    List<SanPham> dssp = new ArrayList<>();
    public void Validate (SanPham sp){
        if(sp==null){
            throw new IllegalArgumentException("sanpham khong duoc de trong");

        }if(sp.getMa()==null||sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("ma san pham trong");

        }if(sp.getTen()==null||sp.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("ten trong");

        }if(sp.getDanhmuc()==null||sp.getDanhmuc().trim().isEmpty()){
            throw new IllegalArgumentException("danh muc trong");
        }if(sp.getSoluong()<1||sp.getSoluong()>200){
            throw new IllegalArgumentException("so luong chi trong khoang 1 den 200");
        }

    }
    public boolean themsanpham(SanPham sp){
        Validate(sp);
        for(SanPham ex: dssp){
            if(ex.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("ma ton tai");
            }
        }
        dssp.add(sp);
        return true;
    }
}
