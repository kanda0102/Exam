package scoremanager.main;
 
import java.util.HashMap;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;
 
public class StudentCreateExecuteAction extends Action {
	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		HttpSession session = req.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");
		// 1. パラメータの取得
		String entYearStr = req.getParameter("ent_year");
		String no = req.getParameter("no");
		String name = req.getParameter("name");
		String classNum = req.getParameter("class_num");
		// 2. 準備
		StudentDao studentDao = new StudentDao();
		Map<String, String> errors = new HashMap<>();
		// 3. バリデーション
		if (entYearStr == null || entYearStr.equals("0")) {
			errors.put("1", "入学年度を選択してください");
		}
		// 学生番号の重複チェック
		if (no != null && !no.isEmpty()) {
			if (studentDao.get(no) != null) {
				errors.put("2", "学生番号が重複しています");
			}
		}
		// クラスの未選択チェック
		if (classNum == null || classNum.equals("0")) {
		    errors.put("3", "クラスを選択してください");
		}
		// 4. ビジネスロジック
		if (errors.isEmpty()) {
			// エラーがなければ保存
			Student student = new Student();
			student.setNo(no);
			student.setName(name);
			student.setEntYear(Integer.parseInt(entYearStr));
			student.setClassNum(classNum);
			student.setSchool(teacher.getSchool());
			student.setAttend(true); // 新規登録時は在学中
			studentDao.save(student);
			// 完了画面へフォワード
			req.getRequestDispatcher("student_create_done.jsp").forward(req, res);
		} else {
			// エラーがある場合は入力値を保持して入力画面に戻す
			req.setAttribute("errors", errors);
			req.setAttribute("no", no);
			req.setAttribute("name", name);
			req.setAttribute("ent_year", entYearStr);
			req.setAttribute("class_num", classNum);
			// リストを再セットするためにCreateActionのロジックを呼び出す
			new StudentCreateAction().execute(req, res);
		}
	}
}