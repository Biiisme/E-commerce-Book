package LoaiModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import KetnoiModal.KetNoi;
import SachModal.Sach;

public class LoaiDao {
	public ArrayList<Loai> getLoai() throws SQLException, ClassNotFoundException{
		ArrayList<Loai> ds = new ArrayList<Loai>();
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		String sql = "select* from loai";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs =cmd.executeQuery();
		while(rs.next()) {
			ds.add(new Loai(rs.getString("maloai"),rs.getString("maloai")));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	
	
}