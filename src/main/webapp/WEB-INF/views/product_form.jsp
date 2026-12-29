<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>Product Form</title>
<%@ include file="../layout/header.jsp" %>
    <h1>제품 등록</h1>
    <form:form action="${pageContext.request.contextPath}/product/create" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="formName" value="productForm" />
        </jsp:include>
        <div class="mb-3">
            <label class="form-label">제품 이름</label>
            <input class="form-control" type="text" name="name" id="name" value="${productForm.name}">
        </div>
        <div class="mb-3">
            <label class="form-label">가격</label>
            <input class="form-control" type="number" name="price" id="price" value="${productForm.price}">
        </div>
        <div class="form-floating">
            <label class="form-label">제품 설명</label>
            <textarea class="form-control" name="description" id="description" rows="5">${productForm.description}</textarea>
        </div>
        <div class="mb-3">
            <input class="btn btn-outline-secondary" type="submit" value="제품 등록">
        </div>
    </form:form>
<%@ include file="../layout/footer.jsp" %>