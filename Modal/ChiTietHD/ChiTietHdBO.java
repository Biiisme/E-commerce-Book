package ChiTietHD;



public class ChiTietHdBO {
	ChiTietHdDAO cthddao = new ChiTietHdDAO();
	public int ThemCTHD(String masach ,long SLmua,long mahd) throws Exception{
		return cthddao.ThemCTHD(masach, SLmua, mahd);
	}
	
}
