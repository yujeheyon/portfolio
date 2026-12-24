<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>Product Detail</title>
<%@ include file="../layout/header.jsp" %>
    <h3><c:out value="${product.name}" /></h3>
    <p>가격: <c:out value="${product.price}" /></p>
    <p>상품 설명: <c:out value="${product.description}" /></p>

    <h5 class="text-danger"><c:out value="${fn:length(product.reviewList)}" />개의 리뷰가 있습니다.</h5>
    <div>
        <ul>
            <c:forEach var="review" items="${product.reviewList}">
                <li><c:out value="${review.content}" /></li>
            </c:forEach>
        </ul>
    </div>

    <form action="${pageContext.request.contextPath}/review/create/${product.id}" method="post">
        <div>
            <textarea class="form-control" name="content" id="content" row="10"></textarea>
        </div>
        <input class="btn btn-outline-secondary" type="submit" value="리뷰 등록">
    </form>
<%@ include file="../layout/footer.jsp" %>