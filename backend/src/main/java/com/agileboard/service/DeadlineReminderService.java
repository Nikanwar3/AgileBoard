package com.agileboard.service;

import com.agileboard.model.Task;
import com.agileboard.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DeadlineReminderService {

    private static final Logger log = LoggerFactory.getLogger(DeadlineReminderService.class);

    private final TaskRepository taskRepository;

    public DeadlineReminderService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Scheduled(fixedRate = 3600000)
    @Transactional
    public void checkDeadlines() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        List<Task> upcomingTasks = taskRepository.findTasksWithUpcomingDeadlines(tomorrow);

        for (Task task : upcomingTasks) {
            log.warn("DEADLINE REMINDER: Task '{}' (ID: {}) is due on {}. Assigned to: {}",
                    task.getTitle(),
                    task.getId(),
                    task.getDeadline(),
                    task.getAssignee() != null ? task.getAssignee().getFullName() : "Unassigned");

            task.setReminderSent(true);
            taskRepository.save(task);
        }

        if (!upcomingTasks.isEmpty()) {
            log.info("Processed {} deadline reminder(s)", upcomingTasks.size());
        }
    }

    public List<Task> getOverdueTasks() {
        return taskRepository.findTasksWithUpcomingDeadlines(LocalDate.now());
    }
}
