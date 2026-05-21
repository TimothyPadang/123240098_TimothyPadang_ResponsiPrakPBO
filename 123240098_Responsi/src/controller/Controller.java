/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import model.Karyawan;
import model.KaryawanDAO;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class Controller {
	private final KaryawanDAO karyawanDAO;
	public Controller(){
	this.karyawanDAO = new KaryawanDAO();
	
	
	}
	
	
	public void tambahKaryawan(String nama, String divisi, double target, double inovasi, double disiplin){
	validasiInput(nama, divisi, target, inovasi, disiplin);
	Karyawan karyawan = new Karyawan(nama, divisi, target, disiplin, inovasi);
	karyawanDAO.tambah(karyawan);
	}
	
	public List<Karyawan> getAllKaryawan(){
	return karyawanDAO.getAll();
	}
	public void updateKaryawan(int id, String nama,String divisi,double target, double inovasi, double disiplin  ){
	validasiInput(nama,divisi, target, inovasi, disiplin);
	Karyawan karyawan = new Karyawan(id, nama,divisi, target, disiplin, inovasi,0);
	karyawan.hitungNilai();
	karyawanDAO.update(karyawan);}
	
	
	public void hapusKaryawan(int id){
		if (id<= 0) {
			throw new IllegalArgumentException("Pilih data yang ingin anda hapus terlebih dahulu");
		}
		karyawanDAO.hapus(id);
	}
	
	public double hitungNilai(double target, double inovasi, double disiplin){
	return (target * 0.5 + disiplin * 0.3 + inovasi * 0.2);
	}
	
	private void validasiInput(String nama, String divisi, double target, double inovasi, double disiplin){
	if(nama == null||nama.trim().isEmpty()){
	throw new IllegalArgumentException("Judul tidk boleh kosong");
	}
	if(target < 0||target > 100){
	throw new IllegalArgumentException("Nilai target harus antara 0 - 100");
	}
	if(inovasi < 0||inovasi > 100){
	throw new IllegalArgumentException("Nilai inovasi harus antara 0 - 100");
	}
	if(disiplin < 0||disiplin > 100){
	throw new IllegalArgumentException("Nilai disiplin harus antara 0 - 100");
	}
	
	
	}
}
