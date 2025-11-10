package Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import LoaiModal.Loai;
import LoaiModal.LoaiBo;
import SachModal.Sach;
import SachModal.SachBo;

/**
 * Servlet implementation class adminHomeController
 */
@MultipartConfig
@WebServlet("/adminHomeController")

public class adminHomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public adminHomeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		ArrayList<Loai> dsl = new ArrayList<Loai>();
		LoaiBo lbo = new LoaiBo();
		try {
			dsl=lbo.getLoai();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		session.setAttribute("dsl", dsl);		

		
		// TRA VE DANH SACH HIEN THI
		String ml = (String)request.getParameter("ml");
		String searchsach = request.getParameter("search-sach");
		SachBo sach =new SachBo();
		ArrayList<Sach> listSearch = new ArrayList<Sach>();
		if(searchsach!=null){
		
				try {
					listSearch = sach.Tim(searchsach);
				} catch (ClassNotFoundException | SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		}
		if(ml!=null){

				try {
					listSearch = sach.timMa(ml);
				} catch (ClassNotFoundException | SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		}
		if(ml==null && searchsach == null ){
			try {
				listSearch = sach.getSach();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		// Phân trang
        int totalItems = listSearch.size(); // Tổng số sách
        int itemsPerPage = 6; // Số sách mỗi trang
        int currentPage = request.getParameter("page") != null ? Integer.parseInt(request.getParameter("page")) : 1;
        int totalPages = (int) Math.ceil((double) totalItems / itemsPerPage);
        int startIndex = (currentPage - 1) * itemsPerPage;
        int endIndex = Math.min(startIndex + itemsPerPage, totalItems);

        // Lấy danh sách sách cho trang hiện tại
        ArrayList<Sach> paginatedList = new ArrayList<>(listSearch.subList(startIndex, endIndex));

		request.setAttribute("listSearch", paginatedList);		
		request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);
		
		RequestDispatcher rd = request.getRequestDispatcher("adminHome.jsp");
		rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
