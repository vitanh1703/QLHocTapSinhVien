package view.panel;

import java.awt.Color;
import java.awt.Component;
import java.awt.HeadlessException;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import services.StudentService;
import model.StudentModel;
import view.dlgEditAddStudent;

public class ADStudents extends javax.swing.JPanel {
    
    private StudentService studentService;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    
    public ADStudents() {
        initComponents();
        initCustomLogic();
    }
    
    private void initCustomLogic() {
        studentService = new StudentService();

        String[] columnNames = {
            "Mã SV", "Họ tên", "Ngày sinh", "Giới tính", 
            "Điện thoại", "Email", "Mã Lớp", "Sửa", "Xóa"
        };

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        dgvSinhVien.setModel(tableModel);
        dgvSinhVien.setRowHeight(30);   
        
        sorter = new TableRowSorter<>(tableModel);
        dgvSinhVien.setRowSorter(sorter);

        ButtonRenderer btnRenderer = new ButtonRenderer();
        dgvSinhVien.getColumnModel().getColumn(7).setCellRenderer(btnRenderer);
        dgvSinhVien.getColumnModel().getColumn(8).setCellRenderer(btnRenderer); 
        
        dgvSinhVien.getColumnModel().getColumn(7).setMaxWidth(60);
        dgvSinhVien.getColumnModel().getColumn(8).setMaxWidth(60);

        loadData();

        txtTimKiem.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { search(); }
            @Override
            public void removeUpdate(DocumentEvent e) { search(); }
            @Override
            public void changedUpdate(DocumentEvent e) { search(); }
        });

        dgvSinhVien.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleTableClick(e);
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0); 
        List<StudentModel> list = studentService.getAllStudents();
        
        if (list != null) {
            for (StudentModel sv : list) {
                tableModel.addRow(new Object[]{
                    sv.getMaSV(),
                    sv.getHoTen(),
                    sv.getNgaySinh(),
                    sv.getGioiTinh(),
                    sv.getDienThoai(),
                    sv.getEmail(),
                    sv.getMaLop(),
                    "Sửa",
                    "Xóa"  
                });
            }
        }
    }

    private void search() {
        String text = txtTimKiem.getText();
        if (text.trim().isEmpty() || text.equals("Search")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1));
        }
    }

    private void handleTableClick(MouseEvent e) {
        int row = dgvSinhVien.rowAtPoint(e.getPoint());
        int col = dgvSinhVien.columnAtPoint(e.getPoint());

        if (row >= 0) {
            int modelRow = dgvSinhVien.convertRowIndexToModel(row);
            String maSV = tableModel.getValueAt(modelRow, 0).toString();

            if (col == 7) { 
                JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
                dlgEditAddStudent dialog = new dlgEditAddStudent(parentFrame, true, maSV);
                dialog.setLocationRelativeTo(parentFrame);
                dialog.setVisible(true);
                if (dialog.isSaved) {
                    loadData();
                }
            }
            else if (col == 8) {
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Bạn có chắc muốn xóa sinh viên " + maSV + "?", 
                    "Xác nhận xóa", 
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        studentService.deleteStudent(maSV);
                        JOptionPane.showMessageDialog(this, "Đã xóa thành công!");
                        loadData(); 
                    } catch (HeadlessException ex) {
                        JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + ex.getMessage());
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
            
            if (column == 8) { 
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

        panelMain = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        dgvSinhVien = new javax.swing.JTable();
        txtThongkeKQ = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(800, 540));

        dgvSinhVien.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(dgvSinhVien);

        txtThongkeKQ.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtThongkeKQ.setForeground(new java.awt.Color(94, 148, 255));
        txtThongkeKQ.setText("Quản lý sinh viên");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(204, 204, 204));
        txtTimKiem.setText("Search");
        txtTimKiem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        btnThem.setBackground(new java.awt.Color(94, 148, 255));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm sinh viên");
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
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addComponent(txtThongkeKQ)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(txtTimKiem))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThem, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 445, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        // TODO add your handling code here:
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        dlgEditAddStudent dialog = new dlgEditAddStudent(parentFrame, true, null);
        dialog.setLocationRelativeTo(parentFrame); 
        dialog.setVisible(true);
        if (dialog.isSaved) {
            loadData();
        }
    }//GEN-LAST:event_btnThemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnThem;
    private javax.swing.JTable dgvSinhVien;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JLabel txtThongkeKQ;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
