package view.panel;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.Map;

import model.TeacherModel;
import services.TeacherService;
import view.dlgEditGV;

public class GVTrangchu extends javax.swing.JPanel {
    
    private final String maGV;
    private final TeacherService teacherService;
    private DefaultTableModel modelThongKe;
    
    public GVTrangchu(String maGV) {
        initComponents();
        this.maGV = maGV;
        this.teacherService = new TeacherService();

        initTable();             
        loadThongTinGiangVien();
        loadThongKe();
    }
    
    private void initTable() {
        modelThongKe = new DefaultTableModel();
        modelThongKe.addColumn("Xếp loại");
        modelThongKe.addColumn("Số lượng sinh viên");
        
        jTable1.setModel(modelThongKe);
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        jTable1.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        jTable1.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        jTable1.setRowHeight(25);
    }
    
    private void loadThongTinGiangVien() {
        System.out.println("Dang load thong tin cho GV: " + maGV); 

        TeacherModel gv = teacherService.getGiangVienInfo(maGV);
        
        if (gv != null) {
            lblN_TenGV.setText(gv.getHoTen());
            lblN_MGV.setText(gv.getMaGV());
            lblN_NgaySinh.setText(gv.getNgaySinh() != null ? gv.getNgaySinh().toString() : "");
            lblN_Lop.setText(gv.getTenBoMon() != null ? gv.getTenBoMon() : "");
            lblN_GioiTinh.setText(gv.getGioiTinh());
            lblN_Email.setText(gv.getEmail());
            loadTeacherImage(gv.getAnhDaiDien()); 
            
        } else {
             JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin giảng viên có mã: " + maGV);
        }
    }
    
    private void loadTeacherImage(String imagePath) {
        int width = lblAvata.getWidth();
        int height = lblAvata.getHeight();
        if (width == 0 || height == 0) {
            width = 126;  
            height = 126; 
        }

        lblAvata.setIcon(null); 

        if (imagePath != null && !imagePath.isEmpty()) {
            File imageFile = new File(imagePath);
            if (!imageFile.exists()) {
                String baseDirectory = System.getProperty("user.dir");
                imageFile = new File(baseDirectory + File.separator + imagePath);
            }
            System.out.println("Đường dẫn ảnh đang load: " + imageFile.getAbsolutePath());
            System.out.println("File tồn tại? " + imageFile.exists());
            if (imageFile.exists()) {
                try {
                    ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
                    Image img = icon.getImage();
                    Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                    lblAvata.setIcon(new ImageIcon(scaledImg));
                    lblAvata.setText(""); 
                } catch (Exception e) {
                    lblAvata.setText("Lỗi file");
                }
            } else {
                lblAvata.setText("Không thấy file");
            }
        } else {
            lblAvata.setText("Chưa cập nhật");
        }
    }
    
    private void loadThongKe() {
        Map<String, Integer> data = teacherService.getThongKeXepLoai(maGV);
        
        modelThongKe.setRowCount(0);

        if (data == null || data.isEmpty()) {
            return;
        }
        int total = 0;
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            modelThongKe.addRow(new Object[]{
                entry.getKey(),
                entry.getValue() 
            });
            total += entry.getValue();
        }
        modelThongKe.addRow(new Object[]{"TỔNG CỘNG", total});
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        pnlThongTinGV = new javax.swing.JPanel();
        lblAvata = new javax.swing.JLabel();
        lblHoTen = new javax.swing.JLabel();
        lblN_TenGV = new javax.swing.JLabel();
        lblNgaySinh = new javax.swing.JLabel();
        lblN_NgaySinh = new javax.swing.JLabel();
        lblLop = new javax.swing.JLabel();
        lblN_Lop = new javax.swing.JLabel();
        lblMGV = new javax.swing.JLabel();
        lblN_MGV = new javax.swing.JLabel();
        lblGioiTinh = new javax.swing.JLabel();
        lblN_GioiTinh = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblN_Email = new javax.swing.JLabel();
        btnChinhsua = new javax.swing.JButton();
        pnlTienIchTheoDoi = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        pnlThongTinGV.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinGV.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin giảng viên", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 20))); // NOI18N
        pnlThongTinGV.setName("pnlThongTinGV"); // NOI18N

        lblAvata.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        lblAvata.setName("ptbAvata"); // NOI18N

        lblHoTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblHoTen.setText("Họ Tên");
        lblHoTen.setName("labHoTen"); // NOI18N

        lblN_TenGV.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_TenGV.setText("Trần Minh Anh");

        lblNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNgaySinh.setText("Ngày sinh");

        lblN_NgaySinh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_NgaySinh.setText("06/05/1999");

        lblLop.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblLop.setText("Lớp phụ trách");

        lblN_Lop.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_Lop.setText("D18CNPM2");

        lblMGV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMGV.setText("MGV");

        lblN_MGV.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_MGV.setText("2145612420");

        lblGioiTinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGioiTinh.setText("Giới tính");

        lblN_GioiTinh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_GioiTinh.setText("Nữ");

        lblEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEmail.setText("Email");

        lblN_Email.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_Email.setText("minhanh@gmail.com");

        btnChinhsua.setBackground(new java.awt.Color(51, 153, 255));
        btnChinhsua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnChinhsua.setForeground(new java.awt.Color(255, 255, 255));
        btnChinhsua.setText("Chỉnh sửa");
        btnChinhsua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChinhsuaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlThongTinGVLayout = new javax.swing.GroupLayout(pnlThongTinGV);
        pnlThongTinGV.setLayout(pnlThongTinGVLayout);
        pnlThongTinGVLayout.setHorizontalGroup(
            pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblAvata, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(78, 78, 78)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblN_Lop)
                    .addComponent(lblHoTen)
                    .addComponent(lblNgaySinh)
                    .addComponent(lblN_NgaySinh)
                    .addComponent(lblLop)
                    .addComponent(lblN_TenGV))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 113, Short.MAX_VALUE)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblN_MGV)
                    .addComponent(lblGioiTinh)
                    .addComponent(lblN_GioiTinh)
                    .addComponent(lblEmail)
                    .addComponent(lblN_Email)
                    .addComponent(lblMGV))
                .addGap(49, 49, 49))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThongTinGVLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnChinhsua)
                .addContainerGap())
        );
        pnlThongTinGVLayout.setVerticalGroup(
            pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThongTinGVLayout.createSequentialGroup()
                .addComponent(btnChinhsua)
                .addGap(1, 1, 1)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                                .addComponent(lblMGV)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblN_MGV))
                            .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                                .addComponent(lblHoTen)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblN_TenGV)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNgaySinh)
                            .addComponent(lblGioiTinh))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblN_NgaySinh)
                            .addComponent(lblN_GioiTinh, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblLop)
                            .addComponent(lblEmail)))
                    .addComponent(lblAvata, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblN_Lop)
                    .addComponent(lblN_Email))
                .addGap(77, 77, 77))
        );

        pnlTienIchTheoDoi.setBackground(new java.awt.Color(255, 255, 255));
        pnlTienIchTheoDoi.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tiện ích theo dõi và thống kê", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 20))); // NOI18N

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout pnlTienIchTheoDoiLayout = new javax.swing.GroupLayout(pnlTienIchTheoDoi);
        pnlTienIchTheoDoi.setLayout(pnlTienIchTheoDoiLayout);
        pnlTienIchTheoDoiLayout.setHorizontalGroup(
            pnlTienIchTheoDoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTienIchTheoDoiLayout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        pnlTienIchTheoDoiLayout.setVerticalGroup(
            pnlTienIchTheoDoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTienIchTheoDoiLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(227, 227, 227))
        );

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlThongTinGV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTienIchTheoDoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addComponent(pnlThongTinGV, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlTienIchTheoDoi, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 652, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnChinhsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChinhsuaActionPerformed

        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        dlgEditGV dialog = new dlgEditGV(parentFrame, true, this.maGV);
     
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
        
        loadThongTinGiangVien();
    }//GEN-LAST:event_btnChinhsuaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChinhsua;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblAvata;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblGioiTinh;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblLop;
    private javax.swing.JLabel lblMGV;
    private javax.swing.JLabel lblN_Email;
    private javax.swing.JLabel lblN_GioiTinh;
    private javax.swing.JLabel lblN_Lop;
    private javax.swing.JLabel lblN_MGV;
    private javax.swing.JLabel lblN_NgaySinh;
    private javax.swing.JLabel lblN_TenGV;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel pnlThongTinGV;
    private javax.swing.JPanel pnlTienIchTheoDoi;
    // End of variables declaration//GEN-END:variables
}
