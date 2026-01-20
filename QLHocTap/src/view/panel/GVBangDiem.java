package view.panel;

import java.awt.HeadlessException;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.ComboBoxItem;

import services.ClassService;
import services.ScoreService;

public class GVBangDiem extends javax.swing.JPanel {
    
    private final ClassService classService;
    private final ScoreService scoreService;
    private final String magv;
    private DefaultTableModel dtBangDiem;
    
    public GVBangDiem(String maGV) {
        initComponents();
        
        this.magv = maGV;
        this.classService = new ClassService();
        this.scoreService = new ScoreService();
        
        configTable();
        
        loadComboBoxHocKy();
    }
    
    private void configTable() {
        tableBangdiem.setRowHeight(25);
        tableBangdiem.getTableHeader().setReorderingAllowed(false);
        if (tableBangdiem.getColumnCount() > 0) {
             tableBangdiem.getColumnModel().getColumn(0).setPreferredWidth(100);
             tableBangdiem.getColumnModel().getColumn(1).setPreferredWidth(180);
        }
    }

    private void loadComboBoxHocKy() {
        ActionListener[] listeners = cmbHocKy.getActionListeners();
        for (ActionListener l : listeners) cmbHocKy.removeActionListener(l);

        DefaultComboBoxModel<ComboBoxItem> model = classService.getHocKy(magv);
        cmbHocKy.setModel(model);
        cmbHocKy.setSelectedIndex(-1); 
        cmbLopHocPhan.setModel(new DefaultComboBoxModel<>());

        for (ActionListener l : listeners) cmbHocKy.addActionListener(l);
    }
    
    private void loadBangDiem() {
        ComboBoxItem selected = (ComboBoxItem) cmbLopHocPhan.getSelectedItem();
        if (selected == null) return;

        String maLopHP = selected.getKey();
        dtBangDiem = scoreService.getBangDiem_Editable(maLopHP);
        tableBangdiem.setModel(dtBangDiem);
        
        if (tableBangdiem.getColumnCount() >= 5) {
            tableBangdiem.getColumnModel().getColumn(0).setPreferredWidth(100); 
            tableBangdiem.getColumnModel().getColumn(1).setPreferredWidth(200); 
            tableBangdiem.getColumnModel().getColumn(2).setPreferredWidth(80);  
            tableBangdiem.getColumnModel().getColumn(3).setPreferredWidth(80); 
            tableBangdiem.getColumnModel().getColumn(4).setPreferredWidth(80);  
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        dgvBangDiem = new javax.swing.JScrollPane();
        tableBangdiem = new javax.swing.JTable();
        txtBangDiem = new javax.swing.JLabel();
        sepBangdiem = new javax.swing.JSeparator();
        cmbLopHocPhan = new javax.swing.JComboBox<>();
        cmbHocKy = new javax.swing.JComboBox<>();
        btnSave = new javax.swing.JButton();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        tableBangdiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã SV", "Họ tên", "Điểm TX", "Điểm CK", "Tổng kết"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Float.class, java.lang.Float.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        dgvBangDiem.setViewportView(tableBangdiem);

        txtBangDiem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtBangDiem.setForeground(new java.awt.Color(94, 148, 255));
        txtBangDiem.setText("Bảng điểm");

        cmbLopHocPhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbLopHocPhanActionPerformed(evt);
            }
        });

        cmbHocKy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbHocKyActionPerformed(evt);
            }
        });

        btnSave.setBackground(new java.awt.Color(204, 204, 204));
        btnSave.setText("Lưu");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addComponent(cmbHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbLopHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSave))
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sepBangdiem, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBangDiem))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(dgvBangDiem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 628, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(txtBangDiem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sepBangdiem, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbLopHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dgvBangDiem, javax.swing.GroupLayout.DEFAULT_SIZE, 364, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 463, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // TODO add your handling code here:
        ComboBoxItem selectedLop = (ComboBoxItem) cmbLopHocPhan.getSelectedItem();
        
        if (tableBangdiem.getRowCount() == 0 || selectedLop == null) {
            JOptionPane.showMessageDialog(this, "Chưa có dữ liệu để lưu.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (tableBangdiem.isEditing()) {
            tableBangdiem.getCellEditor().stopCellEditing();
        }

        try {
            String maLopHP = selectedLop.getKey();
            int updatedRows = 0;
            
            for (int i = 0; i < tableBangdiem.getRowCount(); i++) {
                String maSV = tableBangdiem.getValueAt(i, 0).toString();
                
                float diemTX = 0;
                float diemCK = 0;
                try {
                    diemTX = Float.parseFloat(tableBangdiem.getValueAt(i, 2).toString());
                    diemCK = Float.parseFloat(tableBangdiem.getValueAt(i, 3).toString());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Dữ liệu điểm không hợp lệ ở dòng " + (i+1), "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (diemTX < 0 || diemTX > 10 || diemCK < 0 || diemCK > 10) {
                    JOptionPane.showMessageDialog(this, 
                        "Điểm sinh viên " + maSV + " không hợp lệ (0-10).", 
                        "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                    return; 
                }

                scoreService.updateDiem(maLopHP, maSV, diemTX, diemCK);
                updatedRows++;
            }

            JOptionPane.showMessageDialog(this, "Đã cập nhật thành công " + updatedRows + " sinh viên.", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            loadBangDiem(); 

        } catch (HeadlessException | SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void cmbHocKyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbHocKyActionPerformed
        // TODO add your handling code here:
        ComboBoxItem selected = (ComboBoxItem) cmbHocKy.getSelectedItem();
        if (selected != null) {
            String hocKy = selected.getValue();
            
            ActionListener[] listeners = cmbLopHocPhan.getActionListeners();
            for (ActionListener l : listeners) cmbLopHocPhan.removeActionListener(l);

            DefaultComboBoxModel<ComboBoxItem> modelLop = classService.getLopHocPhanByHocKy(magv, hocKy);
            cmbLopHocPhan.setModel(modelLop);
            cmbLopHocPhan.setSelectedIndex(-1);
            
            tableBangdiem.setModel(new DefaultTableModel());
            
            for (ActionListener l : listeners) cmbLopHocPhan.addActionListener(l);
        }
    }//GEN-LAST:event_cmbHocKyActionPerformed

    private void cmbLopHocPhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLopHocPhanActionPerformed
        // TODO add your handling code here:
        if (cmbLopHocPhan.getSelectedItem() != null) {
            loadBangDiem();
        }
    }//GEN-LAST:event_cmbLopHocPhanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSave;
    private javax.swing.JComboBox<model.ComboBoxItem> cmbHocKy;
    private javax.swing.JComboBox<model.ComboBoxItem> cmbLopHocPhan;
    private javax.swing.JScrollPane dgvBangDiem;
    private javax.swing.JPanel panelMain;
    private javax.swing.JSeparator sepBangdiem;
    private javax.swing.JTable tableBangdiem;
    private javax.swing.JLabel txtBangDiem;
    // End of variables declaration//GEN-END:variables
}
