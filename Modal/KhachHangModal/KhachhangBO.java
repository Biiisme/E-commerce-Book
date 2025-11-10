package KhachHangModal;

import java.sql.SQLException;
import java.util.ArrayList;



public class KhachhangBO {
	KhachHangDAO khDao = new KhachHangDAO();
	public Khachhang CheckLogin(String tendn,String pass)throws Exception {
		return khDao.Checklogin(tendn, pass);
	}
}

