<%@page import="KhachHangModal.Khachhang"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
	<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
		<div class="container-fluid">
			<div class="navbar-header">
				<a class="navbar-brand" href="trangChuController">Trang chủ</a>
			</div>
			<button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
			<div class="collapse navbar-collapse" id="navbarNav">
				<ul class="navbar-nav">	
					<li class="nav-item"><a class="nav-link" href="lichsuController">Lịch sử mua hàng</a></li>
					<li class="nav-item"><a class="nav-link" href="datHangController">Hàng đã mua</a></li>
				</ul>
				<ul class="navbar-nav ms-auto">
					<%
					Khachhang kh = (Khachhang)session.getAttribute("dn");
					if(session.getAttribute("dn") !=null){
					%>
					<li class="nav-item"><a class="nav-link" href=""><span class="glyphicon glyphicon-user"></span>
							xin chao <%=kh.getHoten()%></a></li>
					<%

					} else {
					%>
					<li class="nav-item"><a class="nav-link" href="loginController"><span
							class="glyphicon glyphicon-log-in"></span>Đăng nhập</a></li>
					<%
					}
					%>
					<li class="nav-item"><a class="nav-link" href="logoutController"><span
							class="glyphicon glyphicon-log-in"></span>Đăng xuất</a></li>
				</ul>
			</div>
		</div>
	</nav>
	
	
	
	