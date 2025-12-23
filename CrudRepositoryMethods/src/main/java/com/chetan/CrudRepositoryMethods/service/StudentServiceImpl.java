package com.chetan.CrudRepositoryMethods.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.chetan.CrudRepositoryMethods.model.Student;
import com.chetan.CrudRepositoryMethods.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentServiceI {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public boolean saveStudent(Student stu) {
		Student eMployee = studentRepository.save(stu);
		if (eMployee != null) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean saveAllStudent(List<Student> students) {
		List<Student> saveAll = (List<Student>) studentRepository.saveAll(students);
		if (saveAll.isEmpty()) {
			return false;
		} else {
			return true;
		}
	}

	@Override
	public Student getStudentById(int sid) {
		 Student student = studentRepository.findById(sid).get();
		return student;
	}

	@Override
	public List<Student> getAllStudentMp(List<Integer> ids) {
		List<Student> allById = (List<Student>) studentRepository.findAllById(ids);
		return allById;
	}

	@Override
	public List<Student> getAllRecords() {
		List<Student> all = (List<Student>) studentRepository.findAll();
		return all;
	}

	@Override
	public boolean checkRecord(int sid) {
		boolean existsById = studentRepository.existsById(sid);
		return existsById;
	}

	@Override
	public long countNoRecords() {
		long count = studentRepository.count();
		return count;
	}

	@Override
	public String deleteStudentById(int sid) {
		boolean existsById = studentRepository.existsById(sid);
		if (existsById) {
			studentRepository.deleteById(sid);
			return "Record Deleted";
		} else {

			return "Record not deleted";
		}
	}

	public String deleteStudentByEntity(Student student) {
		int sid = student.getSid();
		boolean existsById = studentRepository.existsById(sid);
		if (existsById) {
			studentRepository.delete(student);
			return "Record Deleted";
		} else {

			return "Record not deleted";
		}
	}

	@Override
	public String deleteAllStudentByMp(List<Integer> ids) {
		List<Student> all = (List<Student>) studentRepository.findAll();
		if (all.isEmpty()) {
			return "record not deleted";
		} else {
			studentRepository.deleteAllById(ids);
			return "Record deleted";
		}

	}

	public String deleteAllRecords() {
		List<Student> all = (List<Student>) studentRepository.findAll();
		if (all.isEmpty()) {
			return "Record not deleted";
		} else {
			studentRepository.deleteAll();
			return "All Record deleted";
		}
	}

	public Page<Student> userpagination() {
		PageRequest pageRequest = PageRequest.of(1, 3);
		Page<Student> all = studentRepository.findAll(pageRequest);
		return all;
	}
	
	public List <Student> sortingStudent()
	{
		List<Student> allAsc = studentRepository.findAll(Sort.by("sid").descending());
		return allAsc;
	}
	

	@Override
	public List<Student> getAllStudentByCustomQry() {
		 List<Student> allStudent = studentRepository.getAllStudent();
		 	return allStudent;
	}
	
	public Student getStudentByIdCustomQry(int sid)
	{
		Student studentById = studentRepository.getStudentById(sid);
		return studentById;
	}
	
	public Student getStudentBySQLCustomQry(int sid)
	{
		Student studentBySQL = studentRepository.getStudentBySQL(sid);
		return studentBySQL;
	}
	
	public Student loginCheckHqlCusQry(String semail,String spass)
	{
		Student loginCheckHql = studentRepository.loginCheckHql(semail, spass);
		return loginCheckHql;
	}
	
	public Student loginCheckSqlCusQry(String semail,String spass)
	{
		Student loginCheckSql = studentRepository.loginCheckSql(semail, spass);
		return loginCheckSql;
	}
	
	public Student findBySidFBy(int sid)
	{
		Student bySid = studentRepository.findBySid(sid);
		return bySid;
	}

	public Student findBysnameFBy(String sname)
	{
		Student bysname = studentRepository.findBysname(sname);
		return bysname;
	}

	public Student findBySnameAndSpassFBy(String sName, String sPass)
	{
		Student bySnameAndSpass = studentRepository.findBySnameAndSpass(sName, sPass);
		return bySnameAndSpass;
	}

	public List<Student> findBySnameOrSpassFBy(String sName, String sPass)
	{
		List<Student> bySnameOrSpass = studentRepository.findBySnameOrSpass(sName, sPass);
		return bySnameOrSpass;
	}

	public List<Student> findBySrankLessThanFBy(int sRank)
	{
		List<Student> bySrankLessThan = studentRepository.findBySrankLessThan(sRank);
		return bySrankLessThan;
	}

	public List<Student> findBySrankLessThanEqualFBy(int srank)
	{
		List<Student> lessThanEqual = studentRepository.findBySrankLessThanEqual(srank);
		return lessThanEqual;
	}

	public List<Student> findBySidGreaterThanFBy(int sId)
	{
		List<Student> greaterThan = studentRepository.findBySidGreaterThan(sId);
		return greaterThan;
	}

	public List<Student> findBySidGreaterThanEqualFBy(int sId)
	{
		List<Student> greaterThanEqual = studentRepository.findBySidGreaterThanEqual(sId);
		return greaterThanEqual;
	}

	@Override
	public List<Student> findBySidBetweenFBy(int sId1, int sId2) {
		List<Student> sidBetween = studentRepository.findBySidBetween(sId1, sId2);
		return sidBetween;
	}

	
	

}
