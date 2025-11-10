package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import ChiTietHD.ChiTietHdBO;
import ChiTietHD.ChiTietHdDAO;
import HoaDonModal.hoadonbo;
import HoaDonModal.hoadondao;
import KhachHangModal.Khachhang;
import temp.CgioHang;
import temp.Hang;

/**
 * Servlet implementation class xanNhanController
 */
@WebServlet("/xanNhanController")
public class xanNhanController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public xanNhanController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession();
			if(session.getAttribute("dn")==null)//chua dang nhập
				response.sendRedirect("loginController");
			else {
				CgioHang gh = (CgioHang)session.getAttribute("gh");
				Khachhang kh = (Khachhang)session.getAttribute("dn");
				hoadonbo hdbo = new hoadonbo();
				hdbo.Them(kh.getMakh());//Them 1 hoa don
				long maxhd = hdbo.GetmaxHd();
				ChiTietHdBO ctBO = new ChiTietHdBO();
				for(Hang h : gh.ds)//Them danh sách chi tiết hóa đơn
					ctBO.ThemCTHD(h.getSach().getMaSach(), h.getSoLuong(), maxhd);
				
			}
			session.removeAttribute("gh");
			response.sendRedirect("lichsuController");
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
