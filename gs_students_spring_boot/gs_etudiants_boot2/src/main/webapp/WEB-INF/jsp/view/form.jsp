<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

		<html>

		<head>
			<title>Student Management</title>
			<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
		</head>

		<body class="container mt-4">

			<h2 class="mb-3">Student Form</h2>

			<!-- Hiển thị thông báo -->
			<c:if test="${not empty infoMsg}">
				<div class="alert alert-success">${infoMsg}</div>
			</c:if>
			<c:if test="${not empty errorMsg}">
				<div class="alert alert-danger">${errorMsg}</div>
			</c:if>

			<!-- Form nhập sinh viên -->
			<form:form action="addStudent" modelAttribute="studentModel" method="post" class="row g-3">

				<form:hidden path="id" />

				<div class="col-md-6">
					<label class="form-label">First Name:</label>
					<form:input path="firstName" cssClass="form-control" />
					<form:errors path="firstName" cssClass="text-danger" />
				</div>

				<div class="col-md-6">
					<label class="form-label">Last Name:</label>
					<form:input path="lastName" cssClass="form-control" />
					<form:errors path="lastName" cssClass="text-danger" />
				</div>

				<div class="col-md-6">
					<label class="form-label">Student ID:</label>
					<form:input path="studentId" cssClass="form-control" />
					<form:errors path="studentId" cssClass="text-danger" />
				</div>

				<div class="col-md-6">
					<label class="form-label">Gender:</label>
					<form:input path="gender" cssClass="form-control" />
					<form:errors path="gender" cssClass="text-danger" />
				</div>

				<div class="col-md-6">
					<label class="form-label">Email:</label>
					<form:input path="email" cssClass="form-control" />
					<form:errors path="email" cssClass="text-danger" />
				</div>

				<div class="col-md-6">
					<label class="form-label">Address:</label>
					<form:input path="address" cssClass="form-control" />
					<form:errors path="address" cssClass="text-danger" />
				</div>

				<div class="col-md-6">
					<label class="form-label">Level:</label>
					<form:select path="level" items="${levelList}" cssClass="form-select" />
					<form:errors path="level" cssClass="text-danger" />
				</div>

				<div class="col-12">
					<input type="submit" class="btn btn-primary" value="Save" />
				</div>
			</form:form>

			<hr class="my-4" />

			<h2 class="mb-3">Student List</h2>
			<table class="table table-bordered table-striped">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>First Name</th>
						<th>Last Name</th>
						<th>Student ID</th>
						<th>Gender</th>
						<th>Email</th>
						<th>Address</th>
						<th>Level</th>
						<th>Actions</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="st" items="${studentList}">
						<tr>
							<td>${st.id}</td>
							<td>${st.firstName}</td>
							<td>${st.lastName}</td>
							<td>${st.studentId}</td>
							<td>${st.gender}</td>
							<td>${st.email}</td>
							<td>${st.address}</td>
							<td>${st.level}</td>
							<td>
								<a href="updateStudentForm/${st.id}" class="btn btn-sm btn-warning">Edit</a>
								<a href="deleteStudent/${st.id}" class="btn btn-sm btn-danger"
									onclick="return confirm('Are you sure?')">Delete</a>
							</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>

		</body>

		</html>