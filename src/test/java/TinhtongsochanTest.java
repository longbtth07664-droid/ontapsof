import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhtongsochanTest {
    Tinhtongsochan tt = new Tinhtongsochan();
    @BeforeEach
    public void setup(){
        tt= new Tinhtongsochan();
    }
    @Test
    public void HL_bien1(){
        int thucte= tt.tinhtongsole(1,3);
        int mongmuon = 4;
        assertEquals(mongmuon,thucte);
    }
    @Test
    public void HL_bien500(){
        int thucte= tt.tinhtongsole(500,500);
        int mongmuon= 0;
        assertEquals(mongmuon,thucte);
    }
    @Test
    public void KHL_bieno(){
        assertThrows(IllegalArgumentException.class,()->tt.tinhtongsole(0,1));
    }
    @Test
    public void KHL_bien501(){
        assertThrows(IllegalArgumentException.class,() -> tt.tinhtongsole(501,1));
    }
    @Test
    public void HL_bien2(){
       assertEquals(tt.tinhtongsole(2,4),3);
    }

}