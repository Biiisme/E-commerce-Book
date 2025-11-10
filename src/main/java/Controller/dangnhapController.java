package Controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dangnhapAdmin_Modal.dangnhapAdminBo;
import nl.captcha.Captcha;

/**
 * Servlet implementation class dangnhapController
 */
@WebServlet("/dangnhapController")
public class dangnhapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public dangnhapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
		String un = request.getParameter("txtun");
		String pass = request.getParameter("txtpass");
		HttpSession session = request.getSession();
		Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
		request.setCharacterEncoding("UTF-8");
		String answer = request.getParameter("answer");
		if(session.getAttribute("dem")!=null){
			int d =(int)session.getAttribute("dem");
			if(answer!=null)
				if(d>=3 && !captcha.isCorrect(answer)) {
					RequestDispatcher rd=request.getRequestDispatcher("dangnhapController");
					rd.forward(request, response);
				}
		}
		
		if(un!=null&&pass!=null) {
			dangnhapAdminBo dnBo =new dangnhapAdminBo();
			
				String kh = dnBo.ktdangnhap(un, pass);
			
			if (kh !=null) {
				session.setAttribute("dnadmin", kh);
				session.removeAttribute("dem");
				response.sendRedirect("adminHomeController");return;
			}
				else {
					if(session.getAttribute("dem")==null) {
						session.setAttribute("dem", (int)0);
				}
					int d = (int)session.getAttribute("dem");
					d++;
					session.setAttribute("dem", d);
					request.setAttribute("tb", "Dang nhập sai");
					
			}
		}}catch (Exception e) {
			// TODO: handle exception
		}
		RequestDispatcher rd = request.getRequestDispatcher("dangnhap.jsp");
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
