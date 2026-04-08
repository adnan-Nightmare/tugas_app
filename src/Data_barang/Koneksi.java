/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data_barang;

import java.sql.Connection; // interface untuk menghubungkan java dgn dbs
import java.sql.DriverManager; // untuk membuat koneksi ke dbs
import java.sql.SQLException;
import javax.swing.JOptionPane; // untuk menampilkan dialog dalam bentuk poUp

/**
 *
 * @author kingfish
 */
public class Koneksi {
    Connection konek; // variable konek, digunakan untuk menyimpan koneksi ke dbs
    public Connection getConnection(){ // method dgn tujuan membuka koneksi ke dbs dan mengembalikan objek koneksi tab
    try{
        konek = DriverManager.getConnection
                ("jdbc:mysql://localhost/db_data_barang","root","root");
        // jdbc:mysql://localhost/db_data_barang","root","root"
    } catch (SQLException e){
        JOptionPane.showMessageDialog(null,"Koneksi Gagal","Informasi",JOptionPane.INFORMATION_MESSAGE);
    }
    return konek; // jika berhasil koneksi dan jika 
    }
}
