package view.panel;

import java.awt.HeadlessException;
import model.SubjectModel;
import services.SubjectService;
import utilities.Validator;

import javax.swing.*;
import java.util.List;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

public class ADMonHoc extends javax.swing.JPanel {
    
    SubjectService dal = new SubjectService();
    public ADMonHoc() {
        initComponents();
        loadAllSubjects();
    }
    
    private void loadAllSubjects() {
        try {
            SubjectService service = new SubjectService();
            List<SubjectModel> list = service.getAll();

            Vector<String> columnNames = new Vector<>();
            columnNames.add("Mã môn");
            columnNames.add("Tên môn");
            columnNames.add("Số tín");
            columnNames.add("Số tiết LT");
            columnNames.add("Số tiết TH");
            columnNames.add("Mã bộ môn");

            DefaultTableModel model = new DefaultTableModel(columnNames, 0);

            for (SubjectModel mh : list) {
                Vector<Object> row = new Vector<>();
                row.add(mh.getMaMon());
                row.add(mh.getTenMon());
                row.add(mh.getSoTinChi());
                row.add(mh.getSoTietLT());
                row.add(mh.getSoTietTH());
                row.add(mh.getMaBoMon());
                model.addRow(row);
            }

            tableMonHoc.setModel(model);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách môn học: " + ex.getMessage());
        }
    }
    
    private boolean kiemTraMonHoc(boolean isInsert) {
        if (!Validator.validateMonHoc(
                txtmamon.getText(),
                txttenmon.getText(),
                txtsotin.getText(),
                txtsotiet_lt.getText(),
                txtsotiet_th.getText(),
                txtmabomon.getText())) {
            return false;
        }

        if (isInsert && Validator.isDuplicateMonHoc(txtmamon.getText(), dal.getAll())) {
            JOptionPane.showMessageDialog(this, "❌ Mã môn đã tồn tại!");
            return false;
        }

        return true;
    }
    
