package view.panel;

import java.awt.Color;
import java.awt.Component;
import java.awt.HeadlessException;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import services.UserService;
import model.UserAccountModel;

public class ADAccount extends javax.swing.JPanel {
    
    private UserService userService;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    
    public ADAccount() {
        initComponents();
        initCustomLogic();
    }
    
    private void initCustomLogic() {
        userService = new UserService();

        String[] columnNames = {"Mã TK", "Tên hiển thị", "Vai trò", "Trạng thái", "Reset Mật khẩu", "Khóa/Mở", "Xóa vĩnh viễn"
        };

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        dgvTaiKhoan.setModel(tableModel);
        dgvTaiKhoan.setRowHeight(35); 

        sorter = new TableRowSorter<>(tableModel);
        dgvTaiKhoan.setRowSorter(sorter);

        ButtonRenderer btnRenderer = new ButtonRenderer();
        dgvTaiKhoan.getColumnModel().getColumn(4).setCellRenderer(btnRenderer); 
        dgvTaiKhoan.getColumnModel().getColumn(5).setCellRenderer(btnRenderer); 
        dgvTaiKhoan.getColumnModel().getColumn(6).setCellRenderer(btnRenderer); 

        loadData();
        setupSearchField();

        dgvTaiKhoan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleTableClick(e);
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0); 
        List<UserAccountModel> list = userService.getAllUsers(); 
        
        if (list != null) {
            for (UserAccountModel user : list) {
                tableModel.addRow(new Object[]{
                    user.getUserId(),
                    user.getDisplayName(),
                    user.getRole(),
                    user.getStatus(),
                    "Reset",    
                    "Khóa/Mở",  
                    "Xóa"       
                });
            }
        }
    }

    private void setupSearchField() {
        txtTimKiem.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtTimKiem.getText().equals("Search")) {
                    txtTimKiem.setText("");
                    txtTimKiem.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (txtTimKiem.getText().isEmpty()) {
                    txtTimKiem.setText("Search");
                    txtTimKiem.setForeground(new Color(204, 204, 204));
                }
            }
        });

        txtTimKiem.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { search(); }
            @Override
            public void removeUpdate(DocumentEvent e) { search(); }
            @Override
            public void changedUpdate(DocumentEvent e) { search(); }
        });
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
        int row = dgvTaiKhoan.rowAtPoint(e.getPoint());
        int col = dgvTaiKhoan.columnAtPoint(e.getPoint());

        if (row >= 0 && col >= 4) { 
            int modelRow = dgvTaiKhoan.convertRowIndexToModel(row);

            String userId = tableModel.getValueAt(modelRow, 0).toString();
            String currentStatus = tableModel.getValueAt(modelRow, 3).toString();

            try {
                switch (col) {
                    case 4 -> {
                        String newPass = JOptionPane.showInputDialog(this,
                                "Nhập mật khẩu mới cho: " + userId, "Reset Mật Khẩu", JOptionPane.QUESTION_MESSAGE);
                        if (newPass != null && !newPass.trim().isEmpty()) {
                            userService.resetPassword(userId, newPass);
                            JOptionPane.showMessageDialog(this, "Đã reset mật khẩu thành công!");
                        }
                    }
                    case 5 ->                         {
                            String action = currentStatus.equalsIgnoreCase("Hoạt động") ? "khóa" : "mở khóa";
                            int confirm = JOptionPane.showConfirmDialog(this,
                                    "Bạn có chắc muốn " + action + " tài khoản " + userId + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
                            if (confirm == JOptionPane.YES_OPTION) {
                                userService.toggleLockUser(userId);
                                loadData();
                            }                              }
                    case 6 ->                         {
                            int confirm = JOptionPane.showConfirmDialog(this,
                                    "CẢNH BÁO: Xóa tài khoản " + userId + " sẽ xóa toàn bộ dữ liệu liên quan!\nTiếp tục?",
                                    "Xóa Vĩnh Viễn", JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);
                            if (confirm == JOptionPane.YES_OPTION) {
                                userService.deleteUserAndProfile(userId);
                                loadData();
                            }                              }
                    default -> {
                    }
                }
            } catch (HeadlessException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        }
    }

    class ButtonRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JButton btn = new JButton(value != null ? value.toString() : "");
            
            switch (column) {
                case 6 -> {
                    btn.setBackground(new Color(255, 102, 102));
                    btn.setForeground(Color.WHITE);
                }
                case 5 -> {
                    btn.setBackground(new Color(255, 204, 102));
                    btn.setForeground(Color.BLACK);
                }
                default -> {
                    btn.setBackground(UIManager.getColor("Button.background"));
                    btn.setForeground(Color.BLACK);
                }
            }
            return btn;
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        dgvTaiKhoan = new javax.swing.JTable();
        txtThongkeKQ = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(800, 540));

        dgvTaiKhoan.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(dgvTaiKhoan);

        txtThongkeKQ.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtThongkeKQ.setForeground(new java.awt.Color(94, 148, 255));
        txtThongkeKQ.setText("Quản lý tài khoản");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(204, 204, 204));
        txtTimKiem.setText("Search");
        txtTimKiem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addComponent(txtThongkeKQ)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 773, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 15, Short.MAX_VALUE))
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtThongkeKQ, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtTimKiem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 478, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable dgvTaiKhoan;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JLabel txtThongkeKQ;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
