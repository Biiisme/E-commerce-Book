<%@page import="SachModal.Sach"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Trang chủ</title>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
   	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
   	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>

	<!--  HEADER -->
	<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
		<div class="container-fluid">
			<div class="navbar-header">
				<a class="navbar-brand" href="adminHomeController">Trang chủ</a>
			</div>
			<button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
			<div class="collapse navbar-collapse" id="navbarNav">
				<ul class="navbar-nav">	
					<li class="nav-item"><a class="nav-link" href="xacnhanController">Xác nhận đặt hàng</a></li>
					<li class="nav-item"><a class="nav-link" href="datHangController">Hàng đã mua</a></li>
					<li class="nav-item"><a class="nav-link" href="addsachController">Thêm Sách</a></li>
				</ul>
				<ul class="navbar-nav ms-auto">
					<%
					String admin = (String)session.getAttribute("dnadmin");
					if(session.getAttribute("dnadmin") !=null){
					%>
					<li class="nav-item"><a class="nav-link" href=""><span class="glyphicon glyphicon-user"></span>
							xin chao <%=admin%></a></li>
					<%

					} else {
					%>
					<li class="nav-item" type="button" data-bs-toggle="modal" data-bs-target="#myModal"><a class="nav-link" href="dangnhap.jsp"><span
							class="glyphicon glyphicon-user"></span>Đăng nhập</a></li>
					<%
					}
					%>
					<li class="nav-item"><a class="nav-link" href="logoutController"><span
							class="glyphicon glyphicon-log-in"></span>Đăng xuất</a></li>
				</ul>
			</div>
		</div>
	</nav>
	
	
	
	</div>
	<!-- CONTAINER -->
	<div class="container">	
	<!-- Trả sách về 1 session -->
	<%
	ArrayList<Sach> listSearch = new ArrayList<Sach>();
	listSearch = (ArrayList<Sach>)request.getAttribute("listSearch");
// HIỂN THỊ TẤT CẢ CÁC CART DANH SÁCH %>
		<div class="row">
			<!--HIỂN THỊ LOẠI SÁCH  -->
			<%@ include file="Layouts/SelectLoaiSach.jsp" %>
			<!-- CHỌN MÃ LOẠI HIỂN THỊ SÁCH -->
			<div class="col-sm-8">
				<h3 class="text-center">Danh sách các Sách</h3>
				<hr>
				<%
				int n = listSearch.size();
				for (int i = 0; i < n; i++) {
				%>
				
				<div class="row">
					<div class="col-sm-4">
						<div class="card mb-4" style="height: 450px">
						<img class="card-img-top"src="<%=listSearch.get(i).getAnh()%>">
						<div class="card-body">
						<h5 class="card-title text-center"><%=listSearch.get(i).getTenSach()%></h5>
						<p class="card-text text-center">Giá bán :<%=listSearch.get(i).getGia()%> đồng</p>
						</div>
						<form action="xoaSachController" method="get">
						<div class="d-flex justify-content-center pb-4">
							<button type="submit" name="datmua" value="<%=listSearch.get(i).getMaSach()%>">
						<img src="https://minhkhai.com.vn/store/images/buynow.jpg"></button>
						<button type="submit" class="btn btn-sm btn-danger" name="deleteSach" style=" margin-left: 15px;" value="<%=listSearch.get(i).getMaSach()%>">
							<i class="fa fa-trash"></i>
						</button>
						</div>
						</form>
						<form action="addsachController" method="get">
						<div class="d-flex justify-content-center pb-4">
							
						
						<button type="submit" class="btn btn-sm btn-danger" name="suaSach" style=" margin-left: 15px;" value="<%=listSearch.get(i).getMaSach()%>">
							<i class="fa fa-trash"></i>
						</button>
						</div>
						</form>
						
						
			</div>
					</div>
					<%
					i++;
					if (i < n) {
					%>
					<div class="col-sm-4">
						<div class="card mb-4" style="height: 450px">
						<img class="card-img-top"src="<%=listSearch.get(i).getAnh()%>">
						<div class="card-body">
						<h5 class="card-title text-center"><%=listSearch.get(i).getTenSach()%></h5>
						<p class="card-text text-center">Giá bán :<%=listSearch.get(i).getGia()%> đồng</p>
						</div>
						<form action="xoaSachController" method="get">
						<div class="d-flex justify-content-center pb-4">
							<button type="submit" name="datmua" value="<%=listSearch.get(i).getMaSach()%>">
						<img src="https://minhkhai.com.vn/store/images/buynow.jpg"></button>
						<button type="submit" class="btn btn-sm btn-danger" name="deleteSach" style=" margin-left: 15px;" value="<%=listSearch.get(i).getMaSach()%>">
							<i class="fa fa-trash"></i>
							</button>
							<button type="submit" class="btn btn-sm btn-danger" name="suaSach" style=" margin-left: 15px;" value="<%=listSearch.get(i).getMaSach()%>">
							<i class="fa fa-trash"></i>
						</button>
						</div>
						</form>
						
			</div>
					</div>
					<%
					}
					%>
					<%
					i++;
					if (i < n) {
					%>
					<div class="col-sm-4">
						<div class="card mb-4" style="height: 450px">
						<img class="card-img-top"src="<%=listSearch.get(i).getAnh()%>">
						<div class="card-body">
						<h5 class="card-title text-center"><%=listSearch.get(i).getTenSach()%></h5>
						<p class="card-text text-center">Giá bán :<%=listSearch.get(i).getGia()%> đồng</p>
						</div>
						<form action="xoaSachController" method="get">
						<div class="d-flex justify-content-center pb-4">
							<button type="submit" name="datmua" value="<%=listSearch.get(i).getMaSach()%>">
						<img src="https://minhkhai.com.vn/store/images/buynow.jpg"></button>
						<div class="">
						<button type="submit" class="btn btn-sm btn-danger" name="deleteSach" style=" margin-left: 15px;" value="<%=listSearch.get(i).getMaSach()%>">
							<i class="fa fa-trash "></i>
							</button>
						</div>
						</div>
						</form>
			</div>
					</div>
					<%
					}
					%>
				</div>
				<%
				}
				%>
				
			</div>
			
			
			
			<!-- TÌM KIẾM SÁCH -->
			<div class="col-sm-2">
		<h3 class="text-center">Tìm kiếm</h3>
		<hr>
				<form action="adminHomeController">
				<div class="input-group">
				<input type="text" name="search-sach" value="" class="form-control ip-seach"
					placeholder="tìm sách...">
					<button type="submit" class=" btn btn-info">
						<i class="fa fa-search"></i> </button>
				</div>
				</form>
				
		</div>
		</div>
