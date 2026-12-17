package com.sof309.phan2;

import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    private final List<NhanVien> danhSach = new ArrayList<>();

    public void kiemTra(NhanVien x){
        if(x == null){
            throw new IllegalArgumentException("Doi tuong nay ko dc de trong");
        }
        if(laChuoiRong(x.getMaNV())|| laChuoiRong(x.getHoTen())|| laChuoiRong(x.getPhongBan())){
            throw new IllegalArgumentException("Ko dc de trong");
        }
        if(x.getTuoi() < 18 || x.getTuoi() > 60){
            throw new IllegalArgumentException("Tuoi ko hop le");
        }
    }

    public void them(NhanVien x){
        kiemTra(x);
        if(timTheoMa(x.getMaNV()) != null){
            throw new IllegalArgumentException("Ma da ton tai");
        }
        danhSach.add(x);
    }
    public void sua(NhanVien x){
        kiemTra(x);
        NhanVien cu = timTheoMa(x.getMaNV());
        if(cu == null){
            throw new IllegalArgumentException("Ma chua ton tai");
        }
        cu.setHoTen(x.getHoTen());
        cu.setTuoi(x.getTuoi());
        cu.setLuong(x.getLuong());
        cu.setPhongBan(x.getPhongBan());
    }
    public NhanVien timTheoMa(String ma){
        for(NhanVien x: danhSach){
            if(x.getMaNV().equals(ma)){
                return x;
            }
        }
        return null;
    }
    private boolean laChuoiRong (String s){
        return s == null || s.trim().isEmpty();
    }
}
