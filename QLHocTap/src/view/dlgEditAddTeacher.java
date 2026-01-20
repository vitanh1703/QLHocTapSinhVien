package view;

import java.awt.HeadlessException;
import model.BoMonModel;
import model.TeacherModel;
import services.TeacherService;
import utilities.Validator;

import javax.swing.*;
import java.util.Date;
import java.util.List;

public class dlgEditAddTeacher extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dlgEditAddTeacher.class.getName());
    
    private TeacherService teacherService;
    private String currentMaGV;   
    public boolean isSaved = false; 
    
    public dlgEditAddTeacher(java.awt.Frame parent, boolean modal, String maGV) {
        super(parent, modal);
        initComponents();
        this.teacherService = new TeacherService();
        this.currentMaGV = maGV;
        initCustomLogic();
    }

    public dlgEditAddTeacher(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null);
    }

    private void initCustomLogic() {
        loadComboBoMon();
        cbbGioitinh.setModel(new DefaultComboBoxModel<>(new String[] { "Nam", "Nữ", "Khác" }));
        
        if (currentMaGV == null) {
            this.setTitle("Thêm mới Giảng viên");
            txtMaGV.setText("(Tự động)");
            txtMaGV.setEditable(false);
            txtMaGV.setEnabled(false);
            dtpNgaysinh.setDate(new Date());
        } else {
            this.setTitle("Cập nhật Giảng viên");
            txtMaGV.setEditable(false);
            txtMaGV.setEnabled(false);
            loadTeacherData(); 
        }
        
        this.setLocationRelativeTo(getParent()); 
    }

    private void loadComboBoMon() {
        List<BoMonModel> listBM = teacherService.getAllBoMon();
        DefaultComboBoxModel model = new DefaultComboBoxModel();
        for (BoMonModel bm : listBM) {
            model.addElement(bm); 
        }
        cbbBoMon.setModel(model);
    }

    private void loadTeacherData() {
        try {
            TeacherModel gv = teacherService.getTeacherDetails(currentMaGV);
            if (gv != null) {
                txtMaGV.setText(gv.getMaGV());
                txtHoten.setText(gv.getHoTen());
                dtpNgaysinh.setDate(gv.getNgaySinh());
                txtSDT.setText(gv.getSoDienThoai());
                txtEmail.setText(gv.getEmail());
                cbbGioitinh.setSelectedItem(gv.getGioiTinh());
                setSelectedBoMon(gv.getMaBoMon());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + ex.getMessage());
        }
    }

    private void setSelectedBoMon(String maBoMon) {
        for (int i = 0; i < cbbBoMon.getItemCount(); i++) {
            Object item = cbbBoMon.getItemAt(i);
            if (item instanceof BoMonModel bm) {
                if (bm.getMaBoMon().equals(maBoMon)) {
                    cbbBoMon.setSelectedIndex(i);
                    break;
                }
            }
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtSDT = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtMaGV = new javax.swing.JTextField();
        cbbBoMon = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtHoten = new javax.swing.JTextField();
        dtpNgaysinh = new com.toedter.calendar.JDateChooser();
        cbbGioitinh = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnLuu = new javax.swing.JButton();
        btnHuy = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        txtSDT.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Mã giảng viên: ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Bộ môn: ");

        txtMaGV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cbbBoMon.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Họ tên: ");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Giới tính: ");

        txtHoten.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        dtpNgaysinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cbbGioitinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbbGioitinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nữ", "Nam" }));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Ngày sinh: ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Email: ");

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Số điện thoại: ");

        btnLuu.setBackground(new java.awt.Color(94, 148, 255));
        btnLuu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuu.setForeground(new java.awt.Color(255, 255, 255));
        btnLuu.setText("Lưu");
        btnLuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuActionPerformed(evt);
            }
        });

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
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnLuu, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                        .addComponent(btnHuy, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtSDT)
                            .addComponent(txtEmail, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dtpNgaysinh, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                            .addComponent(cbbGioitinh, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtHoten, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMaGV, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbbBoMon, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMaGV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtHoten, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cbbGioitinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(dtpNgaysinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(cbbBoMon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLuu)
                    .addComponent(btnHuy))
                .addContainerGap(55, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        // TODO add your handling code here:
        StringBuilder sb = new StringBuilder();
        boolean isValid = true;
        
        isValid &= Validator.validateAndFormatName(txtHoten, sb, "Họ tên không hợp lệ (Chỉ chứa chữ cái, không chứa số/kí tự đặc biệt)!");
        isValid &= Validator.validatePhone(txtSDT, sb, "SĐT không hợp lệ (10 số, bắt đầu bằng 0)!");
        isValid &= Validator.validateEmail(txtEmail, sb, "Email không đúng định dạng!");
        isValid &= Validator.validateDate(dtpNgaysinh, sb, "Ngày sinh không hợp lệ!");
        isValid &= Validator.validateCombo(cbbBoMon, sb, "Vui lòng chọn bộ môn!");
        isValid &= Validator.validateCombo(cbbGioitinh, sb, "Vui lòng chọn giới tính!");

        if (!isValid) {
            JOptionPane.showMessageDialog(this, "Dữ liệu chưa hợp lệ:\n" + sb.toString(), "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            TeacherModel gv = new TeacherModel();
            gv.setMaGV(currentMaGV);
            gv.setHoTen(txtHoten.getText().trim());
            gv.setNgaySinh(dtpNgaysinh.getDate());
            gv.setGioiTinh(cbbGioitinh.getSelectedItem().toString());
            gv.setSoDienThoai(txtSDT.getText().trim());
            gv.setEmail(txtEmail.getText().trim());
            Object selectedItem = cbbBoMon.getSelectedItem();
            if (selectedItem instanceof BoMonModel boMonModel) {
                gv.setMaBoMon(boMonModel.getMaBoMon());
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn bộ môn!");
                return;
            }

            if (currentMaGV == null) {
                teacherService.insertTeacher(gv);
                JOptionPane.showMessageDialog(this, "Thêm mới thành công!");
            } else {
                teacherService.updateTeacher(gv);
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            }

            isSaved = true;
            this.dispose();

        } catch (HeadlessException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnLuuActionPerformed

    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnHuyActionPerformed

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
            dlgEditAddTeacher dialog = new dlgEditAddTeacher(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnLuu;
    private javax.swing.JComboBox<String> cbbBoMon;
    private javax.swing.JComboBox<String> cbbGioitinh;
    private com.toedter.calendar.JDateChooser dtpNgaysinh;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoten;
    private javax.swing.JTextField txtMaGV;
    private javax.swing.JTextField txtSDT;
    // End of variables declaration//GEN-END:variables
}
