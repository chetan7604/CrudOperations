 package com.chetan.CrudRepositoryMethods.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RestController;

import com.chetan.CrudRepositoryMethods.model.Student;
import com.chetan.CrudRepositoryMethods.service.StudentServiceI;

@RestController
public class StudentController {
	
	@Autowired
	private StudentServiceI studentServiceI;
	
	public String saveStudent(Student stu) {
		boolean saveStudent = studentServiceI.saveStudent(stu);
		if(saveStudent) {
			return "Student saved succsessfully";
		}else
		{
			return "student not saved";
		}
		
	} 
	
	public String saveAllStudent(List<Student> students)
	{
		boolean saveAllStudent = studentServiceI.saveAllStudent(students);
		if(saveAllStudent)
		{
			return "save all student";
		}else
		{
			return "records not save";
		}
	}
	
	public Student getStudentById(int sid)
	{
		Student studentById = studentServiceI.getStudentById(sid);
		return studentById;
	}
	
	public List<Student> getAllStudentMp(List<Integer> ids)
	{
		List<Student> allStudentMp = studentServiceI.getAllStudentMp(ids);
		return allStudentMp;
	}
	
	public List<Student> getAllRecords() 
	{
		List<Student> allRecords = studentServiceI.getAllRecords();
		return allRecords;
		
	}
	
	public boolean checkRecord(int sid)
	{
		boolean checkRecord = studentServiceI.checkRecord(sid);
		return checkRecord;
	}
	
	public long countNoRecords() 
	{
		long countNoRecords = studentServiceI.countNoRecords();
		return countNoRecords;
	}
	
	public String deleteStudentById(int sid)
	{
		String deleteStudentById = studentServiceI.deleteStudentById(sid);
		return deleteStudentById;
	}

	public String deleteStudentByEntity (Student student)
	{
		String deleteStudentByEntity = studentServiceI.deleteStudentByEntity(student);
		return deleteStudentByEntity;
		
	}
	
	public String deleteAllStudentByMp(List<Integer> ids)
	{
		String deleteAllStudentByMp = studentServiceI.deleteAllStudentByMp(ids);
		
		return deleteAllStudentByMp;
	}
	
	public String deleteAllRecords()
	{
		String deleteAllRecords = studentServiceI.deleteAllRecords();
		return deleteAllRecords;
	}
	
	public Page<Student> userpagination()
	{
		Page<Student> userpagination = studentServiceI.userpagination();
		return userpagination;
	}
	
	public List <Student> sortingStudent()
	{
		List<Student> sortingStudent = studentServiceI.sortingStudent();
		return sortingStudent;
	}
	
	public List<Student> getAllStudentByCustomQry()
	{
		List<Student> allStudentByCustomQry = studentServiceI.getAllStudentByCustomQry();
		return allStudentByCustomQry;
	}
	
	public Student getStudentByIdCustomQry(int sid)
	{
		Student studentByIdCustomQry = studentServiceI.getStudentByIdCustomQry(sid);
		
		return studentByIdCustomQry;
	}
	
	public Student getStudentBySQLCustomQry(int sid)
	{
		Student studentBySQLCustomQry = studentServiceI.getStudentBySQLCustomQry(sid);
		return studentBySQLCustomQry;
	}
	
	public Student loginCheckHqlCusQry(String semail,String spass)
	{
		Student loginCheckHqlCusQry = studentServiceI.loginCheckHqlCusQry(semail, spass);
		return loginCheckHqlCusQry;
	}
	
	public Student loginCheckSqlCusQry(String semail,String spass)
	{
		Student loginCheckSqlCusQry = studentServiceI.loginCheckSqlCusQry(semail, spass);
		return loginCheckSqlCusQry;
		
	}
	
	public Student findBySidFBy(int sid)
	{
		Student bySidFBy = studentServiceI.findBySidFBy(sid);
		return bySidFBy;
	}

	public Student findBysnameFBy(String sname)
	{
		Student bysnameFBy = studentServiceI.findBysnameFBy(sname);
		return bysnameFBy;
	}

	public Student findBySnameAndSpassFBy(String sName, String sPass)
	{
		Student snameAndSpassFBy = studentServiceI.findBySnameAndSpassFBy(sName, sPass);
		return snameAndSpassFBy;
	}

	public List<Student> findBySnameOrSpassFBy(String sName, String sPass)
	{
		List<Student> snameOrSpassFBy = studentServiceI.findBySnameOrSpassFBy(sName, sPass);
		return snameOrSpassFBy;
	}

	public List<Student> findBySrankLessThanFBy(int sRank)
	{
		List<Student> lessThanFBy = studentServiceI.findBySrankLessThanFBy(sRank);
		return lessThanFBy;
	}

	public List<Student> findBySrankLessThanEqualFBy(int srank)
	{
		List<Student> lessThanEqualFBy = studentServiceI.findBySrankLessThanEqualFBy(srank);
		return lessThanEqualFBy;
	}

	public List<Student> findBySidGreaterThanFBy(int sId)
	{
		List<Student> greaterThanFBy = studentServiceI.findBySidGreaterThanFBy(sId);
		return greaterThanFBy;
	}

	public List<Student> findBySidGreaterThanEqualFBy(int sId)
	{
		List<Student> greaterThanEqualFBy = studentServiceI.findBySidGreaterThanEqualFBy(sId);
		return greaterThanEqualFBy;
	}

	public List<Student> findBySidBetweenFBy(int sId1, int sId2)
	{
		List<Student> sidBetweenFBy = studentServiceI.findBySidBetweenFBy(sId1, sId2);
		return sidBetweenFBy;
	}

	
	
}
