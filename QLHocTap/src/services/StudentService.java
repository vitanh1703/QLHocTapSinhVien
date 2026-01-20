package services;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

import utilities.DatabaseConnector; 
import utilities.HashPass;
import model.StudentModel;

public class StudentService {

    public StudentModel getSinhVienByMaSV(String maSV) {
        StudentModel sv = null;
        String procedureCall = "{call sp_GetSinhVienByMaSV(?)}";

        try (Connection conn = DatabaseConnector.getConnection(); 
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV); 

            try (ResultSet reader = cstmt.executeQuery()) { 
                
                if (reader.next()) { 
                    sv = new StudentModel();

                    sv.setMaSV(reader.getString("masv"));
                    sv.setHoTen(reader.getString("hoten"));
                    sv.setNgaySinh(reader.getDate("ngaysinh")); 
                    sv.setGioiTinh(reader.getString("gioitinh"));
                    sv.setKhoa(reader.getString("tenkhoa"));
                    sv.setLopHoc(reader.getString("tenlop"));
                    sv.setMaLop(reader.getString("malop"));
                    sv.setChuyenNganh(reader.getString("tenchuyennganh"));
                    sv.setBacDaoTao(reader.getString("bacdaotao"));
                    sv.setEmail(reader.getString("email"));
                    sv.setDienThoai(reader.getString("dienthoai"));
                    sv.setDiemTB(reader.getDouble("DiemTB"));
                    sv.setAnhDaiDien(reader.getString("anhdaidien"));
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy thông tin sinh viên: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return sv;
    }

    public boolean updateStudent(StudentModel sv) {
        String procedureCall = "{call dbo.sp_UpdateSinhVien(?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection(); CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, sv.getMaSV());
            cstmt.setString(2, sv.getHoTen());
            cstmt.setDate(3, new java.sql.Date(sv.getNgaySinh().getTime()));
            cstmt.setString(4, sv.getGioiTinh());
            cstmt.setString(5, sv.getDienThoai());
            cstmt.setString(6, sv.getEmail());
            cstmt.setString(7, sv.getBacDaoTao());
            if (sv.getAnhDaiDien() == null || sv.getAnhDaiDien().isEmpty()) {
                cstmt.setNull(8, Types.NVARCHAR);
            } else {
                cstmt.setString(8, sv.getAnhDaiDien());
            }
            cstmt.setString(9, sv.getMaLop()); 

            int rowsAffected = cstmt.executeUpdate(); 
            return rowsAffected > 0;

        } catch (SQLException ex) {
            System.err.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL khi cập nhật: " + ex.getMessage(), ex);
        }
    }
    
    public StudentModel getStudentDetails(String maSV) {
        StudentModel sv = null;
        String sql = "{call sp_AD_GetStudentDetails(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maSV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    sv = new StudentModel();
                    sv.setMaSV(rs.getString("masv"));
                    sv.setHoTen(rs.getString("hoten"));
                    sv.setNgaySinh(rs.getDate("ngaysinh"));
                    sv.setGioiTinh(rs.getString("gioitinh"));
                    sv.setDienThoai(rs.getString("dienthoai"));
                    sv.setEmail(rs.getString("email"));
                    sv.setMaLop(rs.getString("malop"));
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi lấy chi tiết sinh viên: " + ex.getMessage());
        }
        return sv;
    }

