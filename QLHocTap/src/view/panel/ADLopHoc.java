package view.panel;

import java.awt.HeadlessException;
import javax.swing.*;
import java.util.List;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

import services.ClassService;
import model.ClassModel;
import utilities.Validator;

public class ADLopHoc extends javax.swing.JPanel {
    
    ClassService dal = new ClassService();
    public ADLopHoc() {
        initComponents();
        loadAllClass();
    }
    
    private void loadAllClass() {
        try {
            ClassService service = new ClassService();
            List<ClassModel> list = service.getAll();

            Vector<String> columnNames = new Vector<>();
            columnNames.add("Mã lớp HP");
            columnNames.add("Mã môn");
            columnNames.add("Mã GV");
            columnNames.add("Số tín");
            columnNames.add("Học kỳ - Niên học");

            DefaultTableModel model = new DefaultTableModel(columnNames, 0);

            for (ClassModel lop : list) {
                Vector<Object> row = new Vector<>();
                row.add(lop.getMaLopHP());
                row.add(lop.getMaMon());
                row.add(lop.getMaGV());
                row.add(lop.getSoTinChi());
                row.add(lop.getHocKy_NienHoc());
                model.addRow(row);
            }

            tableLopHoc.setModel(model);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách lớp học: " + ex.getMessage());
        }
    }
    
    private boolean kiemTraLopHocPhan(boolean isInsert) {
        if (!Validator.validateLopHocPhan(
                txtmalophp.getText(),
                txtmamon.getText(),
                txtmagv.getText(),
                txtsotin.getText(),
                txthocki_nienki.getText())) {
            return false;
        }

        if (isInsert && Validator.isDuplicateLopHocPhan(txtmalophp.getText(), dal.getAll())) {
            JOptionPane.showMessageDialog(this, "❌ Mã lớp học phần đã tồn tại!");
            return false;
        }

        return true;
    }
    
