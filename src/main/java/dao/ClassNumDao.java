package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.ClassNum;
import bean.School;

public class ClassNumDao extends Dao {
	
	public ClassNum get(String class_num, School school) throws Exception {
		
		ClassNum classNum = new ClassNum();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		
		try{
			String sql="select * from class_num where school_cd=? and class_num=?";
			statement = connection.prepareStatement(sql);
			statement.setString(1, school.getCd());
			statement.setString(2, class_num);
			
			ResultSet resultSet = statement.executeQuery();
			
			if (resultSet.next()) {
				classNum = new ClassNum();
				classNum.setSchool(school);
				classNum.setClass_num(resultSet.getString("class_num"));
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (statement != null) {
				try {statement.close();} catch (SQLException sqle) {throw sqle;}
			}
		}
		if (connection != null) {
			try {connection.close();} catch (SQLException sqle) {throw sqle;}
		}
		return classNum;
	}
	
	public List<String> filter(School school) throws Exception {
		List<String> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		
		try { 
			String sql = "select class_num from class_num where school_cd = ? order by class_num asc";
			statement = connection.prepareStatement(sql);
			statement.setString(1, school.getCd());
			
			ResultSet resultSet = statement.executeQuery();
			
			while (resultSet.next()) {
				list.add(resultSet.getString("class_num"));
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		
		return list;
	
	}
	
	public boolean save(ClassNum classnum) throws Exception {
		Connection connection = getConnection();
		PreparedStatement statement = null;
		int count = 0;
		
		try { 
			ClassNum old = get(classnum.getClass_num(),classnum.getSchool());
			if (old == null) {
				String sql = "insert into class_num (school_cd class_num valuse(?, ?)";
				
				statement = connection.prepareStatement(sql);
				statement.setString(1, classnum.getSchool().getCd());
				statement.setString(2, classnum.getClass_num());
				
				count = statement.executeUpdate();
			} else {
				return true;
			}
		} catch (Exception e) {
			throw e;
		} finally { 
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		
		return count > 0;
		
	}
	
	public boolean save(ClassNum classnum, String newClassNum) throws Exception {
		Connection connection = getConnection();
		PreparedStatement statement = null;
		int count = 0;
		
		try {
			String sql = "insert into class_num (class_num_cd, class_num) valuse(?,?)";
			statement = connection.prepareStatement(sql);
			statement.setString(1, newClassNum);
			statement.setString(2, classnum.getSchool().getCd());
			statement.setString(3, classnum.getClass_num());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			throw e;
		} finally {
			if (statement != null) statement.close();
			if (statement != null) statement.close();
		}
		
		return count > 0;
		
	}

}





