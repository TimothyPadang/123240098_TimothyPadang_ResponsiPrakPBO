/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
import java.util.List;

public interface IKaryawanDAO {
	void tambah(Karyawan karyawan);
	List<Karyawan> getAll();
	void update(Karyawan karyawan);
	void hapus(int id);
}
