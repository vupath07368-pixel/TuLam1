package com.sof309.phan1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PhiGuiXeTest {
    private PhiGuiXe phiGuiXe;
    @BeforeEach
    void setPhiGuiXe(){
        phiGuiXe = new PhiGuiXe();
    }
    @Test
    void test_NgoaiBienDuoiDoan1 () {
        assertThrows(IllegalArgumentException.class, () -> phiGuiXe.phiGui(0));
    }
    @Test
    void test_BienTrenDoan1 () {
        assertEquals(5000, phiGuiXe.phiGui(2));
    }
    @Test
    void test_BienDuoiDoan2 () {
        assertEquals(10000, phiGuiXe.phiGui(2.1));
    }
    @Test
    void test_BienTrenDoan2 () {
        assertEquals(10000, phiGuiXe.phiGui(8));
    }
    @Test
    void test_BienDuoiDoan3 () {
        assertEquals(20000, phiGuiXe.phiGui(8.1));
    }
    @Test
    void test_BienTrenDoan3 () {
        assertEquals(20000, phiGuiXe.phiGui(24));
    }
    @Test
    void test_NgoaiBienTrenDoan3 () {
        assertThrows(IllegalArgumentException.class, () -> phiGuiXe.phiGui(24.1));
    }
}