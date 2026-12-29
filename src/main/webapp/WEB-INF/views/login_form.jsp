<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>Login Form</title>
<%@ include file="../layout/header.jsp" %>
<div class="my-3">
    <form action="${ctx}/user/login" method="post">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
        <c:if test="${param.error != null}">
            <div class="alert alert-danger">
                사용자 ID 또는 비밀번호를 확인해주세요.
            </div>
        </c:if>
        <div class="mb-3">
            <label for="username" class="form-label">사용자 ID</label>
            <input type="text" name="username" id="username" class="form-control">
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">비밀번호</label>
            <input type="password" name="password" id="password" class="form-control">
        </div>
        <button type="submit" class="btn btn-outline-secondary">로그인</button>
    </form>
</div>
<%@ include file="../layout/footer.jsp" %>