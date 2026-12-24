<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>Product List</title>
<%@ include file="../layout/header.jsp" %>
    <h1>제품 리스트</h1>
    <table class="table table-hover">
        <thead>
            <tr>
                <th>번호</th>
                <th>제품명</th>
                <th>가격</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="product" items="${paging.content}" varStatus="loop">
                <tr>
                    <td>${paging.totalElements - (paging.number * paging.size) - loop.index}</td>
                    <td>
                        <a href="${ctx}/product/detail/${product.id}">
                            <c:out value="${product.name}" />
                        </a>
                        <c:if test="${fn:length(product.reviewList) > 0}">
                            <span class="text-danger small ms-2">[${fn:length(product.reviewList)}]</span>
                        </c:if>
                    </td>
                    <td>${product.price}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <c:if test="${!paging.isEmpty()}">
        <ul class="pagination justify-content-center">
            <li class="page-item ${!paging.hasPrevious() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number - 1}"><span>이전</span></a>
            </li>
            <c:forEach var="page" begin="0" end="${paging.totalPages - 1}">
                <c:if test="${page >= (paging.number / 5) * 5 and page <= (paging.number / 5) * 5 + 5}">
                    <li class="page-item ${page == paging.number ? 'active' : ''}">
                        <a class="page-link" href="?page=${page}">${page + 1}</a>
                    </li>
                </c:if>
            </c:forEach>
            <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number + 1}"><span>다음</span></a>
            </li>
        </ul>
    </c:if>

    <a href="${ctx}/product/create" class="btn btn-outline-secondary">제품 등록하기</a>
<%@ include file="../layout/footer.jsp" %>