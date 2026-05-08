<%-- 学生変更完了JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="content">
        <div id="wrap_box">
            <h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">学生情報変更</h2>
            <div class="text-center mt-5">
                <p class="py-3" style="background-color: #8cc3a9">変更が完了しました</p>
            </div>
            <div class="mt-5">
                <a href="StudentList.action">学生一覧</a>
            </div>
        </div>
    </c:param>
</c:import>
 