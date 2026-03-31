package stt20_VoHoangAnhKhoa_23730551_17;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class DataFile {
	public static boolean saveToBin(quanly_KTV list, String path) {
		if(list == null || path.isBlank()) return false;
		try(ObjectOutputStream oss = new ObjectOutputStream(new FileOutputStream(path))){
			oss.writeObject(list);
			return true;
		}
		catch (Exception e) {
			throw new IllegalArgumentException("Lưu file thất bại");
		}
	}
	
	public static quanly_KTV readFromBin(String path) {
		if(path.isBlank()) throw new IllegalArgumentException("Vui lòng cung cấp đường dẫn");
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
			return (quanly_KTV) ois.readObject();
		} catch (Exception e) {
			throw new IllegalArgumentException("Đọc file thất bại");
		}
	}
}