    private void loadSubjectsToTable(List<SubjectModel> list) {
        DefaultTableModel model = (DefaultTableModel) tableMonHoc.getModel();
        model.setRowCount(0); 

        for (SubjectModel mh : list) {
            model.addRow(new Object[]{
                mh.getMaMon(),
                mh.getTenMon(),
                mh.getSoTinChi(),
                mh.getSoTietLT(),
                mh.getSoTietTH(),
                mh.getMaBoMon()
            });
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        lblsotin = new javax.swing.JLabel();
        btnthem = new javax.swing.JButton();
        txtsotin = new javax.swing.JTextField();
        btnsua = new javax.swing.JButton();
        txtmamon = new javax.swing.JTextField();
        btnxoa = new javax.swing.JButton();
        txttenmon = new javax.swing.JTextField();
        btntim = new javax.swing.JButton();
        lblmabomon = new javax.swing.JLabel();
        btnxem = new javax.swing.JButton();
        lblsotiet_lt = new javax.swing.JLabel();
        txttim = new javax.swing.JTextField();
        lblsotiet_th = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableMonHoc = new javax.swing.JTable();
        txtsotiet_lt = new javax.swing.JTextField();
        txtmabomon = new javax.swing.JTextField();
        lbltenmon = new javax.swing.JLabel();
        txtsotiet_th = new javax.swing.JTextField();
        lblmamon = new javax.swing.JLabel();
        lbltieude = new javax.swing.JLabel();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(800, 540));

        lblsotin.setText("Số tín:");

        btnthem.setBackground(new java.awt.Color(94, 148, 255));
        btnthem.setForeground(new java.awt.Color(255, 255, 255));
        btnthem.setText("Thêm");
        btnthem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnthemActionPerformed(evt);
            }
        });

        txtsotin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsotinActionPerformed(evt);
            }
        });

        btnsua.setBackground(new java.awt.Color(94, 148, 255));
        btnsua.setForeground(new java.awt.Color(255, 255, 255));
        btnsua.setText("Sửa");
        btnsua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsuaActionPerformed(evt);
            }
        });

        txtmamon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmamonActionPerformed(evt);
            }
        });

        btnxoa.setBackground(new java.awt.Color(94, 148, 255));
        btnxoa.setForeground(new java.awt.Color(255, 255, 255));
        btnxoa.setText("Xóa");
        btnxoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnxoaActionPerformed(evt);
            }
        });

        txttenmon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttenmonActionPerformed(evt);
            }
        });

        btntim.setText("Tìm");
        btntim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btntimActionPerformed(evt);
            }
        });

        lblmabomon.setText("Mã bộ môn:");

        btnxem.setBackground(new java.awt.Color(94, 148, 255));
        btnxem.setForeground(new java.awt.Color(255, 255, 255));
        btnxem.setText("Xem");
        btnxem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnxemActionPerformed(evt);
            }
        });

        lblsotiet_lt.setText("Số tiết_lt:");

        txttim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttimActionPerformed(evt);
            }
        });

        lblsotiet_th.setText("Số tiết_th:");

        tableMonHoc.setModel(new javax.swing.table.DefaultTableModel(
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
        tableMonHoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMonHocMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableMonHoc);

        txtsotiet_lt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsotiet_ltActionPerformed(evt);
            }
        });

        txtmabomon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmabomonActionPerformed(evt);
            }
        });

        lbltenmon.setText("Tên môn:");

        txtsotiet_th.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsotiet_thActionPerformed(evt);
            }
        });

        lblmamon.setText("Mã môn:");

        lbltieude.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbltieude.setForeground(new java.awt.Color(102, 204, 255));
        lbltieude.setText("Danh sách thông tin các môn học");

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addComponent(lbltieude)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMainLayout.createSequentialGroup()
                                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(lbltenmon, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(lblmamon, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(lblsotin, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtmamon, javax.swing.GroupLayout.DEFAULT_SIZE, 223, Short.MAX_VALUE)
                                            .addComponent(txttenmon)
                                            .addComponent(txtsotin))
                                        .addGap(51, 51, 51))
                                    .addGroup(panelMainLayout.createSequentialGroup()
                                        .addComponent(btnthem)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnsua)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnxoa)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnxem)
                                        .addGap(31, 31, 31)))
                                .addGap(113, 113, 113)
                                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(panelMainLayout.createSequentialGroup()
                                        .addComponent(txttim)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btntim))
                                    .addGroup(panelMainLayout.createSequentialGroup()
                                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblsotiet_th, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblmabomon, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblsotiet_lt, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txtsotiet_th, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtsotiet_lt, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtmabomon, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addGap(22, 22, 22))))
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtmamon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblmamon, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addComponent(txttenmon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtsotin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addComponent(lbltenmon, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblsotin, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblsotiet_lt, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtsotiet_lt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblsotiet_th, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtsotiet_th, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblmabomon, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtmabomon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)))
                .addGap(18, 18, 18)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnthem)
                    .addComponent(btnsua)
                    .addComponent(btnxoa)
                    .addComponent(btnxem)
                    .addComponent(txttim, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btntim))
                .addGap(18, 18, 18)
                .addComponent(lbltieude)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnthemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthemActionPerformed
        // TODO add your handling code here:
        if (!kiemTraMonHoc(true)) return;

        try {
            SubjectModel mh = new SubjectModel();
            mh.setMaMon(txtmamon.getText().trim());
            mh.setTenMon(txttenmon.getText().trim());
            mh.setSoTinChi(Integer.parseInt(txtsotin.getText()));
            mh.setSoTietLT(Integer.parseInt(txtsotiet_lt.getText()));
            mh.setSoTietTH(Integer.parseInt(txtsotiet_th.getText()));
            mh.setMaBoMon(txtmabomon.getText().trim());

            if (dal.insert(mh)) {
                JOptionPane.showMessageDialog(this, "✅ Thêm thành công!");
                loadAllSubjects();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Thêm thất bại!");
            }
        } catch (HeadlessException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❌ Lỗi khi thêm môn học: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnthemActionPerformed

    private void txtsotinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsotinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsotinActionPerformed

    private void btnsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsuaActionPerformed
        // TODO add your handling code here:
        if (!kiemTraMonHoc(false)) return;
        if (!Validator.checkMonHocExists(txtmamon.getText(), dal)) return;

        try {
            SubjectModel mh = new SubjectModel();
            mh.setMaMon(txtmamon.getText().trim());
            mh.setTenMon(txttenmon.getText().trim());
            mh.setSoTinChi(Integer.parseInt(txtsotin.getText()));
            mh.setSoTietLT(Integer.parseInt(txtsotiet_lt.getText())); 
            mh.setSoTietTH(Integer.parseInt(txtsotiet_th.getText()));
            mh.setMaBoMon(txtmabomon.getText().trim());

            if (dal.update(mh)) {
                JOptionPane.showMessageDialog(this, "✅ Cập nhật thành công!");
                loadAllSubjects();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Cập nhật thất bại!");
            }
        } catch (HeadlessException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❌ Lỗi khi cập nhật môn học: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnsuaActionPerformed

    private void txtmamonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmamonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmamonActionPerformed

    private void btnxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoaActionPerformed
        // TODO add your handling code here:
        if (!Validator.checkMonHocExists(txtmamon.getText(), dal)) return;

        int result = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn xóa môn học này?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            if (dal.delete(txtmamon.getText().trim())) {
                JOptionPane.showMessageDialog(this, "🗑️ Xóa thành công!");
                loadAllSubjects();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Xóa thất bại!");
            }
        }
    }//GEN-LAST:event_btnxoaActionPerformed

    private void txttenmonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttenmonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttenmonActionPerformed

    private void btntimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntimActionPerformed
        // TODO add your handling code here:
        List<SubjectModel> results = dal.search(txttim.getText().trim());
        loadSubjectsToTable(results);
    }//GEN-LAST:event_btntimActionPerformed

    private void btnxemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxemActionPerformed
        // TODO add your handling code here:
        loadAllSubjects();
    }//GEN-LAST:event_btnxemActionPerformed

    private void txttimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttimActionPerformed

    private void txtsotiet_ltActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsotiet_ltActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsotiet_ltActionPerformed

    private void txtmabomonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmabomonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmabomonActionPerformed

    private void txtsotiet_thActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsotiet_thActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsotiet_thActionPerformed

    private void tableMonHocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMonHocMouseClicked
        // TODO add your handling code here:
        int row = tableMonHoc.getSelectedRow();
        if (row >= 0) {
            txtmamon.setText(tableMonHoc.getValueAt(row, 0).toString());
            txttenmon.setText(tableMonHoc.getValueAt(row, 1).toString());
            txtsotin.setText(tableMonHoc.getValueAt(row, 2).toString());
            txtsotiet_lt.setText(tableMonHoc.getValueAt(row, 3).toString());
            txtsotiet_th.setText(tableMonHoc.getValueAt(row, 4).toString());
            txtmabomon.setText(tableMonHoc.getValueAt(row, 5).toString());
        }
    }//GEN-LAST:event_tableMonHocMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnsua;
    private javax.swing.JButton btnthem;
    private javax.swing.JButton btntim;
    private javax.swing.JButton btnxem;
    private javax.swing.JButton btnxoa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblmabomon;
    private javax.swing.JLabel lblmamon;
    private javax.swing.JLabel lblsotiet_lt;
    private javax.swing.JLabel lblsotiet_th;
    private javax.swing.JLabel lblsotin;
    private javax.swing.JLabel lbltenmon;
    private javax.swing.JLabel lbltieude;
    private javax.swing.JPanel panelMain;
    private javax.swing.JTable tableMonHoc;
    private javax.swing.JTextField txtmabomon;
    private javax.swing.JTextField txtmamon;
    private javax.swing.JTextField txtsotiet_lt;
    private javax.swing.JTextField txtsotiet_th;
    private javax.swing.JTextField txtsotin;
    private javax.swing.JTextField txttenmon;
    private javax.swing.JTextField txttim;
    // End of variables declaration//GEN-END:variables
}
