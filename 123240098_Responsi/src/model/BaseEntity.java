/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public abstract class BaseEntity {
	private int id;
	public BaseEntity(){}
	public BaseEntity(int id){
	this.id = id;}
	public int getId(){
	return id;
	
	}
	public void setId(int id){
	this.id = id;
	}
	
	public abstract String toDisplayString();
	}
	

