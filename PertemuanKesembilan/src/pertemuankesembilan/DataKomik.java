/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pertemuankesembilan;

/**
 *
 * @author Husain
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import java.io.BufferedReader;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import javax.swing.JFileChooser;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author Husain
 */
public final class DataKomik extends javax.swing.JFrame {

    String koneksi = "jdbc:postgresql://localhost:5432/KuliahPBO";
    String user = "postgres";
    String password = "170206";

    /**
     * Creates new form DataKomik
     */
    public DataKomik() {
        initComponents();
        showTable();
        setLocationRelativeTo(null);    // muncul di tengah layar

    }

    public void showTable() {
        try (Connection conn = DriverManager.getConnection(koneksi, user, password); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM toko_komik_jadoel ORDER BY id")) {

            jTable1.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (SQLException ex) {
            Logger.getLogger(DataKomik.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat data dari database: " + ex.getMessage());
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new DataKomik().setVisible(true);
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton2.setBackground(new java.awt.Color(0, 153, 204));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 204, 0));
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 330, 80, 40));

        jTable1.setBackground(new java.awt.Color(255, 204, 0));
        jTable1.setForeground(new java.awt.Color(0, 153, 204));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Judul", "Pengarang", "Tahun", "Genre"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, -1, 260));

        jButton1.setBackground(new java.awt.Color(0, 153, 204));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 204, 0));
        jButton1.setText("Insert");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 80, 40));

        jButton3.setBackground(new java.awt.Color(0, 153, 204));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 204, 0));
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 330, 80, 40));

        jButton4.setBackground(new java.awt.Color(0, 153, 204));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 204, 0));
        jButton4.setText("Cetak");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 330, 90, 40));

        jButton5.setBackground(new java.awt.Color(0, 153, 204));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 204, 0));
        jButton5.setText("Upload");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 330, 80, 40));

        jLabel6.setBackground(new java.awt.Color(255, 102, 0));
        jLabel6.setFont(new java.awt.Font("Algerian", 3, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 204, 255));
        jLabel6.setText("TOKO KOMIK JADOEL");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, 250, 40));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pertemuankesembilan/Gemini_Generated_Image_31xxep31xxep31xx.png"))); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 480, 390));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang mau diupdate dulu!");
            return;
        }

        int komikId = (int) jTable1.getValueAt(row, 0);

        try (Connection conn = DriverManager.getConnection(koneksi, user, password)) {
            UpdateDialog dialog = new UpdateDialog(this, conn, komikId);
            dialog.setVisible(true);
            showTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked

    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try (Connection conn = DriverManager.getConnection(koneksi, user, password)) {
            InsertDialog d = new InsertDialog(this, conn);
            d.setVisible(true);
            showTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu!");
            return;
        }

        int id = Integer.parseInt(jTable1.getValueAt(row, 0).toString());
        String judul = jTable1.getValueAt(row, 1).toString();
        String pengarang = jTable1.getValueAt(row, 2).toString();
        int tahun = Integer.parseInt(jTable1.getValueAt(row, 3).toString());
        String genre = jTable1.getValueAt(row, 4).toString();

        try (Connection conn = DriverManager.getConnection(koneksi, user, password)) {
            DeleteDialog d = new DeleteDialog(this, conn, id, judul, pengarang, tahun, genre);
            d.setVisible(true);
            showTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        try (Connection conn = DriverManager.getConnection(koneksi, user, password)) {
            // 1) Cari file laporan
            InputStream reportStream = getClass().getResourceAsStream("/pertemuankesembilan/LaporanTokoKomik.jrxml");
            JasperReport jasperReport;
            if (reportStream != null) {
                JasperDesign jasperDesign = JRXmlLoader.load(reportStream);
                jasperReport = JasperCompileManager.compileReport(jasperDesign);
                reportStream.close();
            } else {
                String reportPath = "src/pertemuankesembilan/LaporanTokoKomik.jrxml";
                File f = new File(reportPath);
                if (!f.exists()) {
                    throw new java.io.FileNotFoundException("File laporan tidak ditemukan: " + reportPath);
                }
                jasperReport = JasperCompileManager.compileReport(reportPath);
            }
            HashMap<String, Object> parameters = new HashMap<>();
            parameters.put("TanggalCetak", new java.util.Date());
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
            JasperViewer.viewReport(jasperPrint, false);

        } catch (JRException jre) {
            JOptionPane.showMessageDialog(this, "JRException: " + jre.getMessage());
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(this, "SQLException: " + sqle.getMessage());
        } catch (java.io.FileNotFoundException fnfe) {
            JOptionPane.showMessageDialog(this, "File laporan tidak ditemukan: " + fnfe.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getClass().getSimpleName() + " - " + ex.getMessage());
        }

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    // 1. Inisialisasi Proses Pemilihan File
    // Tampilkan dialog pemilihan file agar pengguna dapat memilih file data (.csv atau .txt).
    JFileChooser fileChooser = new JFileChooser();
    int result = fileChooser.showOpenDialog(this);

    // Cek apakah pengguna menekan tombol "Open" (APPROVE_OPTION)
    if (result == JFileChooser.APPROVE_OPTION) {
        // Ambil objek File dari file yang dipilih pengguna
        File file = fileChooser.getSelectedFile();
        
        // Inisialisasi penghitung untuk melacak keberhasilan dan kegagalan
        int berhasilDiunggah = 0;
        int gagalDiunggah = 0;

        // 2. Blok Koneksi dan Pembacaan File (Try-with-resources)
        // Gunakan try-with-resources. Ini memastikan BufferedReader (file) dan 
        // Connection (koneksi database) otomatis ditutup setelah selesai, 
        // bahkan jika terjadi error.
        try (
            // Buka file untuk dibaca baris per baris
            BufferedReader br = new BufferedReader(new FileReader(file));
            // Membuat koneksi database PostgreSQL secara manual (menggunakan variabel di kelas DataKomik)
            Connection conn = DriverManager.getConnection(koneksi, user, password)
        ) {
            
            // 3. Persiapan Query SQL (PreparedStatement)
            // Query INSERT dengan placeholder (?) untuk mencegah SQL Injection dan mendukung batching.
            // Sesuaikan dengan tabel dan kolom database Anda: toko_komik_jadoel (id, judul, pengarang, tahun, genre)
            String sql = "INSERT INTO toko_komik_jadoel (id, judul, pengarang, tahun, genre) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            // 4. Proses Pembacaan dan Batching Data
            String line;
            // Baca file baris per baris sampai akhir (null)
            while ((line = br.readLine()) != null) {
                
                // Lewati baris kosong (hanya whitespace)
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Pisahkan data dalam satu baris berdasarkan tanda pemisah (delimiter) ";"
                String[] data = line.split(";");

                // Cek apakah jumlah kolom data (setelah dipecah) sesuai dengan yang diharapkan (5 kolom)
                if (data.length == 5) {
                    try {
                        // 5. Konversi Tipe Data dan Set Parameter
                        // Konversi String dari file ke tipe data yang sesuai dengan kolom database
                        
                        // Kolom 1: id (Integer)
                        int id = Integer.parseInt(data[0].trim());
                        // Kolom 2: judul (String)
                        String judul = data[1].trim();
                        // Kolom 3: pengarang (String)
                        String pengarang = data[2].trim();
                        // Kolom 4: tahun (Integer)
                        int tahun = Integer.parseInt(data[3].trim());
                        // Kolom 5: genre (String)
                        String genre = data[4].trim();

                        // Masukkan nilai variabel ke placeholder (?) di PreparedStatement
                        ps.setInt(1, id);        // Set parameter ke-1 (id)
                        ps.setString(2, judul);    // Set parameter ke-2 (judul)
                        ps.setString(3, pengarang); // Set parameter ke-3 (pengarang)
                        ps.setInt(4, tahun);     // Set parameter ke-4 (tahun)
                        ps.setString(5, genre);    // Set parameter ke-5 (genre)

                        // Tambahkan perintah INSERT ini ke dalam 'batch' (kumpulan perintah)
                        ps.addBatch();
                        berhasilDiunggah++;

                    } catch (NumberFormatException e) {
                        // Error jika gagal mengkonversi data ke integer (misalnya id atau tahun bukan angka)
                        System.out.println("Data dilewati (Format Angka Salah di baris: " + (berhasilDiunggah + gagalDiunggah + 1) + "): " + line);
                        gagalDiunggah++;
                    }
                } else {
                    // Baris dilewati karena jumlah kolom tidak sama dengan 5
                    System.out.println("Baris dilewati (Kolom Tidak Sesuai Jumlah 5 di baris: " + (berhasilDiunggah + gagalDiunggah + 1) + "): " + line);
                    gagalDiunggah++;
                }
            } // Akhir dari while loop (pembacaan file selesai)

            // 6. Eksekusi Batch dan Refresh Tampilan
            // Kirim semua perintah INSERT yang sudah dikumpulkan (batch) ke database sekaligus.
            ps.executeBatch();

            // Panggil metode untuk memuat ulang data di jTable1 agar data yang baru muncul
            showTable();

            // Tampilkan pesan sukses dan ringkasan hasil upload
            JOptionPane.showMessageDialog(this,
                    "File berhasil diupload!\nTotal Baris Diproses: " + (berhasilDiunggah + gagalDiunggah)
                    + "\nBerhasil dimasukkan: " + berhasilDiunggah + "\nGagal/Dilewati: " + gagalDiunggah,
                    "Sukses Upload", JOptionPane.INFORMATION_MESSAGE);

        // 7. Penanganan Kesalahan (Error Handling)
        } catch (IOException e) {
            // Tangani error yang berkaitan dengan pembacaan/akses file
            JOptionPane.showMessageDialog(this,
                    "Kesalahan File (IOException): File tidak dapat dibaca atau ditemukan. " + e.getMessage(),
                    "Error File", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            // Tangani error yang berkaitan dengan database (koneksi, query, Primary Key violation, dll.)
            JOptionPane.showMessageDialog(this,
                    "Kesalahan Database (SQLException): Cek koneksi atau struktur tabel. " + e.getMessage(),
                    "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    } else {
        // Tampilkan pesan jika pengguna membatalkan dialog pemilihan file
        JOptionPane.showMessageDialog(this, "Upload dibatalkan.", "Informasi", JOptionPane.WARNING_MESSAGE);
    }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
