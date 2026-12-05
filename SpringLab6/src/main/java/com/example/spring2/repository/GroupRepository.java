package com.example.spring2.repository;
import com.example.spring2.model.Group;
import org.springframework.data.repository.CrudRepository;
import java.util.List;
public interface GroupRepository extends CrudRepository<Group,Long> {
 List<Group> findByNameContainingIgnoreCase(String name);
}
