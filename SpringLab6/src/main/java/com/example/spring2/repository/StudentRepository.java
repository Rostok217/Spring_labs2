package com.example.spring2.repository;
import com.example.spring2.model.Student;
import java.util.List;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface StudentRepository extends CrudRepository<Student,Long> {
 @Query("select s from Student s join fetch s.group where locate(lower(:name), lower(s.lastName)) > 0 order by s.id")
 List<Student> searchByLastName(@Param("name") String name);
 List<Student> searchNamed(@Param("lastName") String lastName);
 List<Student> findByGroup_Id(Long groupId);
 void deleteByGroup_Id(Long groupId);
}
