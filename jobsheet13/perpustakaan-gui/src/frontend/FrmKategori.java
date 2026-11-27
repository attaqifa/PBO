package frontend;

import backend.Kategori;
import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmKategori extends JFrame {
    public FrmKategori() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanData();
        kosongkanForm();
    }

    public void kosongkanForm() {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
        txtNama.requestFocusInWindow();
    }

    private void tampilkan(ArrayList<Kategori> list) {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Kategori data : list) {
            model.addRow(new Object[]{data.getIdkategori(), data.getNama(), data.getKeterangan()});
        }
        tblKategori.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Kategori().getAll());
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        String nilai = txtNama.getText().trim();
        if (nilai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi.");
            txtNama.requestFocusInWindow();
            return;
        }

        Kategori data = new Kategori();
        data.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
        data.setNama(nilai);
        data.setKeterangan(txtKeterangan.getText());
        data.save();

        txtIdKategori.setText(String.valueOf(data.getIdkategori()));
        tampilkanData();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahBaruActionPerformed
        kosongkanForm();
        tblKategori.clearSelection();
    }//GEN-LAST:event_btnTambahBaruActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        tampilkan(new Kategori().search(txtCari.getText()));
    }//GEN-LAST:event_btnCariActionPerformed

    private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKategoriMouseClicked
        int row = tblKategori.getSelectedRow();
        if (row < 0) {
            return;
        }
        txtIdKategori.setText(tblKategori.getValueAt(row, 0).toString());
        txtNama.setText(tblKategori.getValueAt(row, 1).toString());
        txtKeterangan.setText(tblKategori.getValueAt(row, 2).toString());
    }//GEN-LAST:event_tblKategoriMouseClicked

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        int row = tblKategori.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) tblKategori.getValueAt(row, 0);
        try {
            new Kategori().getById(id).delete();
        } catch (RuntimeException ex) {
            Throwable sebab = ex.getCause();
            String pesan = ex.getMessage();
            if (sebab instanceof java.sql.SQLException sql && sql.getErrorCode() == 1451) {
                pesan = "Kategori tidak dapat dihapus karena masih dipakai oleh data buku.";
            }
            JOptionPane.showMessageDialog(this, pesan, "Gagal Menghapus", JOptionPane.ERROR_MESSAGE);
            return;
        }
        kosongkanForm();
        tampilkanData();
    }//GEN-LAST:event_btnHapusActionPerformed

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmKategori().setVisible(true));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        jLabel3 = new JLabel();
        txtIdKategori = new JTextField();
        txtNama = new JTextField();
        txtKeterangan = new JTextField();
        btnSimpan = new JButton();
        btnTambahBaru = new JButton();
        btnHapus = new JButton();
        btnCari = new JButton();
        txtCari = new JTextField();
        jScrollPane1 = new JScrollPane();
        tblKategori = new JTable();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Data Kategori");

        jLabel1.setText("ID Kategori");
        jLabel2.setText("Nama Kategori");
        jLabel3.setText("Keterangan");
        txtIdKategori.setEnabled(false);
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnTambahBaru.setText("Tambah Baru");
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblKategori.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblKategoriMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblKategori);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(txtIdKategori, GroupLayout.PREFERRED_SIZE, 70, GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama, GroupLayout.PREFERRED_SIZE, 300, Short.MAX_VALUE)
                            .addComponent(txtKeterangan, GroupLayout.PREFERRED_SIZE, 300, Short.MAX_VALUE)))
                    .addComponent(btnSimpan)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambahBaru)
                        .addGap(8)
                        .addComponent(btnHapus)
                        .addGap(18)
                        .addComponent(txtCari, GroupLayout.PREFERRED_SIZE, 150, Short.MAX_VALUE)
                        .addGap(8)
                        .addComponent(btnCari))
                    .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 480, Short.MAX_VALUE))
                .addContainerGap());
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIdKategori))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNama))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtKeterangan))
                .addGap(8)
                .addComponent(btnSimpan)
                .addGap(10)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambahBaru)
                    .addComponent(btnHapus)
                    .addComponent(txtCari)
                    .addComponent(btnCari))
                .addGap(10)
                .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 165, Short.MAX_VALUE)
                .addContainerGap());
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JTextField txtIdKategori;
    private JTextField txtNama;
    private JTextField txtKeterangan;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JButton btnCari;
    private JTextField txtCari;
    private JScrollPane jScrollPane1;
    private JTable tblKategori;
    // End of variables declaration//GEN-END:variables
}
