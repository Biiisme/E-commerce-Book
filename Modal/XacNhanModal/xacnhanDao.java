package XacNhanModal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import KetnoiModal.KetNoi;


public class xacnhanDao {
	public ArrayList<xacnhan> getSachxacnhan() throws ClassNotFoundException, SQLException{
		ArrayList<xacnhan> ds = new ArrayList<xacnhan>();
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		String sql = "select hoadon.MaHoaDon , KhachHang.hoten , CAST(hoadon.NgayMua AS DATE) as NgayMua ,SUM(ct.SoLuongMua) as Expr1 ,sum(sach.gia) as Expr2 ,Sum(ct.SoLuongMua * sach.gia) as ThanhTien , damua\r\n"
				+ "from KhachHang inner join hoadon on KhachHang.makh = hoadon.makh \r\n"
				+ "				inner join ChiTietHoaDon ct on ct.MaHoaDon =hoadon.MaHoaDon\r\n"
				+ "				inner join sach on sach.masach = ct.MaSach\r\n"
				+ "\r\n"
				+ "group by  hoadon.MaHoaDon , KhachHang.hoten , NgayMua,damua";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs =cmd.executeQuery();
		while(rs.next()) {
			String mahd =rs.getString("MaHoaDon");
			String hoten =rs.getString("hoten");
			String ngaymua =rs.getString("NgayMua");
			long expr1 =rs.getLong("Expr1");
			long expr2 = rs.getLong("Expr2");
			long thanhtien = rs.getLong("ThanhTien");
			boolean damua =rs.getBoolean("damua");
			ds.add(new xacnhan(mahd, hoten, ngaymua, expr1, expr2, thanhtien, damua));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}    
	
	public int xacnhandonhang(int mahoadon) throws Exception{
		
	 	String query = "\r\n"
	 			+ "Update hoadon\r\n"
	 			+ "set damua =1\r\n"
	 			+ "where MaHoaDon = ?";

        KetNoi kn = new KetNoi();
        
            kn.ketnoi();  // Kết nối đến cơ sở dữ liệu
            Connection conn = kn.cn;

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setLong(1, mahoadon);
            
            int kq = ps.executeUpdate();
          
            ps.close();
          
            conn.close();  // Đóng kết nối
       return kq;
}
}
