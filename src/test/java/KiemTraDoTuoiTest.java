import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraDoTuoiTest {
    private KiemTraDoTuoi kiemTraDoTuoi;
    @BeforeEach
    void setUp(){
        kiemTraDoTuoi = new KiemTraDoTuoi();
    }
    //ap dun ky thuat bien HL: 18, 19, 59, 60 - KHL: 17, 61
    @Test
    public void HL_bien18(){
        assertTrue(kiemTraDoTuoi.kiemTratuoi(18));
    }
    @Test
    public void HL_bien19(){
        assertTrue(kiemTraDoTuoi.kiemTratuoi(19));
    }
    @Test
    public void HL_bien59(){
        assertTrue(kiemTraDoTuoi.kiemTratuoi(59));
    }
    @Test
    public void HL_bien60(){
        assertTrue(kiemTraDoTuoi.kiemTratuoi(60));
    }
    @Test
    public void KHL_bien17(){
        assertThrows(IllegalArgumentException.class, ()-> {kiemTraDoTuoi.kiemTratuoi(17);});
    }
}