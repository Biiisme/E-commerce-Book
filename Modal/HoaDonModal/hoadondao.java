package HoaDonModal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import KetnoiModal.KetNoi;
import KhachHangModal.Khachhang;

public class hoadondao {
	public int Them(long makh) throws Exception{
		
	 	String query = "insert into hoadon(makh,NgayMua,damua)values(?,GETDATE(),0)";

        KetNoi kn = new KetNoi();
        
            kn.ketnoi();  // Kết nối đến cơ sở dữ liệu
            Connection conn = kn.cn;

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setLong(1, makh);
            
            int kq = ps.executeUpdate();
          
            ps.close();
          
            conn.close();  // Đóng kết nối
       return kq;
}
public long GetmaxHd() throws Exception{
			KetNoi kn = new KetNoi();
            kn.ketnoi();  // Kết nối đến cơ sở dữ liệu
            Connection conn = kn.cn;
            String query = "select max(MaHoaDon)as MaxHd from hoadon";
            PreparedStatement ps = conn.prepareStatement(query);
           
            
            ResultSet rs = ps.executeQuery();
            long max = 0;
            if(rs.next()) max =rs.getLong("MaxHd");
          
            ps.close();
            rs.close();
            conn.close();  // Đóng kết nối
       return max;
}


}
