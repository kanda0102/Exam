package scoremanager.main;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {
	
	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
 
        // 1. パラメータの取得
        String no = req.getParameter("no");
        String name = req.getParameter("name");
        int entYear = Integer.parseInt(req.getParameter("ent_year"));
        String classNum = req.getParameter("class_num");
        // チェックボックスはチェックがない場合nullになる
        boolean isAttend = req.getParameter("is_attend") != null;
 
        // 2. Studentオブジェクトの作成・値セット
        Student student = new Student();
        student.setNo(no);
        student.setName(name);
        student.setEntYear(entYear);
        student.setClassNum(classNum);
        student.setAttend(isAttend);
        student.setSchool(teacher.getSchool());
 
        // 3. DB更新処理
        StudentDao studentDao = new StudentDao();
        studentDao.save(student);
 
        // 4. 学生変更完了画面へフォワード
        req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
	}
}