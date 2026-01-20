package view;

import java.awt.HeadlessException;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import model.BoMonModel;
import model.TeacherModel;
import services.TeacherService;

public class dlgEditGV extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dlgEditGV.class.getName());
    private TeacherService teacherService;
    private String currentMaGV;
    private String imagePath = null;
    
    public dlgEditGV(java.awt.Frame parent, boolean modal, String maGV) {
        super(parent, modal);
        initComponents();
        this.currentMaGV = maGV;
        this.teacherService = new TeacherService();
        setupInitialState();
        loadBoMonComboBox();
        loadTeacherData();
    }
    
    public dlgEditGV(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }
    private void setupInitialState() {
        this.setLocationRelativeTo(null); 
        txtMaGiangVien.setText(currentMaGV);
        txtMaGiangVien.setEditable(false); 
        picAnh.setText(""); 
        cmbBoMon.setModel(new DefaultComboBoxModel()); 
    }

    private void loadBoMonComboBox() {
        List<BoMonModel> listBoMon = teacherService.getAllBoMon();
        DefaultComboBoxModel model = (DefaultComboBoxModel) cmbBoMon.getModel();
        model.removeAllElements();
        for (BoMonModel bm : listBoMon) {
            model.addElement(bm);
        }
    }

    private void loadTeacherData() {
        TeacherModel gv = teacherService.getGiangVienInfo(currentMaGV);
        if (gv != null) {
            txtHoTen.setText(gv.getHoTen());
            cmbGioiTinh.setSelectedItem(gv.getGioiTinh());
            dtpNgaySinh.setDate(gv.getNgaySinh());
            txtEmail.setText(gv.getEmail());
            txtSDT.setText(gv.getSoDienThoai());

            DefaultComboBoxModel model = (DefaultComboBoxModel) cmbBoMon.getModel();
            for (int i = 0; i < model.getSize(); i++) {
                BoMonModel bm = (BoMonModel) model.getElementAt(i);
                if (bm.getMaBoMon().equals(gv.getMaBoMon())) {
                    cmbBoMon.setSelectedIndex(i);
                    break;
                }
            }

            if (gv.getAnhDaiDien() != null && !gv.getAnhDaiDien().isEmpty()) {
                imagePath = gv.getAnhDaiDien();
                displayImage(imagePath);
            } else {
                picAnh.setIcon(null);
                picAnh.setText("Chưa có ảnh");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin giảng viên.");
            this.dispose();
        }
    }
    
    private void displayImage(String path) {
        int width = picAnh.getWidth();
        int height = picAnh.getHeight();
        if (width == 0 || height == 0) {
            width = 149; 
            height = 150;
        }

        picAnh.setIcon(null);

        if (path != null && !path.isEmpty()) {
            File f = new File(path);
            if (!f.exists()) {
                f = new File(System.getProperty("user.dir") + File.separator + path);
            }

            if (f.exists()) {
                try {
                    ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                    Image img = icon.getImage();
                    Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                    picAnh.setIcon(new ImageIcon(scaledImg));
                    picAnh.setText("");
                } catch (Exception e) {
                    picAnh.setText("Lỗi ảnh");
                }
            } else {
                picAnh.setText("Không tìm thấy ảnh");
            }
        } else {
            picAnh.setText("Chưa có ảnh");
        }
    }
    
    private String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        return (dotIndex == -1) ? "" : fileName.substring(dotIndex);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        dtpNgaySinh = new com.toedter.calendar.JDateChooser();
        cmbGioiTinh = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        picAnh = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnChonAnh = new javax.swing.JButton();
        txtSDT = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtMaGiangVien = new javax.swing.JTextField();
        cmbBoMon = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        btnLuu = new javax.swing.JButton();
        txtHoTen = new javax.swing.JTextField();
        btnHuy = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Giới tính: ");

        dtpNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cmbGioiTinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nữ", "Nam" }));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Ngày sinh: ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Email: ");

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        picAnh.setBackground(new java.awt.Color(255, 255, 255));
        picAnh.setText("jLabel1");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Số điện thoại: ");

        btnChonAnh.setBackground(new java.awt.Color(94, 148, 255));
        btnChonAnh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnChonAnh.setForeground(new java.awt.Color(255, 255, 255));
        btnChonAnh.setText("Chọn ảnh");
        btnChonAnh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChonAnhActionPerformed(evt);
            }
        });

        txtSDT.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Mã giảng viên: ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Bộ môn: ");

        txtMaGiangVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cmbBoMon.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Họ tên: ");

        btnLuu.setBackground(new java.awt.Color(94, 148, 255));
        btnLuu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuu.setForeground(new java.awt.Color(255, 255, 255));
        btnLuu.setText("Lưu");
        btnLuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuActionPerformed(evt);
            }
        });

        txtHoTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnHuy.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHuy.setText("Hủy");
        btnHuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(picAnh, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(btnChonAnh, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(54, 54, 54)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaGiangVien)
                    .addComponent(txtHoTen)
                    .addComponent(cmbGioiTinh, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtEmail)
                    .addComponent(txtSDT)
                    .addComponent(cmbBoMon, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(dtpNgaySinh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(59, 59, 59))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(109, 109, 109)
                .addComponent(btnLuu, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87)
                .addComponent(btnHuy, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(75, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMaGiangVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(picAnh, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnChonAnh))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(cmbGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(dtpNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(cmbBoMon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 90, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLuu)
                    .addComponent(btnHuy))
                .addGap(34, 34, 34))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        // TODO add your handling code here:
        StringBuilder sb = new StringBuilder();
        utilities.Validator.validateAndFormatName(txtHoTen, sb, "Họ tên không hợp lệ (Chỉ chứa chữ cái)!");
        if (txtHoTen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Họ tên không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (dtpNgaySinh.getDate() == null) {
             JOptionPane.showMessageDialog(this, "Ngày sinh không hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
             return;
        }
        if (dtpNgaySinh.getDate().after(new Date())) {
            JOptionPane.showMessageDialog(this, "Ngày sinh phải trong quá khứ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String email = txtEmail.getText().trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
             JOptionPane.showMessageDialog(this, "Email không đúng định dạng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
             return;
        }

        String sdt = txtSDT.getText().trim();
        if (!sdt.matches("\\d{10,11}")) {
             JOptionPane.showMessageDialog(this, "Số điện thoại phải là dãy số 10-11 chữ số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
             return;
        }

        try {
            String dbImagePath = null; 

            if (imagePath != null && !imagePath.isEmpty()) {
                File fileAnhMoi = new File(imagePath);

                if (fileAnhMoi.exists() && !imagePath.contains("images" + File.separator)) {
                    
                    String projectDir = System.getProperty("user.dir");
                    File imagesDir = new File(projectDir, "images"); 
                    if (!imagesDir.exists()) imagesDir.mkdirs();
                    String ext = getFileExtension(fileAnhMoi.getName());
                    String newFileName = currentMaGV + "_" + System.currentTimeMillis() + ext;
                    Path source = Paths.get(imagePath);
                    Path dest = Paths.get(imagesDir.getAbsolutePath(), newFileName);

                    Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
                    dbImagePath = "images/" + newFileName; 
                } else {
                    int index = imagePath.indexOf("images");
                    if(index >= 0) {
                        dbImagePath = imagePath.substring(index).replace("\\", "/");
                    } else {
                        dbImagePath = imagePath; 
                    }
                }
            } 

            if (dbImagePath == null) {
                TeacherModel oldInfo = teacherService.getGiangVienInfo(currentMaGV);
                if(oldInfo != null) dbImagePath = oldInfo.getAnhDaiDien();
            }
            
            TeacherModel gv = new TeacherModel();
            gv.setMaGV(currentMaGV);
            gv.setHoTen(txtHoTen.getText().trim());
            gv.setGioiTinh(cmbGioiTinh.getSelectedItem().toString());
            gv.setNgaySinh(dtpNgaySinh.getDate());
            gv.setEmail(email);
            gv.setSoDienThoai(sdt);
            BoMonModel selectedBoMon = (BoMonModel) cmbBoMon.getSelectedItem();
            if (selectedBoMon != null) {
                gv.setMaBoMon(selectedBoMon.getMaBoMon());
            }
            gv.setAnhDaiDien(imagePath);
            teacherService.updateTeacher(gv);
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();

        } catch (HeadlessException | IOException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu: " + ex.getMessage(), "Lỗi hệ thống", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnLuuActionPerformed

    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnHuyActionPerformed

    private void btnChonAnhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonAnhActionPerformed
        // TODO add your handling code here:
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Hình ảnh", "jpg", "png", "jpeg", "bmp");
        fileChooser.setFileFilter(filter);

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            imagePath = selectedFile.getAbsolutePath();
            displayImage(imagePath);
        }
    }//GEN-LAST:event_btnChonAnhActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(() -> {
            dlgEditGV dialog = new dlgEditGV(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChonAnh;
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnLuu;
    private javax.swing.JComboBox<String> cmbBoMon;
    private javax.swing.JComboBox<String> cmbGioiTinh;
    private com.toedter.calendar.JDateChooser dtpNgaySinh;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel picAnh;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaGiangVien;
    private javax.swing.JTextField txtSDT;
    // End of variables declaration//GEN-END:variables
}
