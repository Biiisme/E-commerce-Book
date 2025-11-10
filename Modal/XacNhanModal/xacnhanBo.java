package XacNhanModal;

import java.sql.SQLException;
import java.util.ArrayList;



public class xacnhanBo {
	xacnhanDao xnDao = new xacnhanDao();
	ArrayList<xacnhan> ds;
	public ArrayList<xacnhan> getSachxacnhan() throws ClassNotFoundException, SQLException{
		ds = xnDao.getSachxacnhan();
		return ds;
	}
	
	public int xacnhanDonHang(String maHoadon) throws NumberFormatException, Exception{
		
		return xnDao.xacnhandonhang(Integer.parseInt(maHoadon));
	}
}
