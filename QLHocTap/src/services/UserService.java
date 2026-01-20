package services;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import utilities.DatabaseConnector; 
import utilities.HashPass;        
import model.UserAccountModel; 

public class UserService {

    public List<String> validateUser(String username, String hashedPassword) throws Exception {
        String sql = "{call sp_ValidateUser(?, ?)}"; 
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, username);
            cstmt.setString(2, hashedPassword);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    String userId = rs.getString("userid");
                    String role = rs.getString("role");
                    String trangthai = rs.getString("trangthai");

                    List<String> userResult = new ArrayList<>();
                    userResult.add(userId);
                    userResult.add(role);
                    userResult.add(trangthai);

                    return userResult;
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi xác thực người dùng: " + ex.getMessage());
            ex.printStackTrace();
            throw new Exception("Lỗi khi xác thực người dùng: " + ex.getMessage());
        }
        return null; 
    }

    public boolean checkEmailExists(String email) throws Exception {
        String sql = "{call sp_CheckEmailExists(?)}";
        
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {
            
            cstmt.setString(1, email);
            
            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 1;
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi kiểm tra email: " + ex.getMessage());
            throw new Exception("Lỗi khi kiểm tra email: " + ex.getMessage());
        }
        return false; 
    }

    public int updatePasswordByEmail(String email, String hashedPassword) throws Exception {
        String sql = "{call sp_UpdatePasswordByEmail(?, ?)}";
        
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {
            
            cstmt.setString(1, email);
            cstmt.setString(2, hashedPassword);

            return cstmt.executeUpdate(); 
            
        } catch (SQLException ex) {
            System.err.println("Lỗi khi cập nhật mật khẩu: " + ex.getMessage());
            throw new Exception("Lỗi khi cập nhật mật khẩu: " + ex.getMessage());
        }
    }

    public int changePassword(String userId, String oldHashedPassword, String newHashedPassword) {
        String sql = "{call sp_ChangePassword(?, ?, ?)}"; 
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, userId);
            cstmt.setString(2, oldHashedPassword);
            cstmt.setString(3, newHashedPassword);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1); 
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi đổi mật khẩu: " + ex.getMessage());
        }
        return -2;
    }

    public List<UserAccountModel> getAllUsers() {
        List<UserAccountModel> list = new ArrayList<>();
        String sql = "{call sp_AD_GetAllUsers}";
        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                UserAccountModel user = new UserAccountModel();
                user.setUserId(rs.getString("Mã TK")); 
                user.setDisplayName(rs.getString("Tên hiển thị")); 
                user.setRole(rs.getString("Vai trò"));
                user.setStatus(rs.getString("Trạng thái"));
                
                list.add(user);
            }
        } catch (Exception ex) {
            System.out.println("Lỗi lấy danh sách user: " + ex.getMessage());
        }
        return list;
    }

    public void resetPassword(String userId, String plainPassword) {
        String hashedPassword = HashPass.hashPassword(plainPassword); 
        String sql = "{call sp_AD_ResetPassword(?, ?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, userId);
            cstmt.setString(2, hashedPassword);
            cstmt.executeUpdate(); 

        } catch (Exception ex) {
            System.out.println("Lỗi reset mật khẩu: " + ex.getMessage());
        }
    }

    public void toggleLockUser(String userId) {
        String sql = "{call sp_AD_ToggleLockUser(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, userId);
            cstmt.executeUpdate();

        } catch (Exception ex) {
            System.out.println("Lỗi khóa/mở user: " + ex.getMessage());
        }
    }

    public void deleteUserAndProfile(String userId) {
        String sql = "{call sp_AD_DeleteUserAndProfile(?)}";

        try (Connection conn = DatabaseConnector.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, userId);
            cstmt.executeUpdate();

        } catch (Exception ex) {
            System.out.println("Lỗi xóa user: " + ex.getMessage());
        }
    }
}