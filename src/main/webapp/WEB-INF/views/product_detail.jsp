<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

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

    <form:form action="${pageContext.request.contextPath}/review/create/${product.id}" modelAttribute="reviewForm" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="formName" value="reviewForm" />
        </jsp:include>
        <div>
            <textarea class="form-control" name="content" id="content" row="10"></textarea>
        </div>
        <input class="btn btn-outline-secondary" type="submit" value="리뷰 등록">
    </form:form>
<%@ include file="../layout/footer.jsp" %>