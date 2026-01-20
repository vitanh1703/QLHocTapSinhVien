package view.panel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import model.ComboBoxItem;
import services.ClassService;
import services.ScoreService;

public class GVThongkeKQ extends javax.swing.JPanel {
    private ClassService classService;
    private ScoreService scoreService;
    private String maGV;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    
    public GVThongkeKQ(String maGV) {
        initComponents();
        this.maGV = maGV;
        this.classService = new ClassService();
        this.scoreService = new ScoreService();

        initCustomLogic();
    }
    
    private void initCustomLogic() {
        loadComboBoxHocKy();

        cmbHocKy.addActionListener(this::cmbHocKyActionPerformed);
        cmbMonHoc.addActionListener(this::cmbMonHocActionPerformed);
        cmbLopHocPhan.addActionListener(this::cmbLopHocPhanActionPerformed);
        
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { search(); }
            public void removeUpdate(DocumentEvent e) { search(); }
            public void changedUpdate(DocumentEvent e) { search(); }
        });
    }
    
    private void loadComboBoxHocKy() {
        DefaultComboBoxModel<ComboBoxItem> model = classService.getHocKy(maGV);
        cmbHocKy.setModel(model);
        cmbHocKy.setSelectedIndex(-1);
    }
    
    private void search() {
        String text = txtSearch.getText().trim();
        if (text.isEmpty() || sorter == null) {
            if (sorter != null) sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text)); 
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        txtThongkeKQ = new javax.swing.JLabel();
        sepThongkeKQ = new javax.swing.JSeparator();
        cmbHocKy = new javax.swing.JComboBox<>();
        cmbMonHoc = new javax.swing.JComboBox<>();
        cmbLopHocPhan = new javax.swing.JComboBox<>();
        dgvKetQua = new javax.swing.JScrollPane();
        tableThongkeKQ = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();
        btnXuatfile = new javax.swing.JButton();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        txtThongkeKQ.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtThongkeKQ.setForeground(new java.awt.Color(94, 148, 255));
        txtThongkeKQ.setText("Thống kê kết quả học tập");

        cmbHocKy.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbHocKy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbHocKyActionPerformed(evt);
            }
        });

        cmbMonHoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbMonHoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMonHocActionPerformed(evt);
            }
        });

        cmbLopHocPhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbLopHocPhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbLopHocPhanActionPerformed(evt);
            }
        });

        tableThongkeKQ.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã SV", "Họ tên", "Lớp", "Điểm TX", "Điểm CK", "Tổng kết", "Xếp loại"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Float.class, java.lang.Float.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true, true, true, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        dgvKetQua.setViewportView(tableThongkeKQ);

        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSearch.setText("Search");
        txtSearch.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btnXuatfile.setBackground(new java.awt.Color(94, 148, 255));
        btnXuatfile.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnXuatfile.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatfile.setText("Xuất file");
        btnXuatfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatfileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addComponent(sepThongkeKQ, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dgvKetQua)
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addComponent(txtThongkeKQ)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnXuatfile))
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addComponent(cmbHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbLopHocPhan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtThongkeKQ)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXuatfile))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sepThongkeKQ, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbLopHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dgvKetQua, javax.swing.GroupLayout.DEFAULT_SIZE, 359, Short.MAX_VALUE)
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
            .addGap(0, 450, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbHocKyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbHocKyActionPerformed
        // TODO add your handling code here:
        if (cmbHocKy.getSelectedItem() != null) {
            String hocKy = cmbHocKy.getSelectedItem().toString();
            Map<String, String> mapMonHoc = classService.getMonHoc(maGV, hocKy);

            cmbMonHoc.removeAllItems();
            for (Map.Entry<String, String> entry : mapMonHoc.entrySet()) {
                cmbMonHoc.addItem(new ComboBoxItem(entry.getKey(), entry.getValue()));
            }
            cmbMonHoc.setSelectedIndex(-1);
            
            // Clear subsequent combos/tables
            cmbLopHocPhan.removeAllItems();
            if (tableModel != null) tableModel.setRowCount(0);
        }
    }//GEN-LAST:event_cmbHocKyActionPerformed

    private void cmbMonHocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMonHocActionPerformed
        // TODO add your handling code here:
        ComboBoxItem selectedMon = (ComboBoxItem) cmbMonHoc.getSelectedItem();
        ComboBoxItem selectedHK = (ComboBoxItem) cmbHocKy.getSelectedItem();
        
        if (selectedMon != null && selectedHK != null) {
            String hocKy = selectedHK.getKey();
            String maMon = selectedMon.getKey();

            List<String> listLHP = classService.getLopHocPhan(maGV, hocKy, maMon);
            cmbLopHocPhan.removeAllItems();
            
            for (String lhp : listLHP) {
                cmbLopHocPhan.addItem(new ComboBoxItem(lhp, lhp)); 
            }
            cmbLopHocPhan.setSelectedIndex(-1);
            
            if (tableModel != null) tableModel.setRowCount(0);
        }
    }//GEN-LAST:event_cmbMonHocActionPerformed

    private void cmbLopHocPhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLopHocPhanActionPerformed
        // TODO add your handling code here:
        if (cmbLopHocPhan.getSelectedItem() != null) {
            ComboBoxItem selectedLHP = (ComboBoxItem) cmbLopHocPhan.getSelectedItem();
            String maLopHP = selectedLHP.getKey();
            
            // Get Data from Service
            tableModel = scoreService.getKetQua(maLopHP);
            
            // --- FIX LỖI 2 & 3: Dùng đúng tên biến tableThongkeKQ ---
            // dgvKetQua là JScrollPane, tableThongkeKQ mới là JTable
            tableThongkeKQ.setModel(tableModel);
            
            // Setup Sorter
            sorter = new TableRowSorter<>(tableModel);
            tableThongkeKQ.setRowSorter(sorter);
        }
    }//GEN-LAST:event_cmbLopHocPhanActionPerformed

    private void btnXuatfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatfileActionPerformed
        // TODO add your handling code here:
        if (tableModel == null || tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Không có dữ liệu để xuất.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Lưu file điểm");
        fileChooser.setSelectedFile(new File("BangDiem_" + cmbLopHocPhan.getSelectedItem().toString() + ".csv"));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileChooser.getSelectedFile()))) {
                for (int i = 0; i < tableModel.getColumnCount(); i++) {
                    bw.write(tableModel.getColumnName(i) + ",");
                }
                bw.newLine();

                // Write Data
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    for (int j = 0; j < tableModel.getColumnCount(); j++) {
                        Object val = tableModel.getValueAt(i, j);
                        String str = (val == null) ? "" : val.toString();
                        bw.write(str.replace(",", ";") + ",");
                    }
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(this, "Xuất file thành công!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xuất file: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnXuatfileActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnXuatfile;
    private javax.swing.JComboBox<ComboBoxItem> cmbHocKy;
    private javax.swing.JComboBox<ComboBoxItem> cmbLopHocPhan;
    private javax.swing.JComboBox<ComboBoxItem> cmbMonHoc;
    private javax.swing.JScrollPane dgvKetQua;
    private javax.swing.JPanel panelMain;
    private javax.swing.JSeparator sepThongkeKQ;
    private javax.swing.JTable tableThongkeKQ;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel txtThongkeKQ;
    // End of variables declaration//GEN-END:variables
}
