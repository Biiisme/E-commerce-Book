package dangnhapAdmin_Modal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import KetnoiModal.KetNoi;


public class danhnhapAdminDAL {
	public String Checklogin(String tendn,String pass) throws Exception{
		
	 	String query = "SELECT * FROM Dangnhap WHERE tendangnhap = ? AND matkhau = ?";

        KetNoi kn = new KetNoi();
        
            kn.ketnoi();  // Kết nối đến cơ sở dữ liệu
            Connection conn = kn.cn;

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, tendn);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();
            String kt =null;
            if (rs.next()) {
            	kt = tendn;
            }

            rs.close();
          
            conn.close();  // Đóng kết nối
       return kt;
}
}
