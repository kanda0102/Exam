package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action; 

public class StudentUpdateAction extends Action {
	
	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
 
        // 1. リクエストパラメータの取得
        String no = req.getParameter("no");
 
        // 2. DBから学生情報を取得
        StudentDao studentDao = new StudentDao();
        Student student = studentDao.get(no);
 
        // 3. 画面の選択肢の準備
        ClassNumDao classNumDao = new ClassNumDao();
        List<String> classNumSet = classNumDao.filter(teacher.getSchool());
 
        LocalDate todayDate = LocalDate.now();
        int year = todayDate.getYear();
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = year - 10; i < year + 1; i++) {
            entYearSet.add(i);
        }
 
        // 4. JSPにデータをセット
        req.setAttribute("student", student);
        req.setAttribute("class_num_set", classNumSet);
        req.setAttribute("ent_year_set", entYearSet);
 
        // 5. 学生変更画面へフォワード
        req.getRequestDispatcher("student_update.jsp").forward(req, res);
	}
}