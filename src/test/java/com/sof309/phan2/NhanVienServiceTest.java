package com.sof309.phan2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class NhanVienServiceTest {
    private NhanVienService nhanVienService;
    @BeforeEach
    void setNhanVienService(){
        nhanVienService = new NhanVienService();
        nhanVienService.them(new NhanVien("A01", "Phan Anh Vu", 18, 10000000, "IT"));
    }
    @Test
    void them_NgoaiBienDuoi(){
        NhanVien x = new NhanVien("A02", "Phan Anh Vu", 17, 10000000, "IT");
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.them(x));
    }
    @Test
    void them_BienDuoi(){
        NhanVien x = new NhanVien("A02", "Phan Anh Vu", 18, 10000000, "IT");
        nhanVienService.them(x);
        assertEquals(18, nhanVienService.timTheoMa("A02").getTuoi());
    }
    @Test
    void them_KhoangGiua(){
        NhanVien x = new NhanVien("A02", "Phan Anh Vu", 30, 10000000, "IT");
        nhanVienService.them(x);
        assertEquals(30, nhanVienService.timTheoMa("A02").getTuoi());
    }
    @Test
    void them_BienTren(){
        NhanVien x = new NhanVien("A02", "Phan Anh Vu", 60, 10000000, "IT");
        nhanVienService.them(x);
        assertEquals(60, nhanVienService.timTheoMa("A02").getTuoi());
    }
    @Test
    void them_NgoaiBienTren(){
        NhanVien x = new NhanVien("A02", "Phan Anh Vu", 61, 10000000, "IT");
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.them(x));
    }
    @Test
    void them_BoTrongMa(){
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.them(new NhanVien("", "Phan Anh Vu", 18, 10000000, "IT")));
    }
    @Test
    void them_BoTrongTen(){
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.them(new NhanVien("A02", "", 18, 10000000, "IT")));
    }
    @Test
    void them_BoTrongPhongBan(){
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.them(new NhanVien("A02", "Phan Anh Vu", 18, 10000000, "")));
    }
}