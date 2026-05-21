/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class KaryawanDAO implements IKaryawanDAO{
	@Override
	public void tambah(Karyawan karyawan){
	String sql = "INSERT INTO evaluasi(nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi, nilai_akhir, status) VALUES (?,?,?,?,?,?,?)";
		try (
			Connection conn = DatabaseConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)){
			
			ps.setString(1, karyawan.getNama);
			ps.setString(2, karyawan.getDivisi);
			ps.setDouble(3, karyawan.getTarget);
			ps.setDouble(4, karyawan.getDisiplin);
			ps.setDouble(5, karyawan.getInovasi);
			ps.setDouble(6, karyawan.getNilai);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException("Gagal membaca data:" + e.getMessage(), e);
		}}
	@Override
	public List<Karyawan> getAll(){
	List<Karyawan> list = new ArrayList<>();
	String sql = "SELECT * FROM evaluasi";
	
	return list;
	}
	
	
	@Override 
	public void update(Karyawan karyawan){
	String sql ="UPDATE evaluasi SET nama=?, divisi=?, targaet=?, disiplin=?, inovasi=? WHERE id=?";
	
	
	
	}
	
	@Override
	public void hapus(int id){
	String sql = "DELETE  FROM evaluasi WHERE id = ? ";
		try (Connection conn = DatabaseConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException("Gagal menghapus data: "+ e.getMessage(),e);
		}
	
	}
	
}
