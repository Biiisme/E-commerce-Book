<%@page import="SachModal.Sach"%>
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
					<li class="nav-item"><a class="nav-link" href="xacNhanController">Xác nhận đặt hàng</a></li>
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
	<%Sach s =(Sach)request.getAttribute("SachSua");
		if(s!=null){
	%>
	<div class="container">	
	<div class="box box-primary">
        <div class="box-body">
            <h1>Sửa sách</h1>
            <form class="form-horizontal" action="SuaSachController" method="post" enctype="multipart/form-data">
                
                <!-- Mã sách -->
                <div class="form-group">
                    <label for="masach" class="col-sm-2 control-label">Mã sách:</label>
                    <div class="col-sm-10">
                        <input type="text" class="form-control" name="masach" placeholder="Nhập mã sách"
                               value="<%=s.getMaSach() %>">
                    </div>
                </div>
                
                <!-- Tên sách -->
                <div class="form-group">
                    <label for="tensach" class="col-sm-2 control-label">Tên sách:</label>
                    <div class="col-sm-10">
                        <input type="text" class="form-control" name="tensach" placeholder="Nhập tên sách"
                               value="<%= s.getTenSach() %>">
                    </div>
                </div>
                
                <!-- Số lượng -->
                <div class="form-group">
                    <label for="soluong" class="col-sm-2 control-label">Số lượng:</label>
                    <div class="col-sm-10">
                        <input type="number" class="form-control" name="soluong" placeholder="Nhập số lượng"
                               value="<%= s.getSoLuong() %>">
                    </div>
                </div>
                
                <!-- Giá -->
                <div class="form-group">
                    <label for="gia" class="col-sm-2 control-label">Giá:</label>
                    <div class="col-sm-10">
                        <input type="number" class="form-control" name="gia" placeholder="Nhập giá"
                               value="<%= s.getGia() %>">
                    </div>
                </div>
                
                <!-- Mã loại -->
                <div class="form-group">
                    <label for="maloai" class="col-sm-2 control-label">Mã loại:</label>
                    <div class="col-sm-10">
                        <input type="text" class="form-control" name="maloai" placeholder="Nhập mã loại"
                               value="<%= s.getMaLoai()%>">
                    </div>
                </div>
                
                <!-- Tác giả -->
                <div class="form-group">
                    <label for="tacgia" class="col-sm-2 control-label">Tác giả:</label>
                    <div class="col-sm-10">
                        <input type="text" class="form-control" name="tacgia" placeholder="Nhập tên tác giả"
                               value="<%= s.getTacGia()%>">
                    </div>
                </div>
                
                <!-- Ảnh sách -->
                <div class="form-group">
                    <label for="anh" class="col-sm-2 control-label">Ảnh sách:</label>
                    <div class="col-sm-10">
                        <input type="file" name="anh" class="file-input" accept="<%=s.getAnh()%>" value="<%= s.getAnh()%>">
                        <br>
                        
                        <img src="<%= s.getAnh() != null ? s.getAnh() : "https://via.placeholder.com/150" %>"
                             class="img-thumbnail" alt="Ảnh sách" style="max-width: 150px;">
                    </div>
                </div>

                <!-- Buttons -->
                <div class="form-group">
                    <div class="col-sm-offset-2 col-sm-10">
                        <button type="submit" class="btn btn-primary">Lưu sách</button>
                        <a href="~/Employee" class="btn btn-default">Quay lại</a>
                    </div>
                </div>

            </form>
        </div>
    </div>
</div>
	<%}else{ %>
<div class="container">	
	<div class="box box-primary">
    <div class="box-body">
	<h1>Thêm sách</h1>
	 <%  %>
        <form class="form-horizontal" action="addsachController" method="post" enctype= "multipart/form-data">
        	
            <div class="form-group">
                <label for="fullName" class="col-sm-2 control-label">Mã sách:</label>
                <div class="col-sm-10">
                    <input type="text" class="form-control" name="masach" placeholder="Nhập mã sách">
                </div>
            </div>
            <div class="form-group">
                <label for="fullName" class="col-sm-2 control-label">Tên sách sách:</label>
                <div class="col-sm-10">
                    <input type="text" class="form-control" name="tensach" placeholder="Nhập tên sách">
                </div>
            </div>
            <div class="form-group">
                <label for="fullName" class="col-sm-2 control-label">Số lượng:</label>
                <div class="col-sm-10">
                    <input type="number" class="form-control" name="soluong" placeholder="Nhập số lượng">
                </div>
            </div>
            <div class="form-group">
                <label for="fullName" class="col-sm-2 control-label">Giá:</label>
                <div class="col-sm-10">
                    <input type="number" class="form-control" name="gia" placeholder="Nhập giá">
                </div>
            </div>
            <div class="form-group">
                <label for="fullName" class="col-sm-2 control-label">Mã loại:</label>
                <div class="col-sm-10">
                    <input type="text" class="form-control" name="maloai" placeholder="Nhập mã loại">
                </div>
            </div>
            
            
            <div class="form-group">
                <label for="address" class="col-sm-2 control-label">Tác giả:</label>
                <div class="col-sm-10">
                    <input type="text" class="form-control" name="tacgia" placeholder="Nhập tên tác giả">
                </div>
            </div>
            
            <div class="form-group">
                <label for="profilePic" class="col-sm-2 control-label">Ảnh sách:</label>
                <div class="col-sm-10">
                    <input type="file" name="anh" class="file-input">
                    <br>
                    <img src="https://via.placeholder.com/150" class="img-thumbnail" alt="Ảnh sách">

                </div>
            </div>
            <div class="form-group">
                <div class="col-sm-offset-2 col-sm-10">
                    <button type="submit" class="btn btn-primary">Lưu sách</button>

                    <a href="~/Employee" class="btn btn-default">
                        Quay lại
                    </a>
                   </div>
                   </div>

        </form>
    </div>
</div>
</div>
<%} %>
</body>
</html>