package LoaiModal;

import java.sql.SQLException;
import java.util.ArrayList;

public class LoaiBo {
	LoaiDao lDao= new LoaiDao();
	public ArrayList<Loai> getLoai() throws ClassNotFoundException, SQLException{
		return lDao.getLoai();
	}
}