    public List<StudentModel> getAllStudents() {
        List<StudentModel> list = new ArrayList<>();
        String sql = "{call sp_AD_GetAllStudents}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                StudentModel sv = new StudentModel();
                sv.setMaSV(rs.getString("masv"));
                sv.setHoTen(rs.getString("hoten"));
                sv.setNgaySinh(rs.getDate("ngaysinh"));
                sv.setGioiTinh(rs.getString("gioitinh"));
                sv.setDienThoai(rs.getString("dienthoai"));
                sv.setEmail(rs.getString("email"));
                sv.setMaLop(rs.getString("malop")); 
                list.add(sv);
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi lấy danh sách sinh viên: " + ex.getMessage());
        }
        return list;
    }

    public void insertStudent(StudentModel sv) {
        String defaultPassword = "123456";
        String hashedPassword = HashPass.hashPassword(defaultPassword);
        String sql = "{call sp_AD_InsertStudent(?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, sv.getHoTen());
            if (sv.getNgaySinh() != null) {
                cstmt.setDate(2, new java.sql.Date(sv.getNgaySinh().getTime()));
            } else {
                cstmt.setNull(2, java.sql.Types.DATE);
            }
            cstmt.setString(3, sv.getGioiTinh());
            cstmt.setString(4, sv.getDienThoai());
            cstmt.setString(5, sv.getEmail());
            cstmt.setString(6, sv.getMaLop());
            cstmt.setString(7, hashedPassword);

            cstmt.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Lỗi thêm sinh viên: " + ex.getMessage());
        }
    }

    public void updateStudentAdmin(StudentModel sv) {
        String sql = "{call sp_AD_UpdateStudent(?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, sv.getMaSV()); 
            cstmt.setString(2, sv.getHoTen());

            if (sv.getNgaySinh() != null) {
                cstmt.setDate(3, new java.sql.Date(sv.getNgaySinh().getTime()));
            } else {
                cstmt.setNull(3, java.sql.Types.DATE);
            }

            cstmt.setString(4, sv.getGioiTinh());
            cstmt.setString(5, sv.getDienThoai());
            cstmt.setString(6, sv.getEmail());
            cstmt.setString(7, sv.getMaLop());

            cstmt.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Lỗi cập nhật sinh viên (Admin): " + ex.getMessage());
        }
    }

    public void deleteStudent(String maSV) {
        String sql = "{call sp_AD_DeleteStudent(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maSV);
            cstmt.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Lỗi xóa sinh viên: " + ex.getMessage());
        }
    }

    public List<StudentModel> searchStudent(String keyword) {
        List<StudentModel> list = new ArrayList<>();
        String sql = "{call sp_AD_SearchStudent(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, keyword);

            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    StudentModel sv = new StudentModel();
                    sv.setMaSV(rs.getString("MaSV"));
                    sv.setHoTen(rs.getString("HoTen"));
                    sv.setNgaySinh(rs.getDate("NgaySinh"));
                    sv.setGioiTinh(rs.getString("GioiTinh"));
                    sv.setDienThoai(rs.getString("DienThoai"));
                    sv.setEmail(rs.getString("Email"));
                    sv.setMaLop(rs.getString("MaLop"));
                    list.add(sv);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi tìm kiếm: " + ex.getMessage());
        }
        return list;
    }
    
    public DefaultTableModel getAvailableCourses(String maSV, String hocKy) {
        return getDataTable("{call sp_SV_GetAvailableCourses(?, ?)}", maSV, hocKy);
    }

    public DefaultTableModel getRegisteredCourses(String maSV, String hocKy) {
        return getDataTable("{call sp_SV_GetRegisteredCourses(?, ?)}", maSV, hocKy);
    }

    private DefaultTableModel getDataTable(String sql, String maSV, String hocKy) {
        DefaultTableModel model = new DefaultTableModel();
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {
            
            cstmt.setString(1, maSV);
            cstmt.setString(2, hocKy);
            
            try (ResultSet rs = cstmt.executeQuery()) {
                ResultSetMetaData meta = rs.getMetaData();
                int colCount = meta.getColumnCount();
                
                for (int i = 1; i <= colCount; i++) {
                    model.addColumn(meta.getColumnName(i));
                }

                while (rs.next()) {
                    Object[] row = new Object[colCount];
                    for (int i = 1; i <= colCount; i++) {
                        row[i - 1] = rs.getObject(i); 
                    }
                    model.addRow(row);
                }
            }
        } catch (Exception e) {
        }
        return model;
    }

    public boolean registerCourse(String maSV, String maLopHP) {
        return executeUpdate("{call sp_SV_RegisterCourse(?, ?)}", maSV, maLopHP);
    }

    public boolean cancelCourse(String maSV, String maLopHP) {
        return executeUpdate("{call sp_SV_CancelCourse(?, ?)}", maSV, maLopHP);
    }

    private boolean executeUpdate(String sql, String maSV, String maLopHP) {
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setString(1, maSV);
            cstmt.setString(2, maLopHP);
            cstmt.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<String> getAllHocKy() {
        List<String> list = new ArrayList<>();
        String sql = "{call sp_GetAllHocKy}"; 

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getString("hocky_nienhoc"));
            }
        } catch (SQLException ex) {
        }
        return list;
    }
    
    public String getMaLopByTenLop(String tenLop) {
        String maLop = null;
        String sql = "SELECT malop FROM lop WHERE tenlop = ?";

        try (java.sql.Connection conn = utilities.DatabaseConnector.getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tenLop);
            try (java.sql.ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    maLop = rs.getString("malop");
                }
            }
        } catch (Exception e) {
        }
        return maLop;
    }
    
    public List<String> getAllLop() {
        List<String> list = new ArrayList<>();
        String sql = "{call sp_AD_GetAllLop}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getString("tenlop")); 
            }
        } catch (SQLException ex) {
        }
        return list;
    }
}
