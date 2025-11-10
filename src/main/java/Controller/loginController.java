package Controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import KetnoiModal.KetNoi;
import KhachHangModal.*;
import dangnhapAdmin_Modal.dangnhapAdminBo;
import nl.captcha.Captcha;
@WebServlet("/loginController")
public class loginController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public loginController() {
        super();
    }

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
    					RequestDispatcher rd=request.getRequestDispatcher("loginController");
    					rd.forward(request, response);
    				}
    		}
    		
    		if(un!=null&&pass!=null) {
    			KhachhangBO khbo = new KhachhangBO();
            	Khachhang kh = khbo.CheckLogin(un, pass);
            	if (kh != null ) {
                    HttpSession session1 = request.getSession();
                    session1.setAttribute("dn", kh);
                   
                    response.sendRedirect("trangChuController");
                    return;
                }{
            	dangnhapAdminBo adminBo = new dangnhapAdminBo();
            	String tenAdmin = adminBo.ktdangnhap(un, pass);
    			
            	
            	
    			if (tenAdmin !=null) {
    				session.setAttribute("dnadmin", tenAdmin);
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
    					
    			}}
    		}}catch (Exception e) {
    			// TODO: handle exception
    		}
    		RequestDispatcher rd = request.getRequestDispatcher("dangnhap.jsp");
    		rd.forward(request, response);
    	}
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    
}