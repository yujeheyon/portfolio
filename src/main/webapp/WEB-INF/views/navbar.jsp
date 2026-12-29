<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<nav class="navbar navbar-expand-lg bg-body-tertiary">
    <div class="container-fluid" style="justify-content: left;">
        <a class="navbar-brand" href="${ctx}/product/list">Product</a>
        <div style="display: contents;" class="collapse navbar-collapse" id="navbarSupportedContent">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
            <li class="nav-item">
                <sec:authorize access="isAnonymous()">
                    <a class="nav-link active" aria-current="page" href="${ctx}/user/login">로그인</a>
                </sec:authorize>
                <sec:authorize access="isAuthenticated()">
                    <a class="nav-link active" aria-current="page" href="${ctx}/user/logout">로그아웃</a>
                </sec:authorize>
            </li>
            <li class="nav-item">
                <a class="nav-link" href="${ctx}/user/signup">회원가입</a>
            </li>
            </ul>
        </div>
    </div>
</nav>