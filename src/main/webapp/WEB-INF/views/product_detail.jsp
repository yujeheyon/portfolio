<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>Product Detail</title>
<%@ include file="../layout/header.jsp" %>
<div class="card my-3">
    <h3 class="card-header"><c:out value="${product.name}" /></h3>
    <div class="card-body">
        <p>가격: <c:out value="${product.price}" /></p>
        <p>상품 설명: <c:out value="${product.description}" /></p>
    </div>
    <div class="d-flex justify-content-end">
        <div class="badge bg-light text-dark p-2 text-start">
            <div class="mb-2">
                <c:if test="${product.author != null}">
                    <c:out value="${product.author.username}" />
                </c:if>
            </div>
        </div>
    </div>
    <div class="my-3">
        <c:if test="${pageContext.request.userPrincipal != null and product.author != null and pageContext.request.userPrincipal.name == product.author.username}">
            <a href="${ctx}/product/modify/${product.id}" class="btn btn-outline-secondary">수정</a>
            <a href="javascript:void(0);" data-uri="${ctx}/product/delete/${product.id}" class="btn btn-outline-secondary delete">삭제</a>
        </c:if>
    </div>
</div>
<div>
    <div class="my-3">
        <h5 class="text-danger"><c:out value="${fn:length(product.reviewList)}" />개의 리뷰가 있습니다.</h5>
    </div>
    <c:forEach var="review" items="${product.reviewList}">
        <div class="card my-3">
            <div class="card-body">
                <c:out value="${review.content}" />
            </div>
            <div class="d-flex justify-content-end">
                <div class="badge bg-light text-dark p-2 text-start">
                    <div class="mb-2">
                        <c:if test="${review.author != null}">
                            <c:out value="${review.author.username}" />
                        </c:if>
                    </div>
                    <div>${review.formattedCreateDate}</div>
                </div>
            </div>
            <div class="my-3">
                <c:if test="${pageContext.request.userPrincipal != null and review.author != null and pageContext.request.userPrincipal.name == review.author.username}">
                    <a href="${ctx}/review/modify/${review.id}" class="btn btn-outline-secondary">수정</a>
                    <a href="javascript:void(0);" data-uri="${ctx}/review/delete/${review.id}" class="btn btn-outline-secondary delete">삭제</a>
                </c:if>
            </div>
        </div>
    </c:forEach>
</div>

<div>
    <form:form action="${pageContext.request.contextPath}/review/create/${product.id}" modelAttribute="reviewForm" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="formName" value="reviewForm" />
        </jsp:include>
        <div>
            <sec:authorize access="isAnonymous()">
                <form:textarea path="content" disabled="true" cssClass="form-control" rows="10" />
            </sec:authorize>
            <sec:authorize access="isAuthenticated()">
                <form:textarea path="content" cssClass="form-control" rows="10" />
            </sec:authorize>
        </div>
        <input class="btn btn-outline-secondary" type="submit" value="리뷰 등록">
    </form:form>
</div>
<script type="text/javascript">
    const delete_elements = document.getElementsByClassName("delete");
    Array.from(delete_elements).forEach(function(element)
    {
        element.addEventListener('click', function()
        {
            if(confirm("정말로 삭제하시겠습니까?"))
            {
                location.href = this.dataset.uri;   
            }
        });
    });
</script>
<%@ include file="../layout/footer.jsp" %>