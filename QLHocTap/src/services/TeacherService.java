package services;

import model.TeacherModel;
import model.BoMonModel;
import utilities.DatabaseConnector;
import utilities.HashPass; 

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class TeacherService {

    public TeacherModel getTeacherDetails(String maGV) {
        TeacherModel gv = null;
        String sql = "{call sp_AD_GetGiangVienDetails(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    gv = new TeacherModel();
                    gv.setMaGV(rs.getString("magv"));
                    gv.setHoTen(rs.getString("hotengv"));
                    gv.setGioiTinh(rs.getString("gioitinh"));
                    gv.setNgaySinh(rs.getDate("ngaysinh"));
                    gv.setEmail(rs.getString("email"));
                    gv.setSoDienThoai(rs.getString("sdt"));
                    gv.setMaBoMon(rs.getString("mabomon"));
                }
            }
        } catch (SQLException ex) {
        }
        return gv;
    }

    public void insertTeacher(TeacherModel gv) {
        String defaultPass = HashPass.hashPassword("123456"); 
        String sql = "{call sp_AD_InsertTeacher(?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, gv.getHoTen());
            cstmt.setString(2, gv.getGioiTinh());
            cstmt.setDate(3, new java.sql.Date(gv.getNgaySinh().getTime()));
            cstmt.setString(4, gv.getEmail());
            cstmt.setString(5, gv.getSoDienThoai());
            cstmt.setString(6, gv.getMaBoMon());
            cstmt.setString(7, defaultPass); 

            cstmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Lỗi thêm GV: " + ex.getMessage());
        }
    }

    public void updateTeacher(TeacherModel gv) {
        String sql = "{call sp_UpdateGiangVien(?, ?, ?, ?, ?, ?, ?, ?)}"; 

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, gv.getMaGV());
            cstmt.setString(2, gv.getHoTen());
            cstmt.setString(3, gv.getGioiTinh());
            cstmt.setDate(4, new java.sql.Date(gv.getNgaySinh().getTime()));
            cstmt.setString(5, gv.getEmail());
            cstmt.setString(6, gv.getSoDienThoai());
            if (gv.getAnhDaiDien() == null || gv.getAnhDaiDien().isEmpty()) {
                 cstmt.setNull(7, java.sql.Types.NVARCHAR);
            } else {
                 cstmt.setString(7, gv.getAnhDaiDien());
            }
            
            cstmt.setString(8, gv.getMaBoMon());

            cstmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Lỗi cập nhật GV: " + ex.getMessage());
        }
    }

    public List<TeacherModel> getAllTeachers() {
        List<TeacherModel> list = new ArrayList<>();
        String sql = "{call sp_AD_GetAllTeachers}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                TeacherModel gv = new TeacherModel();
                gv.setMaGV(rs.getString("Mã GV"));
                gv.setHoTen(rs.getString("Họ tên"));
                gv.setGioiTinh(rs.getString("Giới tính"));
                gv.setTenBoMon(rs.getString("Bộ môn")); 
                gv.setEmail(rs.getString("Email"));
                gv.setSoDienThoai(rs.getString("Điện thoại"));
                list.add(gv);
            }
        } catch (SQLException ex) {
        }
        return list;
    }

    public void deleteTeacher(String maGV) {
        String sql = "{call sp_AD_DeleteTeacher(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }
    
    public List<BoMonModel> getAllBoMon() {
        List<BoMonModel> list = new ArrayList<>();
        String sql = "{call sp_GetAllBoMon}"; 

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                BoMonModel bm = new BoMonModel();
                bm.setMaBoMon(rs.getString("mabomon"));
                bm.setTenBoMon(rs.getString("tenbomon"));
                list.add(bm);
            }
        } catch (SQLException ex) {
        }
        return list;
    }
    public Map<String, Integer> getThongKeXepLoai(String maGV) {
        Map<String, Integer> data = new HashMap<>();
        String sql = "{call sp_GetThongKeXepLoai(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);

            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    String xepLoai = rs.getString("XepLoai");
                    int soLuong = rs.getInt("SoLuong");
                    data.put(xepLoai, soLuong);
                }
            }
        } catch (SQLException ex) {
        }
        return data;
    }
    public TeacherModel getGiangVienInfo(String maGV) {
        TeacherModel gv = null;
        String sql = "{call sp_GetGiangVienInfo(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    gv = new TeacherModel();
                    gv.setMaGV(rs.getString("magv"));
                    gv.setHoTen(rs.getString("hotengv"));
                    gv.setNgaySinh(rs.getDate("ngaysinh"));
                    gv.setGioiTinh(rs.getString("gioitinh"));
                    gv.setEmail(rs.getString("email"));
                    gv.setSoDienThoai(rs.getString("sdt"));
                    gv.setAnhDaiDien(rs.getString("anhdaidien")); 
                    gv.setTenBoMon(rs.getString("tenbomon"));
                }
            }
        } catch (SQLException e) {
        }
        return gv;
    }
}