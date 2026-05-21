/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class Karyawan extends BaseEntity implements IKaryawan{
	private String nama;
	private String divisi;
	private double target;
	private double disiplin;
	private double inovasi;
	private double nilai;
	public Karyawan()
	{
	super();
	}
	
	public Karyawan(String nama, String divisi, double target, double disiplin, double inovasi){
	super();
	this.nama = nama;
	this.divisi = divisi;
	this.inovasi = inovasi;
	this.disiplin = disiplin;
	this.target = target;
	hitungNilai();
	}
	public Karyawan(int id,String nama, String divisi, double target, double disiplin, double inovasi, double nilai){
	super(id);
	this.nama = nama;
	this.divisi = divisi;
	this.inovasi = inovasi;
	this.disiplin = disiplin;
	this.target = target;
	this.nilai = nilai;
	}
	
	@Override
	public void hitungNilai(){
	this.nilai = (target * 0.5 + disiplin * 0.3 + inovasi * 0.2);
	}
	
	@Override
	public String toDisplayString{
	return String.format("evaluasi[id =%d, nama=%s, divisi=%s, inovasi =%.1f, disiplin=%.1f, target = %.1f, nilai=&.2f]", getId(),         nama, divisi, inovasi, disiplin, target);
	}

	public String getNama() {
		return nama;
	}

	public void setNama(String nama) {
		this.nama = nama;
	}

	public String getDivisi() {
		return divisi;
	}

	public void setDivisi(String divisi) {
		this.divisi = divisi;
	}

	public double getTarget() {
		return target;
	}

	public void setTarget(double target) {
		this.target = target;
	}

	public double getDisiplin() {
		return disiplin;
	}

	public void setDisiplin(double disiplin) {
		this.disiplin = disiplin;
	}

	public double getInovasi() {
		return inovasi;
	}

	public void setInovasi(double inovasi) {
		this.inovasi = inovasi;
	}

	public double getNilai() {
		return nilai;
	}

	public void setNilai(double nilai) {
		this.nilai = nilai;
	}

	public String getToDisplayString() {
		return toDisplayString;
	}

	public void setToDisplayString(String toDisplayString) {
		this.toDisplayString = toDisplayString;
	}
	
	
}
