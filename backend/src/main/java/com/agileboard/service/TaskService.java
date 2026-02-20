package com.agileboard.service;

import com.agileboard.dto.TaskMoveRequest;
import com.agileboard.dto.TaskRequest;
import com.agileboard.dto.TaskResponse;
import com.agileboard.model.*;
import com.agileboard.repository.BoardColumnRepository;
import com.agileboard.repository.ProjectRepository;
import com.agileboard.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final BoardColumnRepository boardColumnRepository;
    private final ProjectRepository projectRepository;
    private final UserService userService;

    public TaskService(TaskRepository taskRepository, BoardColumnRepository boardColumnRepository,
            ProjectRepository projectRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.boardColumnRepository = boardColumnRepository;
        this.projectRepository = projectRepository;
        this.userService = userService;
    }

    @Transactional
    public TaskResponse createTask(Long projectId, TaskRequest request, String username) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        BoardColumn column = boardColumnRepository.findById(request.getColumnId())
                .orElseThrow(() -> new RuntimeException("Column not found"));

        User reporter = userService.findByUsername(username);
        User assignee = request.getAssigneeId() != null ? userService.findById(request.getAssigneeId()) : null;

        long taskCount = taskRepository.countByColumnId(column.getId());

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .priority(request.getPriority())
                .position((int) taskCount)
                .deadline(request.getDeadline())
                .storyPoints(request.getStoryPoints())
                .labels(request.getLabels())
                .column(column)
                .assignee(assignee)
                .reporter(reporter)
                .project(project)
                .build();

        Task saved = taskRepository.save(task);
        return toTaskResponse(saved);
    }

    @Transactional
    public TaskResponse updateTask(Long taskId, TaskRequest request) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDeadline(request.getDeadline());
        task.setStoryPoints(request.getStoryPoints());
        task.setLabels(request.getLabels());

        if (request.getAssigneeId() != null) {
            task.setAssignee(userService.findById(request.getAssigneeId()));
        }

        if (request.getColumnId() != null && !request.getColumnId().equals(task.getColumn().getId())) {
            BoardColumn newColumn = boardColumnRepository.findById(request.getColumnId())
                    .orElseThrow(() -> new RuntimeException("Column not found"));
            task.setColumn(newColumn);
        }

        Task saved = taskRepository.save(task);
        return toTaskResponse(saved);
    }

    @Transactional
    public TaskResponse moveTask(Long taskId, TaskMoveRequest request) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        BoardColumn targetColumn = boardColumnRepository.findById(request.getTargetColumnId())
                .orElseThrow(() -> new RuntimeException("Target column not found"));

        // Re-order tasks in the source column
        if (!task.getColumn().getId().equals(targetColumn.getId())) {
            List<Task> sourceTasks = taskRepository.findByColumnIdOrderByPositionAsc(task.getColumn().getId());
            sourceTasks.remove(task);
            for (int i = 0; i < sourceTasks.size(); i++) {
                sourceTasks.get(i).setPosition(i);
            }
            taskRepository.saveAll(sourceTasks);
        }

        // Insert task at new position in target column
        List<Task> targetTasks = taskRepository.findByColumnIdOrderByPositionAsc(targetColumn.getId());
        targetTasks.removeIf(t -> t.getId().equals(task.getId()));

        int insertPos = Math.min(request.getNewPosition(), targetTasks.size());
        task.setColumn(targetColumn);
        task.setPosition(insertPos);

        targetTasks.add(insertPos, task);
        for (int i = 0; i < targetTasks.size(); i++) {
            targetTasks.get(i).setPosition(i);
        }
        taskRepository.saveAll(targetTasks);

        return toTaskResponse(task);
    }

    public List<TaskResponse> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectIdOrderByPositionAsc(projectId)
                .stream()
                .map(this::toTaskResponse)
                .collect(Collectors.toList());
    }

    public TaskResponse getTaskById(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        return toTaskResponse(task);
    }

    public List<TaskResponse> getMyTasks(String username) {
        User user = userService.findByUsername(username);
        return taskRepository.findByAssigneeId(user.getId())
                .stream()
                .map(this::toTaskResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }

    private TaskResponse toTaskResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .priority(task.getPriority())
                .position(task.getPosition())
                .deadline(task.getDeadline())
                .storyPoints(task.getStoryPoints())
                .labels(task.getLabels())
                .columnId(task.getColumn().getId())
                .columnName(task.getColumn().getName())
                .assigneeId(task.getAssignee() != null ? task.getAssignee().getId() : null)
                .assigneeName(task.getAssignee() != null ? task.getAssignee().getFullName() : null)
                .assigneeAvatar(task.getAssignee() != null ? task.getAssignee().getAvatarUrl() : null)
                .reporterName(task.getReporter() != null ? task.getReporter().getFullName() : null)
                .projectId(task.getProject().getId())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}
