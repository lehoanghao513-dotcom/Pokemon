import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PokemonTest {
    private Pokemon eevee;

    @BeforeEach
    void setUp() {
        eevee = new Pokemon("Eevee", 10, 100, 20);
    }

    @Test
    @DisplayName("Constructor chi co ten dung chi so mac dinh")
    void constructorNapChong() {
        Pokemon p = new Pokemon("Meowth");
        assertEquals("Meowth", p.getTen());
        assertEquals(5, p.getCapDo());
        assertEquals(100, p.getMau());
        assertEquals(20, p.getSucTanCong());
    }

    @Test
    @DisplayName("tangCap() tang 1 cap, tangCap(3) tang 3 cap")
    void tangCapNapChong() {
        assertTrue(eevee.tangCap());
        assertEquals(11, eevee.getCapDo());
        assertTrue(eevee.tangCap(3));
        assertEquals(14, eevee.getCapDo());
        assertEquals(120, eevee.getMauToiDa());
    }

    @Test
    @DisplayName("tangCap: dung cap 100 duoc, vuot 100 hoac <= 0 bi tu choi")
    void tangCapBien() {
        assertFalse(eevee.tangCap(0));
        assertFalse(eevee.tangCap(91));
        assertEquals(10, eevee.getCapDo());
        assertTrue(eevee.tangCap(90));
        assertFalse(eevee.tangCap());
    }

    @Test
    @DisplayName("hoiMau(30) hoi mot phan, hoiMau() hoi day")
    void hoiMauNapChong() {
        eevee.nhanSatThuong(80);
        assertTrue(eevee.hoiMau(30));
        assertEquals(50, eevee.getMau());
        assertFalse(eevee.hoiMau(-5));
        eevee.hoiMau();
        assertEquals(100, eevee.getMau());
    }

    @Test
    @DisplayName("tanCong 1 lan va nhieu lan, mau khong am")
    void tanCongNapChong() {
        Pokemon biTanCong = new Pokemon("Meowth");
        assertEquals(30, eevee.tanCong(biTanCong));
        assertEquals(60, eevee.tanCong(biTanCong, 2));
        assertEquals(10, eevee.tanCong(biTanCong));
        assertTrue(biTanCong.daKietSuc());
        assertEquals(0, biTanCong.tanCong(eevee));
    }

    @Test
    @DisplayName("toString ghi de cua Object")
    void toStringGhiDe() {
        assertEquals("Eevee [Thường] Lv.10 HP 100/100", eevee.toString());
    }
}