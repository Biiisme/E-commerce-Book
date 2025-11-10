<%@page import="XacNhanModal.xacnhan"%>
<%@page import="java.util.ArrayList"%>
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
	
	<%
	ArrayList<xacnhan> ds = new ArrayList<xacnhan>();
	ds = (ArrayList<xacnhan>)request.getAttribute("dsxn");
%>
	<div class="container">
		<div class="row">
			
			<div class="col-sm-16">
				<h3 class="text-center">Xác nhận đơn hàng</h3>
				<hr>
				<form action="xacnhanController" method="get">
				<table class="table table-bordered">
					<thead>
						
						<th>Họ tên</th>
						<th>Ngày mua</th>
						<th>Số lượng</th>
						<th>Giá tiền</th>
						<th>Thành tiền</th>
						<th> </th>
					</thead>
						 <%
						int n = ds.size();
						for (int i = 0; i < n; i++) {
						%>
					 	<tr>
					 		
							<td><%=ds.get(i).getHoten() %></td>
							<td><%=ds.get(i).getNgaymua()%></td>
							<td><%=ds.get(i).getExpr1() %></td>
							<td><%=ds.get(i).getExpr2() %></td>
							<td><%=ds.get(i).getThanhtien()%></td>
							<%if(!ds.get(i).isDamua()) {%>
							<td>
							 <div class="d-flex justify-content-center">
							 	<button type="submit" class="btn btn-sm btn-primary me-2" name="buttonthanhtoan" value="<%=ds.get(i).getMahoadon()%>">
							 	Xác nhận
							 </button>
							 </div>
							 </td>
							 <%}} %>
						 </tr>
					 
				</table>
				
				</form>
				
			</div>		
			
		</div>
	</div>
	
</body>
</html>