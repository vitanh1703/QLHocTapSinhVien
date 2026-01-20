package model;

import java.util.Date;

public class TeacherModel {
    private String maGV;
    private String hoTen;
    private String gioiTinh;
    private Date ngaySinh;
    private String email;
    private String soDienThoai;
    private String maBoMon;
    private String tenBoMon; 
    private String anhDaiDien; 

    public TeacherModel() {
    }

    public String getMaGV() { 
        return maGV; 
    }
    
    public void setMaGV(String maGV) { 
        this.maGV = maGV; 
    }

    public String getHoTen() { 
        return hoTen; 
    }
    
    public void setHoTen(String hoTen) { 
        this.hoTen = hoTen; 
    }

    public String getGioiTinh() { 
        return gioiTinh; 
    }
    
    public void setGioiTinh(String gioiTinh) { 
        this.gioiTinh = gioiTinh; 
    }

    public Date getNgaySinh() { 
        return ngaySinh; 
    }
    
    public void setNgaySinh(Date ngaySinh) { 
        this.ngaySinh = ngaySinh; 
    }

    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getSoDienThoai() { 
        return soDienThoai; 
    }
    
    public void setSoDienThoai(String soDienThoai) { 
        this.soDienThoai = soDienThoai; 
    }

    public String getMaBoMon() { 
        return maBoMon; 
    }
    
    public void setMaBoMon(String maBoMon) { 
        this.maBoMon = maBoMon; 
    }
    
    public String getTenBoMon() { 
        return tenBoMon; 
    }
    
    public void setTenBoMon(String tenBoMon) { 
        this.tenBoMon = tenBoMon; 
    }

    public String getAnhDaiDien() { 
        return anhDaiDien; 
    }
    
    public void setAnhDaiDien(String anhDaiDien) { 
        this.anhDaiDien = anhDaiDien; 
    }
}