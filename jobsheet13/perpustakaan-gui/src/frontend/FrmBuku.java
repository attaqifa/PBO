package frontend;

import backend.Buku;
import backend.Kategori;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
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

public class FrmBuku extends JFrame {
    public FrmBuku() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanCmbKategori();
        tampilkanData();
        kosongkanForm();
    }

    public void tampilkanCmbKategori() {
        DefaultComboBoxModel<Kategori> model = new DefaultComboBoxModel<>();
        new Kategori().getAll().forEach(model::addElement);
        cmbKategori.setModel(model);
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        cmbKategori.setSelectedIndex(cmbKategori.getItemCount() == 0 ? -1 : 0);
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
        txtJudul.requestFocusInWindow();
    }

    private void tampilkan(ArrayList<Buku> list) {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Buku data : list) {
            model.addRow(new Object[]{data.getIdbuku(), data.getKategori().getNama(), data.getJudul(),
                data.getPenulis(), data.getPenerbit()});
        }
        tblBuku.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Buku().getAll());
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        String nilai = txtJudul.getText().trim();
        if (nilai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul buku wajib diisi.");
            txtJudul.requestFocusInWindow();
            return;
        }

        Kategori kategori = (Kategori) cmbKategori.getSelectedItem();
        if (kategori == null) {
            JOptionPane.showMessageDialog(this, "Pilih kategori buku terlebih dahulu.");
            return;
        }

        Buku data = new Buku();
        data.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        data.setKategori(kategori);
        data.setJudul(nilai);
        data.setPenerbit(txtPenerbit.getText());
        data.setPenulis(txtPenulis.getText());
        data.save();

        txtIdBuku.setText(String.valueOf(data.getIdbuku()));
        tampilkanData();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahBaruActionPerformed
        kosongkanForm();
        tblBuku.clearSelection();
    }//GEN-LAST:event_btnTambahBaruActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        tampilkan(new Buku().search(txtCari.getText()));
    }//GEN-LAST:event_btnCariActionPerformed

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBukuMouseClicked
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            return;
        }
        int id = (int) tblBuku.getValueAt(row, 0);
        Buku buku = new Buku().getById(id);
        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        cmbKategori.setSelectedItem(buku.getKategori());
        txtJudul.setText(buku.getJudul());
        txtPenerbit.setText(buku.getPenerbit());
        txtPenulis.setText(buku.getPenulis());
    }//GEN-LAST:event_tblBukuMouseClicked

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) tblBuku.getValueAt(row, 0);
        new Buku().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }//GEN-LAST:event_btnHapusActionPerformed

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmBuku().setVisible(true));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        jLabel3 = new JLabel();
        jLabel4 = new JLabel();
        jLabel5 = new JLabel();
        txtIdBuku = new JTextField();
        cmbKategori = new JComboBox<>();
        txtJudul = new JTextField();
        txtPenerbit = new JTextField();
        txtPenulis = new JTextField();
        btnSimpan = new JButton();
        btnTambahBaru = new JButton();
        btnHapus = new JButton();
        btnCari = new JButton();
        txtCari = new JTextField();
        jScrollPane1 = new JScrollPane();
        tblBuku = new JTable();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Data Buku");

        jLabel1.setText("ID Buku");
        jLabel2.setText("Kategori");
        jLabel3.setText("Judul");
        jLabel4.setText("Penerbit");
        jLabel5.setText("Penulis");
        txtIdBuku.setEnabled(false);
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnTambahBaru.setText("Tambah Baru");
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblBuku.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblBukuMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBuku);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(18)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(txtIdBuku, GroupLayout.PREFERRED_SIZE, 70, GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbKategori, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtJudul, GroupLayout.PREFERRED_SIZE, 340, Short.MAX_VALUE)
                            .addComponent(txtPenerbit, GroupLayout.PREFERRED_SIZE, 280, Short.MAX_VALUE)
                            .addComponent(txtPenulis, GroupLayout.PREFERRED_SIZE, 280, Short.MAX_VALUE)))
                    .addComponent(btnSimpan)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambahBaru)
                        .addGap(8)
                        .addComponent(btnHapus)
                        .addGap(18)
                        .addComponent(txtCari, GroupLayout.PREFERRED_SIZE, 150, Short.MAX_VALUE)
                        .addGap(8)
                        .addComponent(btnCari))
                    .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 550, Short.MAX_VALUE))
                .addContainerGap());
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIdBuku))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbKategori))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtJudul))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtPenerbit))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtPenulis))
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
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JTextField txtIdBuku;
    private JComboBox<Kategori> cmbKategori;
    private JTextField txtJudul;
    private JTextField txtPenerbit;
    private JTextField txtPenulis;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JButton btnCari;
    private JTextField txtCari;
    private JScrollPane jScrollPane1;
    private JTable tblBuku;
    // End of variables declaration//GEN-END:variables
}
