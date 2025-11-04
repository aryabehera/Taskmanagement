package com.ust.personaltaskmanagement.Taskmanagement.repository;

import com.ust.personaltaskmanagement.Taskmanagement.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long>{

}
