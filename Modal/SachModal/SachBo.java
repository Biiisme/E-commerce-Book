
package SachModal;

import java.sql.SQLException;
import java.util.ArrayList;

public class SachBo {
	SachDao sachDao = new SachDao();
	ArrayList<Sach> ds;
	public ArrayList<Sach> getSach() throws ClassNotFoundException, SQLException{
		ds = sachDao.getSach();
		return ds;
	}
	
	public ArrayList<Sach> timMa(String MaLoai) throws ClassNotFoundException, SQLException{
		ArrayList<Sach> temp = new ArrayList<Sach>();
		ds=sachDao.getSach();
		for(Sach sach:ds) {
			if(sach.getMaLoai().equals(MaLoai)) {
				temp.add(sach);
			}
		}
		return temp;
	}
	
	public ArrayList<Sach> Tim(String keyword) throws ClassNotFoundException, SQLException{
		SachDao sachdao = new SachDao();
		ArrayList<Sach> temp1 = new ArrayList<Sach>();
		ArrayList<Sach> ds = sachdao.getSach();
		for(Sach sach:ds) {
			if(sach.getTenSach().toLowerCase().trim().contains(keyword.toLowerCase().trim())) {
				temp1.add(sach);
			}
		}
		
		return temp1;
}
	public boolean addsach(Sach s) throws ClassNotFoundException, SQLException {
		
		
		return sachDao.addsach(s);
		
	}
public boolean Updatesach(Sach s) throws ClassNotFoundException, SQLException {
		
		
		return sachDao.updatesach(s);
		
	}
public boolean deletesach(String masach) throws ClassNotFoundException, SQLException {
		
		
		return sachDao.deletesach(masach);
		
	}
	public Sach getSach_ID(String masach) throws ClassNotFoundException, SQLException {
	
	
	return sachDao.getSach_ID(masach);
	
}
}