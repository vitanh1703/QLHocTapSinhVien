package services;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import utilities.DatabaseConnector; 
import model.SubjectModel;

public class SubjectService {

    public List<SubjectModel> getMonHocByMaSVAndHocKy(String maSV, String hocKy) {
        List<SubjectModel> monHocList = new ArrayList<>(); 
        String procedureCall = "{call sp_GetMonHocByMaSVAndHocKy(?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection(); CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {

                while (rs.next()) {
                    SubjectModel mon = new SubjectModel();
                    mon.setTenMon(rs.getString("tenmon"));
                    mon.setSoTinChi(rs.getInt("sotinchi"));
                    monHocList.add(mon); 
                }
            }

        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy môn học: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return monHocList; 
    }

    public List<SubjectModel> getChuongTrinhKhungBySV(String maSV) {
        List<SubjectModel> monHocList = new ArrayList<>();
        String procedureCall = "{call sp_GetChuongTrinhKhungBySV(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet reader = cstmt.executeQuery()) {

                while (reader.next()) {
                    SubjectModel monHoc = new SubjectModel();
                    monHoc.setMaMon(reader.getString("mamon"));
                    monHoc.setTenMon(reader.getString("tenmon"));
                    monHoc.setSoTinChi(reader.getInt("sotinchi"));
                    monHoc.setSoTietLT(reader.getInt("sotiet_lt"));
                    monHoc.setSoTietTH(reader.getInt("sotiet_th"));
                    
                    monHocList.add(monHoc);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy chương trình khung: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return monHocList;
    }

    public int getTongTinChiChuongTrinhKhungBySV(String maSV) {
        String procedureCall = "{call sp_GetTongTinChiChuongTrinhKhungBySV(?)}";
        
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1); 
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy tổng tín chỉ: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return 0;
    }

    public int getSoTinChiDaDat(String maSV) {
        String procedureCall = "{call sp_GetSoTinChiDaDat(?)}";
        
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1); 
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy tín chỉ đã đạt: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return 0;
    }
    
    //Hao
    public List<SubjectModel> getAll() {
        List<SubjectModel> list = new ArrayList<>();

        String sql = "{CALL sp_GetAllMonHoc()}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql);
             ResultSet rs = cmd.executeQuery()) {

            while (rs.next()) {

                SubjectModel m = new SubjectModel(
                    rs.getString("mamon"),
                    rs.getString("tenmon"),
                    rs.getInt("sotinchi"),
                    rs.getInt("sotiet_lt"),
                    rs.getInt("sotiet_th"),                
                    rs.getString("mabomon")
                );

                list.add(m);
            }

        } catch (Exception e) {
            System.out.println("Lỗi GetAll: " + e.getMessage());
        }

        return list;
    }

    public boolean insert(SubjectModel mh) {
        String sql = "{CALL sp_InsertMonHoc(?, ?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, mh.getMaMon());
            cmd.setString(2, mh.getTenMon());
            cmd.setInt(3, mh.getSoTinChi());
            cmd.setInt(4, mh.getSoTietLT());
            cmd.setInt(5, mh.getSoTietTH());
            cmd.setString(6, mh.getMaBoMon());

            return cmd.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Lỗi Insert: " + e.getMessage());
            return false;
        }
    }

    public boolean update(SubjectModel mh) {
        String sql = "{CALL sp_UpdateMonHoc(?, ?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, mh.getMaMon());
            cmd.setString(2, mh.getTenMon());
            cmd.setInt(3, mh.getSoTinChi());
            cmd.setInt(4, mh.getSoTietLT());
            cmd.setInt(5, mh.getSoTietTH());
            cmd.setString(6, mh.getMaBoMon());

            return cmd.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Lỗi Update: " + e.getMessage());
            return false;
        }
    }


    public boolean delete(String maMon) {
        String sql = "{CALL sp_DeleteMonHoc(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, maMon);

            return cmd.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Lỗi Delete: " + e.getMessage());
            return false;
        }
    }

    public List<SubjectModel> search(String keyword) {
        List<SubjectModel> list = new ArrayList<>();

        String sql = "{CALL sp_SearchMonHoc(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cmd = conn.prepareCall(sql)) {

            cmd.setString(1, keyword);

            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {

               SubjectModel m = new SubjectModel(
                    rs.getString("mamon"),
                    rs.getString("tenmon"),
                    rs.getInt("sotinchi"),
                    rs.getInt("sotiet_lt"),
                    rs.getInt("sotiet_th"),            
                    rs.getString("mabomon")
                );

                list.add(m);
            }

        } catch (Exception e) {
            System.out.println("Lỗi Search: " + e.getMessage());
        }

        return list;
    }
}
