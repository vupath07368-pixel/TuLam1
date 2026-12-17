package com.sof309.phan1;

public class PhiGuiXe {
    public int phiGui(double soGio){
        if(soGio <= 0 || soGio > 24){
            throw new IllegalArgumentException("So gio ko hop le");
        }
        if(soGio <=2){
            return 5000;
        }
        if(soGio <= 8){
            return 10000;
        }
        return 20000;
    }
}
