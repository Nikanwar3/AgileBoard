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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

@Service
public class DeadlineReminderService {

    private static final Logger log = LoggerFactory.getLogger(DeadlineReminderService.class);

    private final TaskRepository taskRepository;
    private final ExecutorService reminderExecutor;

    public DeadlineReminderService(TaskRepository taskRepository, ExecutorService reminderExecutor) {
        this.taskRepository = taskRepository;
        this.reminderExecutor = reminderExecutor;
    }

    @Scheduled(fixedRate = 3600000)
    @Transactional
    public void checkDeadlines() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        List<Task> upcomingTasks = taskRepository.findTasksWithUpcomingDeadlines(tomorrow);

        // Dispatch reminders concurrently on a fixed worker pool; persistence stays
        // single-threaded since JPA entities/EntityManager aren't thread-safe.
        List<CompletableFuture<Void>> dispatches = upcomingTasks.stream()
                .map(task -> CompletableFuture.runAsync(() -> dispatchReminder(task), reminderExecutor))
                .toList();
        CompletableFuture.allOf(dispatches.toArray(new CompletableFuture[0])).join();

        upcomingTasks.forEach(task -> task.setReminderSent(true));
        taskRepository.saveAll(upcomingTasks);

        if (!upcomingTasks.isEmpty()) {
            log.info("Processed {} deadline reminder(s) across worker pool", upcomingTasks.size());
        }
    }

    private void dispatchReminder(Task task) {
        log.warn("DEADLINE REMINDER: Task '{}' (ID: {}) is due on {}. Assigned to: {}",
                task.getTitle(),
                task.getId(),
                task.getDeadline(),
                task.getAssignee() != null ? task.getAssignee().getFullName() : "Unassigned");
    }

    public List<Task> getOverdueTasks() {
        return taskRepository.findTasksWithUpcomingDeadlines(LocalDate.now());
    }
}
