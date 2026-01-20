package model;

public class SubjectModel {
    private String maMon;
    private String tenMon;
    private int soTinChi;
    private int soTietLT; 
    private int soTietTH;
    private String maBoMon;

    public SubjectModel() {
    }

    public SubjectModel(String maMon, String tenMon, int soTinChi, int soTietLT, int soTietTH, String maBoMon) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.soTinChi = soTinChi;
        this.soTietLT = soTietLT;
        this.soTietTH = soTietTH;
        this.maBoMon = maBoMon;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public int getSoTietLT() {
        return soTietLT;
    }

    public void setSoTietLT(int soTietLT) {
        this.soTietLT = soTietLT;
    }

    public int getSoTietTH() {
        return soTietTH;
    }

    public void setSoTietTH(int soTietTH) {
        this.soTietTH = soTietTH;
    }
    
    public String getMaBoMon() { 
        return maBoMon; 
    }
    
    public void setMaBoMon(String maBoMon) { 
        this.maBoMon = maBoMon; 
    }  
}
