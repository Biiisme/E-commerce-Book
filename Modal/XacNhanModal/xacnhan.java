package XacNhanModal;

public class xacnhan {
	private String mahoadon;
	private String hoten;
	private String ngaymua;
	private Long expr1;
	private Long expr2;
	private Long thanhtien;
	private boolean damua;
	public String getMahoadon() {
		return mahoadon;
	}
	public void setMahoadon(String mahoadon) {
		this.mahoadon = mahoadon;
	}
	public String getHoten() {
		return hoten;
	}
	public void setHoten(String hoten) {
		this.hoten = hoten;
	}
	public String getNgaymua() {
		return ngaymua;
	}
	public void setNgaymua(String ngaymua) {
		this.ngaymua = ngaymua;
	}
	public Long getExpr1() {
		return expr1;
	}
	public void setExpr1(Long expr1) {
		this.expr1 = expr1;
	}
	public Long getExpr2() {
		return expr2;
	}
	public void setExpr2(Long expr2) {
		this.expr2 = expr2;
	}
	public Long getThanhtien() {
		return thanhtien;
	}
	public void setThanhtien(Long thanhtien) {
		this.thanhtien = thanhtien;
	}
	public boolean isDamua() {
		return damua;
	}
	public void setDamua(boolean damua) {
		this.damua = damua;
	}
	public xacnhan(String mahoadon, String hoten, String ngaymua, Long expr1, Long expr2, Long thanhtien,
			boolean damua) {
		super();
		this.mahoadon = mahoadon;
		this.hoten = hoten;
		this.ngaymua = ngaymua;
		this.expr1 = expr1;
		this.expr2 = expr2;
		this.thanhtien = thanhtien;
		this.damua = damua;
	}
	public xacnhan() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
