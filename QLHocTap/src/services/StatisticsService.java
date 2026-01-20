package services;

import java.sql.*;
import org.jfree.data.category.DefaultCategoryDataset;

import utilities.DatabaseConnector;

public class StatisticsService {
    public int tongSoSinhVien() {
        try (Connection conn = DatabaseConnector.getConnection()) {
            CallableStatement cs = conn.prepareCall("{call sp_TongSoSinhVien}");
            ResultSet rs = cs.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
        }
        return 0;
    }

    public int tongSoGiangVien() {
        try (Connection conn = DatabaseConnector.getConnection()) {
            CallableStatement cs = conn.prepareCall("{call sp_TongSoGiangVien}");
            ResultSet rs = cs.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
        }
        return 0;
    }

    public int tongSoMonHoc() {
        try (Connection conn = DatabaseConnector.getConnection()) {
            CallableStatement cs = conn.prepareCall("{call sp_TongSoMonHoc}");
            ResultSet rs = cs.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
        }
        return 0;
    }

    public int tongSoLopHoc() {
        try (Connection conn = DatabaseConnector.getConnection()) {
            CallableStatement cs = conn.prepareCall("{call sp_TongSoLopHoc}");
            ResultSet rs = cs.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
        }
        return 0;
    }
     public DefaultCategoryDataset thongKeTheoMonHoc() {
        return loadDatasetFromStored("sp_ThongKeTheoMonHoc");
    }

    public DefaultCategoryDataset thongKeTheoLopHoc() {
        return loadDatasetFromStored("sp_ThongKeTheoLopHoc");
    }

    private DefaultCategoryDataset loadDatasetFromStored(String storedName) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        String sql = "{call " + storedName + "}";
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cs = conn.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                String category = rs.getString(1);   
                double value = rs.getDouble(2);  
                dataset.addValue(value, "Điểm trung bình", category);
            }

        } catch (Exception e) {
        }

        return dataset;
    }
}
