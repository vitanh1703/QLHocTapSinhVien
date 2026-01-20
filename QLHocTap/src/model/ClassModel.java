package model;

public class ClassModel {
    private String maLop;
    private String tenLop;

    public ClassModel() {}

    public ClassModel(String maLop, String tenLop) {
        this.maLop = maLop;
        this.tenLop = tenLop;
    }

    public String getMaLop() { 
        return maLop; 
    }
    
    public void setMaLop(String maLop) { 
        this.maLop = maLop; 
    }
    
    public String getTenLop() { 
        return tenLop; 
    }
    
    public void setTenLop(String tenLop) { 
        this.tenLop = tenLop; 
    }
    
    @Override
    public String toString() {
        return tenLop;
    }
    
    private String maLopHP;
    private String maMon;
    private String maGV;
    private int soTinChi;
    private String hocKy_NienHoc;

    public ClassModel(String maLopHP, String maMon, String maGV, int soTinChi, String hocKy_NienHoc) {
        this.maLopHP = maLopHP;
        this.maMon = maMon;
        this.maGV = maGV;
        this.soTinChi = soTinChi;
        this.hocKy_NienHoc = hocKy_NienHoc;
    }

    public String getMaLopHP() {
        return maLopHP;
    }

    public void setMaLopHP(String maLopHP) {
        this.maLopHP = maLopHP;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public String getHocKy_NienHoc() {
        return hocKy_NienHoc;
    }

    public void setHocKy_NienHoc(String hocKy_NienHoc) {
        this.hocKy_NienHoc = hocKy_NienHoc;
    }
}