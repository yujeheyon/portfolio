<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<c:set var="formName" value="${param.formName}" />
<c:set var="errors" value="${requestScope['org.springframework.validation.BindingResult.'.concat(formName)]}" />
<c:if test="${errors != null and errors.hasErrors()}">
    <div class="alert alert-danger" role="alert">
        <c:forEach var="err" items="${errors.allErrors}">
            <div>
                <c:out value="${err.defaultMessage}" />
            </div>
        </c:forEach>
    </div>
</c:if>