</div>
<!-- Phân trang -->
				<div class="row">
					<nav aria-label="Page navigation example" class="text-center">
						<ul class="pagination justify-content-center">
							<%
            int totalPages = (Integer) request.getAttribute("totalPages");
            int currentPage = (Integer) request.getAttribute("currentPage");
            int maxDisplay = 20; // Giới hạn số trang tối đa hiển thị

           

            // Hiển thị phân trang rút gọn nếu tổng số trang lớn hơn maxDisplay
            if (totalPages > maxDisplay) {
                // Hiển thị trang đầu
                for (int i = 1; i <= 2; i++) {
                    if (i == currentPage) {
            %>
							<li class="page-item active" aria-current="page"><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    } else {
            %>
							<li><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    }
                }
                
                // Hiển thị dấu "..." sau các trang đầu
                if (currentPage > 5) {
            %>
							<li class="disabled"><a href="#">...</a></li>
							<%
                }

                // Hiển thị các trang gần trang hiện tại
                for (int i = Math.max(3, currentPage - 2); i <= Math.min(totalPages - 2, currentPage + 2); i++) {
                    if (i == currentPage) {
            %>
							<li class="active"><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    } else {
            %>
							<li><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    }
                }

                // Hiển thị dấu "..." trước các trang cuối
                if (currentPage < totalPages - 4) {
            %>
							<li class="disabled"><a href="#">...</a></li>
							<%
                }

                // Hiển thị hai trang cuối
                for (int i = totalPages - 1; i <= totalPages; i++) {
                    if (i == currentPage) {
            %>
							<li class="active"><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    } else {
            %>
							<li><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    }
                }

            } else { 
                // Hiển thị toàn bộ các trang nếu tổng số trang <= maxDisplay
                for (int i = 1; i <= totalPages; i++) {
                    if (i == currentPage) {
            %>
							<li class="active"><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    } else {
            %>
							<li><a href="?page=<%= i %>"><%= i %></a></li>
							<%
                    }
                }
            }

           %>
						</ul>
					</nav>
				</div>

			</div>
	
		
	</div>


	<!--MODAL FORM ĐĂNG NHẬP  -->
	
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>