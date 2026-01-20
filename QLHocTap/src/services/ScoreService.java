package services;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

import utilities.DatabaseConnector;

public class ScoreService {

    public List<String> getHocKyDaHoc(String maSV) {
        List<String> hocKyList = new ArrayList<>();
        String procedureCall = "{call sp_GetHocKyDaHoc(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    hocKyList.add(rs.getString("hocky_nienhoc"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi lấy học kỳ: " + ex.getMessage());
        }
        return hocKyList;
    }

    public DefaultTableModel getBangDiemByHocKy(String maSV, String hocKy) {
        DefaultTableModel model = new DefaultTableModel();
        String procedureCall = "{call sp_GetBangDiemByHocKy(?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();
                for (int i = 1; i <= columnCount; i++) {
                    model.addColumn(metaData.getColumnName(i));
                }

                while (rs.next()) {
                    Object[] row = new Object[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        row[i - 1] = rs.getObject(i);
                    }
                    model.addRow(row);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy bảng điểm: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return model;
    }
    
    public DefaultTableModel getBangDiem_Editable(String maLopHP) {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2 || column == 3;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex >= 2) return Float.class;
                return String.class;
            }
        };

        String sql = "{call sp_GV_GetBangDiem_Editable(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maLopHP);
            try (ResultSet rs = cstmt.executeQuery()) {
                model.addColumn("Mã SV"); 
                model.addColumn("Họ tên");   
                model.addColumn("Điểm TX");    
                model.addColumn("Điểm CK");   
                model.addColumn("Tổng kết");   

                while (rs.next()) {
                    Object[] row = new Object[5];
                    
                    row[0] = rs.getString("masv");
                    row[1] = rs.getString("hoten");
                    
                    row[2] = rs.getObject("diemtx") != null ? rs.getFloat("diemtx") : 0f;
                    row[3] = rs.getObject("diemck") != null ? rs.getFloat("diemck") : 0f;
                    row[4] = rs.getObject("diemtongket") != null ? rs.getFloat("diemtongket") : 0f;
                    
                    model.addRow(row);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in getBangDiem_Editable: " + e.getMessage());
        }
        return model;
    }

    public void updateDiem(String maLopHP, String maSV, float diemTX, float diemCK) throws SQLException {
        String sql = "{call sp_GV_UpdateDiem(?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {
            
            cstmt.setString(1, maLopHP);
            cstmt.setString(2, maSV);
            cstmt.setFloat(3, diemTX);
            cstmt.setFloat(4, diemCK);
            
            cstmt.executeUpdate();
        }
    }
    
    public DefaultTableModel getKetQua(String maLopHP) {
        DefaultTableModel model = new DefaultTableModel();
        String sql = "{call sp_GV_GetKetQua(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maLopHP);

            try (ResultSet rs = cstmt.executeQuery()) {
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                for (int i = 1; i <= columnCount; i++) {
                    model.addColumn(metaData.getColumnName(i));
                }

                while (rs.next()) {
                    Object[] row = new Object[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        row[i - 1] = rs.getObject(i);
                    }
                    model.addRow(row);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error in getKetQua: " + ex.getMessage());
        }
        return model;
    }
}
