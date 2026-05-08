<%-- 学生変更JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="content">
        <section>
            <h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">学生情報変更</h2>
            <form action="StudentUpdateExecute.action" method="post">
                <div class="mb-3">
                    <label class="form-label" for="ent_year">入学年度</label>
                    <select class="form-select" id="ent_year" name="ent_year">
                        <c:forEach var="year" items="${ent_year_set}">
                            <%-- DBの値と一致する場合にselectedを付与 --%>
                            <option value="${year}" <c:if test="${year == student.entYear}">selected</c:if>>${year}</option>
                        </c:forEach>
                    </select>
                </div>
 
                <div class="mb-3">
                    <label class="form-label" for="no">学生番号</label>
                    <%-- 学生番号は変更不可のためreadonly --%>
                    <input class="form-control" type="text" id="no" name="no" value="${student.no}" readonly />
                </div>
 
                <div class="mb-3">
                    <label class="form-label" for="name">氏名</label>
                    <input class="form-control" type="text" id="name" name="name" value="${student.name}" required maxlength="30" placeholder="氏名を入力してください" />
                </div>
 
                <div class="mb-3">
                    <label class="form-label" for="class_num">クラス</label>
                    <select class="form-select" id="class_num" name="class_num">
                        <c:forEach var="num" items="${class_num_set}">
                            <option value="${num}" <c:if test="${num == student.classNum}">selected</c:if>>${num}</option>
                        </c:forEach>
                    </select>
                </div>
 
                <div class="form-check mb-4">
                    <input class="form-check-input" type="checkbox" id="is_attend" name="is_attend" value="true" <c:if test="${student.isAttend()}">checked</c:if>>
                    <label class="form-check-label" for="is_attend">在学中</label>
                </div>
 
                <button class="btn btn-secondary" type="submit">変更</button>
            </form>
            <div class="mt-3">
                <a href="StudentList.action">戻る</a>
            </div>
        </section>
    </c:param>
</c:import>
 