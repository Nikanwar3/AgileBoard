package com.agileboard.repository;

import com.agileboard.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByColumnIdOrderByPositionAsc(Long columnId);

    List<Task> findByProjectIdOrderByPositionAsc(Long projectId);

    @Query("SELECT t FROM Task t WHERE t.deadline <= :date AND t.reminderSent = false AND t.deadline IS NOT NULL")
    List<Task> findTasksWithUpcomingDeadlines(@Param("date") LocalDate date);

    @Query("SELECT t FROM Task t WHERE t.assignee.id = :userId ORDER BY t.deadline ASC")
    List<Task> findByAssigneeId(@Param("userId") Long userId);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.column.id = :columnId")
    long countByColumnId(@Param("columnId") Long columnId);
}
