package utilities;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.Date;
import java.util.regex.Pattern;

import model.ClassModel;
import model.SubjectModel;
import services.ClassService;
import services.SubjectService;

public class Validator {

    private static final Pattern PHONE_PATTERN = Pattern.compile("^0[0-9]{9}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    private static final Pattern NAME_PATTERN = java.util.regex.Pattern.compile("^[\\p{L} .'-]+$");

    private static final Color ERROR_COLOR = Color.RED;
    private static final Border ERROR_BORDER = BorderFactory.createLineBorder(ERROR_COLOR);
    private static final Border DEFAULT_BORDER = UIManager.getBorder("TextField.border");

    private Validator() {}

    public static boolean validateAndFormatName(JTextField field, StringBuilder sb, String errorMessage) {
        String text = field.getText().trim();

        if (text.isEmpty()) {
            setError(field, errorMessage);
            if (sb != null) sb.append(errorMessage).append("\n");
            return false;
        }

        if (!NAME_PATTERN.matcher(text).matches()) {
            String invalidMsg = "Tên chứa ký tự không hợp lệ (số hoặc ký tự đặc biệt)";
            setError(field, invalidMsg);
            if (sb != null) sb.append(invalidMsg).append("\n");
            return false;
        }
        String formattedName = formatNameString(text);
        if (!text.equals(formattedName)) {
            field.setText(formattedName);
        }

        setError(field, null);
        return true;
    }

    private static String formatNameString(String name) {
        String[] words = name.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1).toLowerCase())
                      .append(" ");
            }
        }
        return result.toString().trim();
    }
    
    private static void setError(JComponent component, String message) {
        if (message != null) {
            component.setBorder(ERROR_BORDER);
            component.setToolTipText(message);
        } else {
            component.setBorder(DEFAULT_BORDER);
            component.setToolTipText(null);
        }
    }

    public static boolean validateEmpty(JTextField field, StringBuilder sb, String errorMessage) {
        if (field.getText().trim().isEmpty()) {
            setError(field, errorMessage);
            if (sb != null) sb.append(errorMessage).append("\n");
            return false; 
        }
        setError(field, null);
        return true; 
    }

    public static boolean validateCombo(JComboBox<?> combo, StringBuilder sb, String errorMessage) {
        if (combo.getSelectedIndex() == -1) {
            setError(combo, errorMessage);
            if (sb != null) sb.append(errorMessage).append("\n");
            return false;
        }
        setError(combo, null);
        return true;
    }

    public static boolean validateDate(JDateChooser chooser, StringBuilder sb, String errorMessage) {
        Date selectedDate = chooser.getDate();
        JComponent editor = (JComponent) chooser.getDateEditor().getUiComponent();

        if (selectedDate == null || selectedDate.after(new Date())) {
            editor.setBorder(ERROR_BORDER);
            chooser.setToolTipText(errorMessage);
            if (sb != null) sb.append(errorMessage).append("\n");
            return false;
        }
        
        editor.setBorder(DEFAULT_BORDER);
        chooser.setToolTipText(null);
        return true;
    }

    public static boolean validatePhone(JTextField field, StringBuilder sb, String errorMessage) {
        String text = field.getText().trim();
        if (text.isEmpty() || !PHONE_PATTERN.matcher(text).matches()) {
            setError(field, errorMessage);
            if (sb != null) sb.append(errorMessage).append("\n");
            return false;
        }
        setError(field, null);
        return true;
    }

    public static boolean validateEmail(JTextField field, StringBuilder sb, String errorMessage) {
        String text = field.getText().trim();
        if (text.isEmpty() || !EMAIL_PATTERN.matcher(text).matches()) {
            setError(field, errorMessage);
            if (sb != null) sb.append(errorMessage).append("\n");
            return false;
        }
        setError(field, null);
        return true;
    }
    
     // ===== MonHoc =====
    public static boolean validateMonHoc(String maMon, String tenMon, String soTinChi, String soTietLT, String soTietTH, String maBoMon) {
        try {
            if (maMon == null || maMon.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Mã môn không được để trống!");
                return false;
            }
            if (tenMon == null || tenMon.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Tên môn không được để trống!");
                return false;
            }
            if (soTinChi == null || soTinChi.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Số tín chỉ không được để trống!");
                return false;
            }
            int soTin;
            try {
                soTin = Integer.parseInt(soTinChi);
                if (soTin <= 0) {
                    JOptionPane.showMessageDialog(null, "❌ Số tín chỉ phải là số nguyên dương!");
                    return false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "❌ Số tín chỉ phải là số nguyên!");
                return false;
            }

            if (soTietLT == null || soTietLT.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Số tiết lý thuyết không được để trống!");
                return false;
            }
            int lt;
            try {
                lt = Integer.parseInt(soTietLT);
                if (lt < 0) {
                    JOptionPane.showMessageDialog(null, "❌ Số tiết lý thuyết không hợp lệ!");
                    return false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "❌ Số tiết lý thuyết phải là số nguyên!");
                return false;
            }

            if (soTietTH == null || soTietTH.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Số tiết thực hành không được để trống!");
                return false;
            }
            int th;
            try {
                th = Integer.parseInt(soTietTH);
                if (th < 0) {
                    JOptionPane.showMessageDialog(null, "❌ Số tiết thực hành không hợp lệ!");
                    return false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "❌ Số tiết thực hành phải là số nguyên!");
                return false;
            }

            if (maBoMon == null || maBoMon.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Mã bộ môn không được để trống!");
                return false;
            }

            return true;

        } catch (HeadlessException ex) {
            JOptionPane.showMessageDialog(null, "❌ Lỗi validateMonHoc: " + ex.getMessage());
            return false;
        }
    }

    public static boolean isDuplicateMonHoc(String maMon, java.util.List<SubjectModel> list) {
        try {
            for (SubjectModel mh : list) {
                if (mh.getMaMon().trim().equalsIgnoreCase(maMon.trim()))
                    return true;
            }
            return false;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "❌ Lỗi kiểm tra trùng mã môn: " + ex.getMessage());
            return true;
        }
    }

    public static boolean checkMonHocExists(String maMon, SubjectService dal) {
        for (SubjectModel mh : dal.getAll()) {
            if (mh.getMaMon().trim().equalsIgnoreCase(maMon.trim())) {
                return true;
            }
        }
        JOptionPane.showMessageDialog(null, "❌ Mã môn không tồn tại!");
        return false;
    }
    
    public static boolean validateLopHocPhan(String maLop, String maMon, String maGV, String soTinChi, String hocKy) {
        try {
            if (maLop == null || maLop.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Mã lớp học phần không được để trống!");
                return false;
            }
            if (maMon == null || maMon.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Mã môn không được để trống!");
                return false;
            }
            if (maGV == null || maGV.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Mã giảng viên không được để trống!");
                return false;
            }

            int soTin;
            try {
                soTin = Integer.parseInt(soTinChi);
                if (soTin <= 0) {
                    JOptionPane.showMessageDialog(null, "❌ Số tín chỉ phải là số nguyên dương!");
                    return false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "❌ Số tín chỉ phải là số nguyên!");
                return false;
            }

            if (hocKy == null || hocKy.isBlank()) {
                JOptionPane.showMessageDialog(null, "❌ Học kỳ/Năm học không được để trống!");
                return false;
            }

            return true;
        } catch (HeadlessException ex) {
            JOptionPane.showMessageDialog(null, "❌ Lỗi validateLopHocPhan: " + ex.getMessage());
            return false;
        }
}
    public static boolean isDuplicateLopHocPhan(String maLopHP, java.util.List<ClassModel> listLop) {
        for (ClassModel lop : listLop) {
            if (lop.getMaLopHP().equalsIgnoreCase(maLopHP)) {
                return true; 
            }
        }
        return false; 
    }
    
    public static boolean checkLopHocPhanExists(String maLopHP, ClassService dal) {
        for (ClassModel lop : dal.getAll()) {
            if (lop.getMaLopHP().trim().equalsIgnoreCase(maLopHP.trim())) {
                return true; 
            }
        }
        JOptionPane.showMessageDialog(null, "❌ Mã lớp học phần không tồn tại!");
        return false;
    }
}