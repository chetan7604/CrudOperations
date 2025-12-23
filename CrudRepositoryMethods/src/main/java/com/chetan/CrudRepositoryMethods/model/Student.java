package com.chetan.CrudRepositoryMethods.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="Student_Details")
public class Student {
	@Id
	@Column(name="S_ID")
	private int sid;
	@Column(name="S_NAME")
	private String sname;
	@Column(name="S_ADDRESS")
	private String saddress;
	@Column(name="S_EMAIL")
	private String semail;
	@Column(name="S_RANK")
	private int srank;
	@Column(name="S_PASS")
	private String spass;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSaddress() {
		return saddress;
	}
	public void setSaddress(String saddress) {
		this.saddress = saddress;
	}
	public String getSemail() {
		return semail;
	}
	public void setSemail(String semail) {
		this.semail = semail;
	}
	public int getSrank() {
		return srank;
	}
	public void setSrank(int srank) {
		this.srank = srank;
	}
	public String getSpass() {
		return spass;
	}
	public void setSpass(String spass) {
		this.spass = spass;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", saddress=" + saddress + ", semail=" + semail + ", srank="
				+ srank + ", spass=" + spass + "]";
	}
	
	
	

}
