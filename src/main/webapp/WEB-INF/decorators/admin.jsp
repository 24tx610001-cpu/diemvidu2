<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!doctype html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title><sitemesh:write property='title'/></title>

<link
	href="https://cdn.jsdelivr.net/npm/bootswatch@5.3.8/dist/lux/bootstrap.min.css"
	rel="stylesheet">
	
</head>
<body>

	<div class="container">
		<div class="row">
			<%@ include file="/common/admin/header.jsp"%>
		</div>
		<hr>
		<div class="row">
            
			<!-- 2. Sửa lại layout grid cho đúng (3 + 9 = 12 cột) -->
			<div class="col-3">
				<%@ include file="/common/admin/left.jsp"%>
			</div>

			<div class="col-9">
				<sitemesh:write property="body" />
			</div>
		</div>
		<hr>
		<div class="row">
			<%@ include file="/common/footer.jsp"%>
		</div>

	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
		crossorigin="anonymous"></script>
</body>
</html>

