/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public interface IKaryawan {
	int getId();
	String getNama();
	String getDivisi();
	double getTarget();
	double getDisiplin();
	double getInovasi();
	double getNilai();
	String getStatus();
	void setNama(String nama);
	void setDivisi(String divisi);
	void setTarget(double target);
	void setDisiplin(double disiplin);
	void setInovasi(double inovasi);
	void hitungNilai();
	void setStatus(String status);
	
}
