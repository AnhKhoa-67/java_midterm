package stt20_VoHoangAnhKhoa_23730551_17;

import java.io.Serializable;
import java.util.ArrayList;

public class quanly_KTV implements Serializable{
	private static final long serialVersionUID = 1L;
	
	ArrayList<KTV> list;

	public quanly_KTV() {
		this.list = new ArrayList<KTV>();
	}

	public quanly_KTV(ArrayList<KTV> list) {
		super();
		this.list = list;
	}
	
	public boolean themKTV(KTV ktv) {
		if(!list.contains(ktv)) {
			list.add(ktv);
			return true;
		}
		return false;
	}
	
	public boolean xoaKTV(String ma) {
		KTV ktv = new KTV(ma);
		if(list.contains(ktv)) {
			list.remove(ktv);
			return true;
		}
		return false;
	}
	
	public KTV timKTV(String ma) {
		KTV ktv = new KTV(ma);
		if(list.contains(ktv)) {
			return list.get(list.indexOf(ktv));
		}
		return null;
	}
	
	public ArrayList<KTV> getList(){
		return list;
	}
	
}
