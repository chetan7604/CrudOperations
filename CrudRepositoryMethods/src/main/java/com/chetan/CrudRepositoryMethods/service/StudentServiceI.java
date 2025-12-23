package com.chetan.CrudRepositoryMethods.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.chetan.CrudRepositoryMethods.model.Student;

public interface StudentServiceI {

	public boolean saveStudent(Student stu);

	public boolean saveAllStudent(List<Student> students);

	public Student getStudentById(int sid);

	public List<Student> getAllStudentMp(List<Integer> ids);

	public List<Student> getAllRecords();

	public boolean checkRecord(int sid);

	public long countNoRecords();

	public String deleteStudentById(int sid);

	public String deleteStudentByEntity(Student student);

	public String deleteAllStudentByMp(List<Integer> ids);

	public String deleteAllRecords();

	public Page<Student> userpagination();

	public List<Student> sortingStudent();

	public List<Student> getAllStudentByCustomQry();

	public Student getStudentByIdCustomQry(int sid);

	public Student getStudentBySQLCustomQry(int sid);

	public Student loginCheckHqlCusQry(String studentEmail, String studentPass);

	public Student loginCheckSqlCusQry(String semail, String spass);

	public Student findBySidFBy(int sid);

	public Student findBysnameFBy(String sname);

	public Student findBySnameAndSpassFBy(String sName, String sPass);

	public List<Student> findBySnameOrSpassFBy(String sName, String sPass);

	public List<Student> findBySrankLessThanFBy(int sRank);

	public List<Student> findBySrankLessThanEqualFBy(int srank);

	public List<Student> findBySidGreaterThanFBy(int sId);

	public List<Student> findBySidGreaterThanEqualFBy(int sId);

	public List<Student> findBySidBetweenFBy(int sId1, int sId2);

}
