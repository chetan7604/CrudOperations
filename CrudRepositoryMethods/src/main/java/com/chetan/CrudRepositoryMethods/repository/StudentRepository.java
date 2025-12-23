package com.chetan.CrudRepositoryMethods.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.chetan.CrudRepositoryMethods.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

//	HQL query type
	@Query("from Student")
	public List<Student> getAllStudent();

	@Query("from Student where sid=:sid")
	public Student getStudentById(int sid);

	@Query(value = "from Student where semail=:semail and spass=:spass")
	public Student loginCheckHql(String semail, String spass);

	// SQL native query which is use in database
	@Query(value = "select * from Student_Details where S_ID=:sid", nativeQuery = true)
	public Student getStudentBySQL(int sid);

	@Query(value = "SELECT * from Student_Details where S_EMAIL=:semail and S_PASS=:spass", nativeQuery = true)
	public Student loginCheckSql(String semail, String spass);
	
	public Student findBySid(int sid);

	public Student findBysname(String sname);

	public Student findBySnameAndSpass(String sName, String sPass);

	public List<Student> findBySnameOrSpass(String sName, String sPass);

	public List<Student> findBySrankLessThan(int sRank);

	public List<Student> findBySrankLessThanEqual(int srank);

	public List<Student> findBySidGreaterThan(int sId);

	public List<Student> findBySidGreaterThanEqual(int sId);

	public List<Student> findBySidBetween(int sId1, int sId2);
	 

}
