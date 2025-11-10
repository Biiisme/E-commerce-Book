package KhachHangModal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import KetnoiModal.KetNoi;
import LoaiModal.Loai;

public class KhachHangDAO {
	public Khachhang Checklogin(String tendn,String pass) throws Exception{
	
		 	String query = "SELECT * FROM KhachHang WHERE tendn = ? AND pass = ?";

	        KetNoi kn = new KetNoi();
	        
	            kn.ketnoi();  // Kết nối đến cơ sở dữ liệu
	            Connection conn = kn.cn;

	            PreparedStatement ps = conn.prepareStatement(query);
	            ps.setString(1, tendn);
	            ps.setString(2, pass);

	            ResultSet rs = ps.executeQuery();
	            Khachhang kh =null;
	            if (rs.next()) {
	            	
	            	long makh = rs.getLong("makh");
	            	String hoten =rs.getString("hoten");
	            	String diachi =rs.getString("diachi");
	            	String sodt =rs.getString("sodt");
	            	String email =rs.getString("email");
	            	kh =new Khachhang(makh, hoten,diachi, sodt, email, tendn,pass);
	            }

	            rs.close();
	          
	            conn.close();  // Đóng kết nối
	       return kh;
	}
}
