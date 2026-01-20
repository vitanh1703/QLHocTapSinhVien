package view.panel;

import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.ComboBoxItem;
import services.ClassService;

public class GVBomonday extends javax.swing.JPanel {
    
    private final ClassService classService;
    private final String magv;
    
    public GVBomonday(String maGV) {
        initComponents();
        this.magv = maGV;
        this.classService = new ClassService();

        configTable();
        
        loadComboBoxHocKy();
        setupEvents();
    }
    private void configTable() {
        tableBomonday.setRowHeight(25);
        tableBomonday.getTableHeader().setReorderingAllowed(false);
        if (tableBomonday.getColumnCount() >= 3) {
            tableBomonday.getColumnModel().getColumn(0).setPreferredWidth(100);
            tableBomonday.getColumnModel().getColumn(1).setPreferredWidth(300);
            tableBomonday.getColumnModel().getColumn(2).setPreferredWidth(80);
        }
    }

    private void setupEvents() {
        ComboboxHKBomon.addActionListener(this::ComboboxHKBomonActionPerformed);
    }

    private void loadComboBoxHocKy() {
        ActionListener[] listeners = ComboboxHKBomon.getActionListeners();
        for (ActionListener l : listeners) ComboboxHKBomon.removeActionListener(l);
        DefaultComboBoxModel<ComboBoxItem> model = classService.getHocKy(magv);
        ComboboxHKBomon.setModel(model);
        ComboboxHKBomon.setSelectedIndex(-1); 
        for (ActionListener l : listeners) ComboboxHKBomon.addActionListener(l);
    }
    
    private void loadMonHocDaDay(String hocKy) {
        try {
            DefaultTableModel model = classService.getMonHocDaDay(magv, hocKy);
            tableBomonday.setModel(model);

            if (tableBomonday.getColumnCount() >= 3) {
                tableBomonday.getColumnModel().getColumn(0).setPreferredWidth(100); 
                tableBomonday.getColumnModel().getColumn(1).setPreferredWidth(300); 
                tableBomonday.getColumnModel().getColumn(2).setPreferredWidth(80); 
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        txtBoMonDay = new javax.swing.JLabel();
        sepBomonday = new javax.swing.JSeparator();
        ComboboxHKBomon = new javax.swing.JComboBox<>();
        scpnBangBomonday = new javax.swing.JScrollPane();
        tableBomonday = new javax.swing.JTable();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        txtBoMonDay.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtBoMonDay.setForeground(new java.awt.Color(94, 148, 255));
        txtBoMonDay.setText("Bộ môn dạy");
        txtBoMonDay.setName("Bộ môn dạy"); // NOI18N

        ComboboxHKBomon.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        ComboboxHKBomon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboboxHKBomonActionPerformed(evt);
            }
        });

        tableBomonday.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã Lớp HP", "Tên môn học", "Số TC"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scpnBangBomonday.setViewportView(tableBomonday);

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scpnBangBomonday, javax.swing.GroupLayout.DEFAULT_SIZE, 638, Short.MAX_VALUE)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sepBomonday, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBoMonDay)
                            .addComponent(ComboboxHKBomon, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtBoMonDay)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sepBomonday, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ComboboxHKBomon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scpnBangBomonday, javax.swing.GroupLayout.DEFAULT_SIZE, 345, Short.MAX_VALUE)
                .addGap(15, 15, 15))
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

    private void ComboboxHKBomonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboboxHKBomonActionPerformed
        // TODO add your handling code here:
        ComboBoxItem selected = (ComboBoxItem) ComboboxHKBomon.getSelectedItem();
        if (selected != null) {
            String hocKy = selected.getValue();
            loadMonHocDaDay(hocKy);
        } else {
            tableBomonday.setModel(new DefaultTableModel());
        }
    }//GEN-LAST:event_ComboboxHKBomonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<ComboBoxItem> ComboboxHKBomon;
    private javax.swing.JPanel panelMain;
    private javax.swing.JScrollPane scpnBangBomonday;
    private javax.swing.JSeparator sepBomonday;
    private javax.swing.JTable tableBomonday;
    private javax.swing.JLabel txtBoMonDay;
    // End of variables declaration//GEN-END:variables
}