    private void loadClassesToTable(List<ClassModel> list) {
        Vector<String> columnNames = new Vector<>();
        columnNames.add("Mã lớp HP");
        columnNames.add("Mã môn");
        columnNames.add("Mã GV");
        columnNames.add("Số tín");
        columnNames.add("Học kỳ - Niên học");

        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (ClassModel lop : list) {
            Vector<Object> row = new Vector<>();
            row.add(lop.getMaLopHP());
            row.add(lop.getMaMon());
            row.add(lop.getMaGV());
            row.add(lop.getSoTinChi());
            row.add(lop.getHocKy_NienHoc());
            model.addRow(row);
        }

        tableLopHoc.setModel(model);
    }   
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        lblmagv = new javax.swing.JLabel();
        lblmamon = new javax.swing.JLabel();
        btnthem = new javax.swing.JButton();
        lblsotin = new javax.swing.JLabel();
        btnsua = new javax.swing.JButton();
        lblmalop = new javax.swing.JLabel();
        btnxoa = new javax.swing.JButton();
        txtsotin = new javax.swing.JTextField();
        btnxem = new javax.swing.JButton();
        txtmalophp = new javax.swing.JTextField();
        btntim = new javax.swing.JButton();
        txtmamon = new javax.swing.JTextField();
        txttim = new javax.swing.JTextField();
        txthocki_nienki = new javax.swing.JTextField();
        txtmagv = new javax.swing.JTextField();
        lbltieude = new javax.swing.JLabel();
        lblhocki_nienki = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableLopHoc = new javax.swing.JTable();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(800, 540));

        lblmagv.setText("Mã giảng viên:");
        lblmagv.setMaximumSize(new java.awt.Dimension(48, 16));
        lblmagv.setMinimumSize(new java.awt.Dimension(48, 48));

        lblmamon.setText("Mã môn:");
        lblmamon.setMinimumSize(new java.awt.Dimension(48, 48));

        btnthem.setBackground(new java.awt.Color(94, 148, 255));
        btnthem.setForeground(new java.awt.Color(255, 255, 255));
        btnthem.setText("Thêm");
        btnthem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnthemActionPerformed(evt);
            }
        });

        lblsotin.setText("Số tín:");
        lblsotin.setMaximumSize(new java.awt.Dimension(48, 16));
        lblsotin.setMinimumSize(new java.awt.Dimension(48, 48));

        btnsua.setBackground(new java.awt.Color(94, 148, 255));
        btnsua.setForeground(new java.awt.Color(255, 255, 255));
        btnsua.setText("Sửa");
        btnsua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsuaActionPerformed(evt);
            }
        });

        lblmalop.setText("Mã lớp học phần:");
        lblmalop.setMaximumSize(new java.awt.Dimension(48, 16));
        lblmalop.setMinimumSize(new java.awt.Dimension(48, 48));

        btnxoa.setBackground(new java.awt.Color(94, 148, 255));
        btnxoa.setForeground(new java.awt.Color(255, 255, 255));
        btnxoa.setText("Xóa");
        btnxoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnxoaActionPerformed(evt);
            }
        });

        txtsotin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsotinActionPerformed(evt);
            }
        });

        btnxem.setBackground(new java.awt.Color(94, 148, 255));
        btnxem.setForeground(new java.awt.Color(255, 255, 255));
        btnxem.setText("Xem");
        btnxem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnxemActionPerformed(evt);
            }
        });

        txtmalophp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmalophpActionPerformed(evt);
            }
        });

        btntim.setText("Tìm");
        btntim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btntimActionPerformed(evt);
            }
        });

        txtmamon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmamonActionPerformed(evt);
            }
        });

        txttim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttimActionPerformed(evt);
            }
        });

        txthocki_nienki.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txthocki_nienkiActionPerformed(evt);
            }
        });

        txtmagv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmagvActionPerformed(evt);
            }
        });

        lbltieude.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbltieude.setForeground(new java.awt.Color(102, 204, 255));
        lbltieude.setText("Danh sách thông tin các lớp học phần");

        lblhocki_nienki.setText("Học kì_niên kì:");
        lblhocki_nienki.setMaximumSize(new java.awt.Dimension(48, 16));
        lblhocki_nienki.setMinimumSize(new java.awt.Dimension(48, 48));

        tableLopHoc.setModel(new javax.swing.table.DefaultTableModel(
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
        tableLopHoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableLopHocMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableLopHoc);

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbltieude)
                    .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(panelMainLayout.createSequentialGroup()
                            .addComponent(btnthem)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnsua)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnxoa)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnxem)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txttim, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btntim))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 768, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(panelMainLayout.createSequentialGroup()
                            .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblmagv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblmalop, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblmamon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(18, 18, 18)
                            .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtmalophp, javax.swing.GroupLayout.DEFAULT_SIZE, 235, Short.MAX_VALUE)
                                .addComponent(txtmamon)
                                .addComponent(txtmagv))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblhocki_nienki, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblsotin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtsotin, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                                .addComponent(txthocki_nienki)))))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtsotin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblsotin, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblmalop, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtmalophp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblmamon, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtmamon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblhocki_nienki, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txthocki_nienki, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblmagv, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtmagv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnthem)
                    .addComponent(btnsua)
                    .addComponent(btnxoa)
                    .addComponent(btnxem)
                    .addComponent(btntim)
                    .addComponent(txttim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbltieude)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67))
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
        if (!kiemTraLopHocPhan(true)) return;

        try {
            ClassModel lop = new ClassModel();
            lop.setMaLopHP(txtmalophp.getText().trim());
            lop.setMaMon(txtmamon.getText().trim());
            lop.setMaGV(txtmagv.getText().trim());
            lop.setSoTinChi(Integer.parseInt(txtsotin.getText().trim()));
            lop.setHocKy_NienHoc(txthocki_nienki.getText().trim());

            if (dal.insert(lop)) {
                JOptionPane.showMessageDialog(this, "✅ Thêm lớp học phần thành công!");
                loadAllClass();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Thêm thất bại!");
            }
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Lỗi khi thêm lớp học phần: " + e.getMessage());
        }
    }//GEN-LAST:event_btnthemActionPerformed

    private void btnsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsuaActionPerformed
        // TODO add your handling code here:
        if (!kiemTraLopHocPhan(false)) return;
        if (!Validator.checkLopHocPhanExists(txtmalophp.getText(), dal)) return;

        try {
            ClassModel lop = new ClassModel();
            lop.setMaLopHP(txtmalophp.getText().trim());
            lop.setMaMon(txtmamon.getText().trim());
            lop.setMaGV(txtmagv.getText().trim());
            lop.setSoTinChi(Integer.parseInt(txtsotin.getText().trim()));
            lop.setHocKy_NienHoc(txthocki_nienki.getText().trim());

            if (dal.update(lop)) {
                JOptionPane.showMessageDialog(this, "✅ Cập nhật thành công!");
                loadAllClass();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Cập nhật thất bại!");
            }
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Lỗi khi cập nhật lớp học phần: " + e.getMessage());
        }
    }//GEN-LAST:event_btnsuaActionPerformed

    private void btnxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoaActionPerformed
        // TODO add your handling code here:
        String ma = txtmalophp.getText().trim();

        if (!Validator.checkLopHocPhanExists(ma, dal)) return;

        int result = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn xóa lớp học phần này?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            try {
                if (dal.delete(ma)) {
                    JOptionPane.showMessageDialog(this, "🗑️ Xóa thành công!");
                    loadAllClass();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Xóa thất bại!");
                }
            } catch (HeadlessException e) {
                JOptionPane.showMessageDialog(this, "❌ Lỗi khi xóa lớp học phần: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Hành động xóa đã bị hủy.");
        }
    }//GEN-LAST:event_btnxoaActionPerformed

    private void txtsotinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsotinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsotinActionPerformed

    private void btnxemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxemActionPerformed
        // TODO add your handling code here:
        loadAllClass();
    }//GEN-LAST:event_btnxemActionPerformed

    private void txtmalophpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmalophpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmalophpActionPerformed

    private void btntimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntimActionPerformed
        // TODO add your handling code here:
        String keyword = txttim.getText().trim();
        List<ClassModel> result = dal.search(keyword);
        loadClassesToTable(result);
    }//GEN-LAST:event_btntimActionPerformed

    private void txtmamonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmamonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmamonActionPerformed

    private void txttimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttimActionPerformed

    private void txthocki_nienkiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txthocki_nienkiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txthocki_nienkiActionPerformed

    private void txtmagvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmagvActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmagvActionPerformed

    private void tableLopHocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableLopHocMouseClicked
        // TODO add your handling code here:
        int row = tableLopHoc.getSelectedRow();
        if (row >= 0) {
            txtmalophp.setText(tableLopHoc.getValueAt(row, 0).toString());
            txtmamon.setText(tableLopHoc.getValueAt(row, 1).toString());
            txtmagv.setText(tableLopHoc.getValueAt(row, 2).toString());
            txtsotin.setText(tableLopHoc.getValueAt(row, 3).toString());
            txthocki_nienki.setText(tableLopHoc.getValueAt(row, 4).toString());
        }
    }//GEN-LAST:event_tableLopHocMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnsua;
    private javax.swing.JButton btnthem;
    private javax.swing.JButton btntim;
    private javax.swing.JButton btnxem;
    private javax.swing.JButton btnxoa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblhocki_nienki;
    private javax.swing.JLabel lblmagv;
    private javax.swing.JLabel lblmalop;
    private javax.swing.JLabel lblmamon;
    private javax.swing.JLabel lblsotin;
    private javax.swing.JLabel lbltieude;
    private javax.swing.JPanel panelMain;
    private javax.swing.JTable tableLopHoc;
    private javax.swing.JTextField txthocki_nienki;
    private javax.swing.JTextField txtmagv;
    private javax.swing.JTextField txtmalophp;
    private javax.swing.JTextField txtmamon;
    private javax.swing.JTextField txtsotin;
    private javax.swing.JTextField txttim;
    // End of variables declaration//GEN-END:variables
}
