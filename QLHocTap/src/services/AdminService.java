package services;

import model.DashboardStatsModel;
import utilities.DatabaseConnector;

import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.Vector;

public class AdminService {

    public DashboardStatsModel getDashboardStats() {
        DashboardStatsModel stats = new DashboardStatsModel();
        String sql = "{call sp_AD_GetDashboardStats}"; 

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            if (rs.next()) {
                stats.setTotalStudents(rs.getInt("TotalStudents"));
                stats.setTotalTeachers(rs.getInt("TotalTeachers"));
                stats.setTotalCourseSections(rs.getInt("TotalCourseSections"));
                stats.setCurrentSemester(rs.getString("CurrentSemester"));
            }

        } catch (SQLException e) {
            System.out.println("Error in getDashboardStats: " + e.getMessage());
        }
        return stats;
    }

    public DefaultTableModel getAcademicWarnings() {
        DefaultTableModel model = new DefaultTableModel();
        String sql = "{call sp_AD_GetAcademicWarnings}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            Vector<String> columnNames = new Vector<>();

            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }
            model.setColumnIdentifiers(columnNames);

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                model.addRow(row);
            }

        } catch (SQLException e) {
            System.out.println("Error in getAcademicWarnings: " + e.getMessage());
        }
        return model;
    }
}
