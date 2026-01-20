package view.panel;

import model.TeacherModel;
import services.TeacherService;

import view.dlgEditAddTeacher; 

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ADTeachers extends javax.swing.JPanel {
    
    private TeacherService teacherService;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    
    public ADTeachers() {
        initComponents();
        initCustomLogic();
    }
    
    private void initCustomLogic() {
        teacherService = new TeacherService();

        String[] columnNames = {
            "Mã GV", "Họ tên", "Giới tính", "Bộ môn", 
            "Email", "Điện thoại", "Sửa", "Xóa"
        };

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        dgvGiangVien.setModel(tableModel);
        dgvGiangVien.setRowHeight(30);

        ButtonRenderer btnRenderer = new ButtonRenderer();
        dgvGiangVien.getColumnModel().getColumn(6).setCellRenderer(btnRenderer);
        dgvGiangVien.getColumnModel().getColumn(7).setCellRenderer(btnRenderer);
        dgvGiangVien.getColumnModel().getColumn(6).setMaxWidth(60);
        dgvGiangVien.getColumnModel().getColumn(7).setMaxWidth(60);

        sorter = new TableRowSorter<>(tableModel);
        dgvGiangVien.setRowSorter(sorter);

        loadData();

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { search(); }
            @Override
            public void removeUpdate(DocumentEvent e) { search(); }
            @Override
            public void changedUpdate(DocumentEvent e) { search(); }
        });

        dgvGiangVien.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleTableClick(e);
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0); 
        List<TeacherModel> list = teacherService.getAllTeachers();

        if (list != null) {
            for (TeacherModel gv : list) {
                tableModel.addRow(new Object[]{
                    gv.getMaGV(),
                    gv.getHoTen(),
                    gv.getGioiTinh(),
                    gv.getTenBoMon(), 
                    gv.getEmail(),
                    gv.getSoDienThoai(),
                    "Sửa",
                    "Xóa"
                });
            }
        }
    }

    private void search() {
        String text = txtSearch.getText().trim();
        if (text.isEmpty() || text.equals("Search")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1));
        }
    }

    private void handleTableClick(MouseEvent e) {
        int row = dgvGiangVien.rowAtPoint(e.getPoint());
        int col = dgvGiangVien.columnAtPoint(e.getPoint());

        if (row >= 0) {
            int modelRow = dgvGiangVien.convertRowIndexToModel(row);
            String maGV = tableModel.getValueAt(modelRow, 0).toString();

            if (col == 6) {
                JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
                dlgEditAddTeacher dialog = new dlgEditAddTeacher(parent, true, maGV);
                dialog.setLocationRelativeTo(parent);
                dialog.setVisible(true);
                
                if (dialog.isSaved) {
                    loadData(); 
                }
            } 
            else if (col == 7) {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Bạn có chắc muốn xóa giảng viên " + maGV + "?",
                        "Xác nhận xóa",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        teacherService.deleteTeacher(maGV);
                        loadData(); 
                        JOptionPane.showMessageDialog(this, "Đã xóa thành công!");
                    } catch (HeadlessException ex) {
                        JOptionPane.showMessageDialog(this, 
                            "Lỗi khi xóa: " + ex.getMessage() + "\n(Giảng viên có thể đang dạy lớp học phần).",
                            "Lỗi", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
    }

    class ButtonRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JButton btn = new JButton(value != null ? value.toString() : "");
            
            if (column == 7) { 
                btn.setBackground(new Color(220, 53, 69));
                btn.setForeground(Color.WHITE);
            } else { 
                btn.setBackground(new Color(40, 167, 69));
                btn.setForeground(Color.WHITE);
            }
            return btn;
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        panelMain = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        dgvGiangVien = new javax.swing.JTable();
        txtThongkeKQ = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(800, 540));

        dgvGiangVien.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(dgvGiangVien);

        txtThongkeKQ.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtThongkeKQ.setForeground(new java.awt.Color(94, 148, 255));
        txtThongkeKQ.setText("Quản lý giảng viên");

        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSearch.setForeground(new java.awt.Color(204, 204, 204));
        txtSearch.setText("Search");
        txtSearch.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        btnThem.setBackground(new java.awt.Color(94, 148, 255));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm giảng viên");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMainLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtThongkeKQ)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 564, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(btnThem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 768, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17))
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMainLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(txtThongkeKQ, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThem, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 445, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 550, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        // TODO add your handling code here:
        JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
        dlgEditAddTeacher dialog = new dlgEditAddTeacher(parent, true, null);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
        
        if (dialog.isSaved) {
            loadData();
        }
    }//GEN-LAST:event_btnThemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnThem;
    private javax.swing.JTable dgvGiangVien;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel txtThongkeKQ;
    // End of variables declaration//GEN-END:variables
}
