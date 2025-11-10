
package SachModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.prefs.PreferenceChangeEvent;

import KetnoiModal.KetNoi;
import LoaiModal.Loai;

public class SachDao {
	public ArrayList<Sach> 	getSach() throws ClassNotFoundException, SQLException{
		ArrayList<Sach> ds = new ArrayList<Sach>();
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		String sql = "select * from sach";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs =cmd.executeQuery();
		while(rs.next()) {
			String maSach =rs.getString("masach");
			String tensach =rs.getString("tensach");
			String tacgia =rs.getString("tacgia");
			long soluong =rs.getLong("soluong");
			long gia = rs.getLong("gia");
			String anh =rs.getString("anh");
			String maloai =rs.getString("maloai");
			ds.add(new Sach(maSach, tensach, tacgia, soluong, gia, anh, maloai));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}    
	public Sach getSach_ID(String maSachh) throws ClassNotFoundException, SQLException{
		Sach ds = new Sach();
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		String sql = "select * from sach where masach = ?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		cmd.setString(1,maSachh);
		ResultSet rs =cmd.executeQuery();
		while(rs.next()) {
			String maSach =rs.getString("masach");
			String tensach =rs.getString("tensach");
			String tacgia =rs.getString("tacgia");
			long soluong =rs.getLong("soluong");
			long gia = rs.getLong("gia");
			String anh =rs.getString("anh");
			String maloai =rs.getString("maloai");
			ds = new Sach(maSach, tensach, tacgia, soluong, gia, anh, maloai);
		}
		rs.close();
		kn.cn.close();
		return ds;
	}    
	
	public Boolean addsach(Sach s) throws SQLException, ClassNotFoundException{
		
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		String sql = "INSERT INTO sach (masach, tensach, tacgia, soluong, gia, anh, maloai,NgayNhap) VALUES (?, ?, ?, ?, ?, ?, ?,GETDATE())";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		
		cmd.setString(1, s.getMaSach());
        cmd.setString(2, s.getTenSach());
        cmd.setString(3, s.getTacGia());
        cmd.setLong(4, s.getSoLuong());
        cmd.setLong(5, s.getGia());
        cmd.setString(6, s.getAnh());
        cmd.setString(7, s.getMaLoai());
        
        int kq = cmd.executeUpdate();
        
		cmd.close();
		kn.cn.close();
		return kq >0 ;
	}
public Boolean updatesach(Sach s) throws SQLException, ClassNotFoundException{
		
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		String sql = "Update sach set tensach =?, tacgia=?, soluong=?, gia=?, anh=?, maloai=?,NgayNhap=GETDATE()) where masach =?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		
		
        cmd.setString(1, s.getTenSach());
        cmd.setString(2, s.getTacGia());
        cmd.setLong(3, s.getSoLuong());
        cmd.setLong(4, s.getGia());
        cmd.setString(5, s.getAnh());
        cmd.setString(6, s.getMaLoai());
        cmd.setString(7, s.getMaSach());
        int kq = cmd.executeUpdate();
        
		cmd.close();
		kn.cn.close();
		return kq >0 ;
	}
public Boolean deletesach(String masach) throws SQLException, ClassNotFoundException{
		
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		String sql = "delete from sach where masach  = ? ";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		
		cmd.setString(1, masach);
        
        int kq = cmd.executeUpdate();
        
		cmd.close();
		kn.cn.close();
		return kq >0 ;
	}
}