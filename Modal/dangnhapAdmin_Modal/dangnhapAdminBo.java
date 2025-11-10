package dangnhapAdmin_Modal;

public class dangnhapAdminBo {
	danhnhapAdminDAL dnDal = new danhnhapAdminDAL();
	public String ktdangnhap(String un ,String pass) throws Exception {
		
		return dnDal.Checklogin(un, pass);
		
	}
}
