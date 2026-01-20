package model;

public class BoMonModel {
    private String maBoMon;
    private String tenBoMon;

    public BoMonModel() {}

    public BoMonModel(String maBoMon, String tenBoMon) {
        this.maBoMon = maBoMon;
        this.tenBoMon = tenBoMon;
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

    @Override
    public String toString() {
        return tenBoMon; 
    }
}