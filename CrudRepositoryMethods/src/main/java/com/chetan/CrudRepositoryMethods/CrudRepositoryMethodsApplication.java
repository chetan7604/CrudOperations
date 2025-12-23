package com.chetan.CrudRepositoryMethods;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Page;

import com.chetan.CrudRepositoryMethods.controller.StudentController;
import com.chetan.CrudRepositoryMethods.model.Student;

@SpringBootApplication
public class CrudRepositoryMethodsApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(CrudRepositoryMethodsApplication.class, args);
		StudentController studentController = context.getBean(StudentController.class);
		
		
		
//		String saveStudent = studentController.saveStudent(stu);
//		System.out.println(saveStudent);
	
//		String saveAllStudent = studentController.saveAllStudent(list);
//		System.out.println(saveAllStudent);
		
//		Student studentById = studentController.getStudentById(8);
//		System.out.println(studentById);
		
//		List<Integer> list=new ArrayList<>();
//		list.add(2);
//		list.add(5);
//		
//		List<Student> allStudentMp = studentController.getAllStudentMp(list);
//		System.out.println(allStudentMp);
		
//		List<Student> allRecords = studentController.getAllRecords();
//		System.out.println(allRecords);
		
//		boolean checkRecord = studentController.checkRecord(6);
//		System.out.println(checkRecord);
//		
//		long countNoRecords = studentController.countNoRecords();
//		System.out.println(countNoRecords);
		
//		String deleteStudentById = studentController.deleteStudentById(4);
//		System.out.println(deleteStudentById);
//		Student student=new Student();
//		student.setSid(2);
//		
//		String deleteStudentByEntity = studentController.deleteStudentByEntity(student);
//		System.out.println(deleteStudentByEntity);
		
//		List <Integer> list=new ArrayList<>();
//		list.add(1);
//		list.add(7);
//		
//		String deleteAllStudentByMp = studentController.deleteAllStudentByMp(list);
//		System.out.println(deleteAllStudentByMp);
		
//		String deleteAllRecords = studentController.deleteAllRecords();
//		System.out.println(deleteAllRecords);
		
//		Page<Student> userpagination = studentController.userpagination();
//		System.out.println(userpagination);
//		
//		for(Student u:userpagination)
//		{
//			System.out.println(u);
//		}
		
//		List<Student> sortingStudent = studentController.sortingStudent();
//		System.out.println(sortingStudent);
//		
//		for(Student s:sortingStudent)
//		{
//			System.out.println(s);
//		}
		
		
//		List<Student> allStudent = studentController.getAllStudentByCustomQry();
//		System.out.println(allStudent);
//		
//		for(Student stu:allStudent)
//		{
//			System.out.println(stu);
//		}
		
//		Student studentByIdCustomQry = studentController.getStudentByIdCustomQry(5);
//		System.out.println(studentByIdCustomQry);

//		Student studentBySQLCustomQry = studentController.getStudentBySQLCustomQry(6);
//		System.out.println(studentBySQLCustomQry);
		
//		Student loginCheckHqlCusQry = studentController.loginCheckHqlCusQry("assjsu@gmail.com", "25478");
//		System.out.println(loginCheckHqlCusQry);
		
//		Student loginCheckSqlCusQry = studentController.loginCheckSqlCusQry("vet@gmail.com", "21368");
//		System.out.println(loginCheckSqlCusQry);
		
//		Student bySidFBy = studentController.findBySidFBy(2);
//		System.out.println(bySidFBy);
		
//		Student bysnameFBy = studentController.findBysnameFBy("chetan");
//		System.out.println(bysnameFBy);
		
//		Student snameAndSpassFBy = studentController.findBySnameAndSpassFBy("amol", "35469");
//		System.out.println(snameAndSpassFBy);
		
//		List<Student> snameOrSpassFBy = studentController.findBySnameOrSpassFBy("sumit", "54123");
//		System.out.println(snameOrSpassFBy);
		
//		List<Student> lessThanFBy = studentController.findBySrankLessThanFBy(3);
//		System.out.println(lessThanFBy);
		
//		List<Student> lessThanEqualFBy = studentController.findBySrankLessThanEqualFBy(3);
//		System.out.println(lessThanEqualFBy);  
		
//		List<Student> greaterThanFBy = studentController.findBySidGreaterThanFBy(7);
//		System.out.println(greaterThanFBy);
		
//		List<Student> greaterThanEqualFBy = studentController.findBySidGreaterThanEqualFBy(7);
//		System.out.println(greaterThanEqualFBy);
		
		List<Student> sidBetweenFBy = studentController.findBySidBetweenFBy(2, 6);
		System.out.println(sidBetweenFBy);
		
		
		
		
		
		
		
	}

}
