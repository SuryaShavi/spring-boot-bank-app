package com.vc.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class CustomerAccountDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Account_Number")
	private long Accno;
	@Column(name = "Account_Name")
	private String accname;
	@Column(name = "Account_Balance")
	private double accbal;
	public CustomerAccountDetails(long accno, String accname, double accbal) {
		super();
		Accno = accno;
		this.accname = accname;
		this.accbal = accbal;
	}
	public CustomerAccountDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	public long getAccno() {
		return Accno;
	}
	public void setAccno(long accno) {
		Accno = accno;
	}
	public String getAccname() {
		return accname;
	}
	public void setAccname(String accname) {
		this.accname = accname;
	}
	public double getAccbal() {
		return accbal;
	}
	public void setAccbal(double accbal) {
		this.accbal = accbal;
	}
	
}
