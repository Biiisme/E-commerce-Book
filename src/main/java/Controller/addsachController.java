package Controller;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import SachModal.Sach;
import SachModal.SachBo;

/**
 * Servlet implementation class addsachController
 */

@WebServlet("/addsachController")
public class addsachController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addsachController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      try {
    	  String suasach = request.getParameter("suaSach");
  		if(suasach !=null) {
  			SachBo sbo =new SachBo();
  			Sach s = sbo.getSach_ID(suasach);
  			request.setAttribute("SachSua", s);
  			RequestDispatcher rd = request.getRequestDispatcher("addsach.jsp");
          
          rd.forward(request, response);
  		}
	        	request.setCharacterEncoding("utf-8");
	    		response.setCharacterEncoding("utf-8");
	    		response.setContentType("text/html; charset=utf-8");

	    		
        	 DiskFileItemFactory factory = new DiskFileItemFactory();
    		 DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
    		 ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
    		 String dirUrl1 = request.getServletContext().getRealPath("") +  File.separator + "image_sach";
    		 response.getWriter().println(dirUrl1);
    		 String masach="",tensach = "",maloai="",tacgia="",anh="";
    		 long soluong = 0 , gia = 0;
    		 
    		try {
    			List<FileItem> fileItems = upload.parseRequest(request);//Lấy về các đối tượng gửi lên
    			//duyệt qua các đối tượng gửi lên từ client gồm file và các control
    for (FileItem fileItem : fileItems) {
     			 if (!fileItem.isFormField()) {//Nếu ko phải các control=>upfile lên
    				// xử lý file
    				String nameimg = fileItem.getName();
    				if (!nameimg.equals("")) {
    			           //Lấy đường dẫn hiện tại, chủ ý xử lý trên dirUrl để có đường dẫn đúng
    					String dirUrl = request.getServletContext().getRealPath("") +  File.separator + "image_sach";
    					File dir = new File(dirUrl);
    					if (!dir.exists()) {//nếu ko có thư mục thì tạo ra
    						dir.mkdir();
    					}
    				            String fileImg = dirUrl + File.separator + nameimg;
    				            anh = "image_sach/" + nameimg;
    				           File file = new File(fileImg);//tạo file
    				            try {
    				               fileItem.write(file);//lưu file
    				              System.out.println("UPLOAD THÀNH CÔNG...!");
    				              System.out.println("Đường dẫn lưu file là: "+fileImg);
    				 } catch (Exception e) {
    				    e.printStackTrace();
    				}
    			}
    		 }
    			else//Neu la control
    			{
    				String item=fileItem.getFieldName();
    				if(item.equals("masach"))
    					masach = fileItem.getString();
    				if(item.equals("tensach"))
    					 tensach = fileItem.getString();
    				if(item.equals("maloai"))
    					 maloai = fileItem.getString();
    				if(item.equals("tacgia"))
    					tacgia = fileItem.getString();
    				if(item.equals("soluong"))
    					soluong = Long.parseLong(fileItem.getString());
    				if(item.equals("gia"))
    					gia = Long.parseLong(fileItem.getString());
    			}
    			}
    		
    		} catch (FileUploadException e) {
    			e.printStackTrace();
    		}


            
            // Kiểm tra đầu vào hợp lệ
           {
                
                // Tạo đối tượng sách và thêm vào cơ sở dữ liệu
                Sach s = new Sach(masach, tensach, tacgia, soluong, gia, anh, maloai);
                SachBo sBo = new SachBo();
                sBo.addsach(s);

                // Chuyển hướng về trang quản trị sau khi thành công
                response.sendRedirect("adminHomeController");
                return; // Thoát sớm sau khi chuyển hướng
            }
      }catch (Exception e) {
		// TODO: handle exception
    	  request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin và đảm bảo dữ liệu hợp lệ.");
    	  RequestDispatcher rd = request.getRequestDispatcher("addsach.jsp");
          
          rd.forward(request, response);
	}
   }

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

            doGet(request, response);
    }
    
}

