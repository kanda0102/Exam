package scoremanager.main;
 
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;
 
public class StudentCreateAction extends Action {
	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		HttpSession session = req.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");
		// 1. 入学年度のリストを作成（現在の年の１０年前から１年後まで）
		LocalDate todayDate = LocalDate.now();
		int year = todayDate.getYear();
		List<Integer> entYearSet = new ArrayList<>();
		for (int i = year - 10; i < year + 1; i++) {
			entYearSet.add(i);
		}
		// 2. クラス番号の一覧を取得
		ClassNumDao classNumDao = new ClassNumDao();
		List<String> classSet = classNumDao.filter(teacher.getSchool());
		// 3. JSPへデータをセット
		req.setAttribute("ent_year_set", entYearSet);
		req.setAttribute("class_num_set", classSet);
		// 学生登録画面へフォワード
		req.getRequestDispatcher("student_create.jsp").forward(req, res);
	}
}