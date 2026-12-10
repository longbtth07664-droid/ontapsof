import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamserviceTest {
    SanPhamservice sevice = new SanPhamservice();
    @BeforeEach
    public void setup(){
        sevice= new SanPhamservice();

    }
    @Test
    public void HL_bien1(){
        SanPham sp = new SanPham("sp01","laptop",2026,100,1,"dien tu");
        assertTrue(sevice.themsanpham(sp));
    }
    @Test
    public void HL_bien200(){
        SanPham sp = new SanPham("sp01","laptop",2026,100,1,"dien tu");
        assertTrue(sevice.themsanpham(sp));
    }
    @Test
    public void KHL_bien0(){
        SanPham sp = new SanPham("sp01","laptop",2026,100,1,"dien tu");
        assertThrows(IllegalArgumentException.class,() -> sevice.themsanpham(sp));
    }
    @Test
    public void KHL_bien201(){
        SanPham sp = new SanPham("sp01","laptop",2026,100,1,"dien tu");
        assertThrows(IllegalArgumentException.class,() -> sevice.themsanpham(sp));
    }
    @Test
    public void HL_bien2(){
        SanPham sp = new SanPham("sp01","laptop",2026,100,1,"dien tu");
        assertThrows(IllegalArgumentException.class,() -> sevice.themsanpham(sp));
    }
    @Test
    public void VALIDATE_matontai(){
        sevice.themsanpham(  new SanPham("sp01","laptop",2026,100,1,"dien tu"));
        SanPham sp = new SanPham("sp01","laptop",2026,100,1,"dien tu");
        assertThrows(IllegalArgumentException.class,() -> sevice.themsanpham(sp));
    }



}