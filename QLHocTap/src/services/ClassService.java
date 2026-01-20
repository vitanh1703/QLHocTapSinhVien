package services;

import java.util.ArrayList;
import java.util.List;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import java.util.Map;
import java.util.HashMap;

import model.ClassModel;
import model.ComboBoxItem;
import utilities.DatabaseConnector;

public class ClassService {

    public List<ClassModel> getAllLop() {
        List<ClassModel> list = new ArrayList<>();
        String sql = "{call sp_AD_GetAllLop}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                ClassModel lop = new ClassModel();
                lop.setMaLop(rs.getString("malop"));
                lop.setTenLop(rs.getString("tenlop"));
                list.add(lop);
            }
        } catch (SQLException e) {
            System.out.println("Error in getAllLop: " + e.getMessage());
        }
        return list;
    }

    public DefaultComboBoxModel<ComboBoxItem> getHocKy(String maGV) {
        DefaultComboBoxModel<ComboBoxItem> model = new DefaultComboBoxModel<>();
        String sql = "{call sp_GV_GetHocKy(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    String hk = rs.getString("hocky_nienhoc");
                    model.addElement(new ComboBoxItem(hk, hk));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in getHocKy: " + e.getMessage());
        }
        return model;
    }

    public DefaultComboBoxModel<ComboBoxItem> getLopHocPhanByHocKy(String maGV, String hocKy) {
        DefaultComboBoxModel<ComboBoxItem> model = new DefaultComboBoxModel<>();
        String sql = "{call sp_GV_GetLopHocPhanByHocKy(?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);
            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("malophp");
                    String display = rs.getString("TenHienThi"); 
                    model.addElement(new ComboBoxItem(id, display));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in getLopHocPhanByHocKy: " + e.getMessage());
        }
        return model;
    }
    
    public DefaultTableModel getMonHocDaDay(String maGV, String hocKy) {
        DefaultTableModel model = new DefaultTableModel();
        String sql = "{call sp_GV_GetMonHocDaDay(?, ?)}";
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {
                model.addColumn("Mã Lớp HP");
                model.addColumn("Tên Môn Học");
                model.addColumn("Số TC");
                while (rs.next()) {
                    Object[] row = new Object[3];
                    row[0] = rs.getString("Mã Lớp HP");   
                    row[1] = rs.getString("Tên Môn Học"); 
                    row[2] = rs.getInt("Số TC");          
                    model.addRow(row);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in getMonHocDaDay: " + e.getMessage());
        }
        return model;
    }

    public Map<String, String> getMonHoc(String maGV, String hocKy) {
        Map<String, String> map = new HashMap<>();
        String sql = "{call sp_GV_GetMonHoc(?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    map.put(rs.getString("mamon"), rs.getString("tenmon"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in getMonHoc: " + e.getMessage());
        }
        return map;
    }

    public List<String> getLopHocPhan(String maGV, String hocKy, String maMonHoc) {
        List<String> list = new ArrayList<>();
        String sql = "{call sp_GV_GetLopHocPhan(?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);
            cstmt.setString(3, maMonHoc);

            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(rs.getString("malophp"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in getLopHocPhan: " + e.getMessage());
        }
        return list;
    }
    
    //Hao
    public List<ClassModel> getAll() {
        List<ClassModel> list = new ArrayList<>();
        String sql = "{CALL sp_GetAllLopHocPhan()}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql);
             ResultSet rs = cmd.executeQuery()) {

            while (rs.next()) {
                ClassModel lop = new ClassModel();
                lop.setMaLopHP(rs.getString("malophp"));
                lop.setMaMon(rs.getString("mamon"));
                lop.setMaGV(rs.getString("magv"));
                lop.setSoTinChi(rs.getInt("sotinchi"));
                lop.setHocKy_NienHoc(rs.getString("hocky_nienhoc"));

                list.add(lop);
            }

        } catch (Exception e) {
            System.out.println("Lỗi getAll: " + e.getMessage());
        }

        return list;
    }

    public boolean insert(ClassModel lop) {
        String sql = "{CALL sp_InsertLopHocPhan(?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, lop.getMaLopHP());
            cmd.setString(2, lop.getMaMon());
            cmd.setString(3, lop.getMaGV());
            cmd.setInt(4, lop.getSoTinChi());
            cmd.setString(5, lop.getHocKy_NienHoc());

            return cmd.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Lỗi insert: " + e.getMessage());
            return false;
        }
    }

    public boolean update(ClassModel lop) {
        String sql = "{CALL sp_UpdateLopHocPhan(?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, lop.getMaLopHP());
            cmd.setString(2, lop.getMaMon());
            cmd.setString(3, lop.getMaGV());
            cmd.setInt(4, lop.getSoTinChi());
            cmd.setString(5, lop.getHocKy_NienHoc());

            return cmd.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Lỗi update: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(String maLopHP) {
        String sql = "{CALL sp_DeleteLopHocPhan(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, maLopHP);
            return cmd.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Lỗi delete: " + e.getMessage());
            return false;
        }
    }

    public List<ClassModel> search(String keyword) {
        List<ClassModel> list = new ArrayList<>();
        String sql = "{CALL sp_SearchLopHocPhan(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, keyword);
            ResultSet rs = cmd.executeQuery();

            while (rs.next()) {
                ClassModel lop = new ClassModel();
                lop.setMaLopHP(rs.getString("malophp"));
                lop.setMaMon(rs.getString("mamon"));
                lop.setMaGV(rs.getString("magv"));
                lop.setSoTinChi(rs.getInt("sotinchi"));
                lop.setHocKy_NienHoc(rs.getString("hocky_nienhoc"));

                list.add(lop);
            }

        } catch (Exception e) {
            System.out.println("Lỗi search: " + e.getMessage());
        }

        return list;
    }
}