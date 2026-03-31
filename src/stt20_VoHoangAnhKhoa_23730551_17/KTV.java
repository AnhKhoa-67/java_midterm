package stt20_VoHoangAnhKhoa_23730551_17;

import java.io.Serializable;
import java.util.Objects;

public class KTV implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String ma, hoTen, chuyenMon, sdt;
	private int thamNien;
	public KTV() {
		super();
	}
	
	public KTV(String ma) {
		super();
		this.ma = ma;
	}

	public KTV(String ma, String hoTen, String chuyenMon, String sdt, int thamNien) {
		super();
		this.ma = ma;
		this.hoTen = hoTen;
		this.chuyenMon = chuyenMon;
		this.sdt = sdt;
		this.thamNien = thamNien;
	}

	public String getMa() {
		return ma;
	}

	public void setMa(String ma) {
		this.ma = ma;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getChuyenMon() {
		return chuyenMon;
	}

	public void setChuyenMon(String chuyenMon) {
		this.chuyenMon = chuyenMon;
	}

	public String getSdt() {
		return sdt;
	}

	public void setSdt(String sdt) {
		this.sdt = sdt;
	}

	public int getThamNien() {
		return thamNien;
	}

	public void setThamNien(int thamNien) {
		this.thamNien = thamNien;
	}

	@Override
	public int hashCode() {
		return Objects.hash(ma);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		KTV other = (KTV) obj;
		return Objects.equals(ma, other.ma);
	}
	
	
	
	
	
	
}
