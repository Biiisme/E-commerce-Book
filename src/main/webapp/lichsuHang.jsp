<%@page import="java.util.List"%>
<%@page import="javax.swing.RepaintManager"%>
<%@page import="temp.Hang"%>
<%@page import="temp.CgioHang" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>	
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
   <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
	<!--ADD CÁC MẶT HÀNG VÀO TRONG TABLE -->
	
	<!-- Navigation Bar -->
	<%@ include file="Layouts/navBar.jsp" %>
	
	

	<div class="container">
		<div class="row">
			
			<div class="col-sm-16">
				<h3 class="text-center">Lịch sử mua hàng</h3>
				<hr>
				<form action="xoaSuaController" method="get">
				<table class="table table-bordered">
					<thead>
						
						<th>Tên hàng</th>
						<th>Giá</th>
						<th>Số lượng</th>
						<th>Thành tiền</th>
						<th>Thao tác</th>
					</thead>
					 
					 	<tr>
					 		
							
							 <td>sadsad</td>
							 
							<td>100000</td>
							<td>100000</td>
							 <td>100000</td>
							 <td>
							 <div class="d-flex justify-content-center">
							 	<button type="submit" class="btn btn-sm btn-primary me-2" name="buttonthanhtoan" value="">
							 	Thanh Toán
							 	</button>
							 	
							 </div>
							 </td>
						 </tr>
					 
				</table>
				
				</form>
				
			</div>		
			
		</div>
	</div>
	
</body>
</html>