package com.agileboard.service;

import com.agileboard.dto.TaskMoveRequest;
import com.agileboard.dto.TaskRequest;
import com.agileboard.dto.TaskResponse;
import com.agileboard.model.*;
import com.agileboard.repository.BoardColumnRepository;
import com.agileboard.repository.ProjectRepository;
import com.agileboard.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Task Service Unit Tests")
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;
    @Mock
    private BoardColumnRepository boardColumnRepository;
    @Mock
    private ProjectRepository projectRepository;
    @Mock
    private UserService userService;

    @InjectMocks
    private TaskService taskService;

    private User testUser;
    private Project testProject;
    private BoardColumn todoColumn;
    private BoardColumn inProgressColumn;
    private Task testTask;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@example.com")
                .fullName("Test User")
                .role(Role.DEVELOPER)
                .build();

        testProject = Project.builder()
                .id(1L)
                .name("Test Project")
                .projectKey("TEST")
                .owner(testUser)
                .build();

        todoColumn = BoardColumn.builder()
                .id(1L)
                .name("To Do")
                .position(0)
                .project(testProject)
                .tasks(new ArrayList<>())
                .build();

        inProgressColumn = BoardColumn.builder()
                .id(2L)
                .name("In Progress")
                .position(1)
                .project(testProject)
                .tasks(new ArrayList<>())
                .build();

        testTask = Task.builder()
                .id(1L)
                .title("Test Task")
                .description("Test description")
                .priority(Priority.HIGH)
                .position(0)
                .deadline(LocalDate.now().plusDays(7))
                .column(todoColumn)
                .reporter(testUser)
                .assignee(testUser)
                .project(testProject)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("Should create a task with correct attributes")
    void shouldCreateTask() {
        TaskRequest request = new TaskRequest();
        request.setTitle("New Task");
        request.setDescription("New task description");
        request.setPriority(Priority.MEDIUM);
        request.setColumnId(1L);
        request.setDeadline(LocalDate.now().plusDays(5));
        request.setStoryPoints(3);

        when(projectRepository.findById(1L)).thenReturn(Optional.of(testProject));
        when(boardColumnRepository.findById(1L)).thenReturn(Optional.of(todoColumn));
        when(userService.findByUsername("testuser")).thenReturn(testUser);
        when(taskRepository.countByColumnId(1L)).thenReturn(0L);
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task saved = invocation.getArgument(0);
            saved.setId(2L);
            saved.setCreatedAt(LocalDateTime.now());
            saved.setUpdatedAt(LocalDateTime.now());
            return saved;
        });

        TaskResponse response = taskService.createTask(1L, request, "testuser");

        assertNotNull(response);
        assertEquals("New Task", response.getTitle());
        assertEquals(Priority.MEDIUM, response.getPriority());
        assertEquals(0, response.getPosition());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    @DisplayName("Should move task between columns")
    void shouldMoveTaskBetweenColumns() {
        TaskMoveRequest moveRequest = new TaskMoveRequest();
        moveRequest.setTargetColumnId(2L);
        moveRequest.setNewPosition(0);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(testTask));
        when(boardColumnRepository.findById(2L)).thenReturn(Optional.of(inProgressColumn));
        when(taskRepository.findByColumnIdOrderByPositionAsc(1L)).thenReturn(new ArrayList<>(List.of(testTask)));
        when(taskRepository.findByColumnIdOrderByPositionAsc(2L)).thenReturn(new ArrayList<>());
        when(taskRepository.saveAll(anyList())).thenReturn(List.of());

        TaskResponse response = taskService.moveTask(1L, moveRequest);

        assertNotNull(response);
        assertEquals(2L, response.getColumnId());
        assertEquals(0, response.getPosition());
    }

    @Test
    @DisplayName("Should update task details")
    void shouldUpdateTask() {
        TaskRequest updateRequest = new TaskRequest();
        updateRequest.setTitle("Updated Title");
        updateRequest.setDescription("Updated description");
        updateRequest.setPriority(Priority.CRITICAL);
        updateRequest.setColumnId(1L);
        updateRequest.setDeadline(LocalDate.now().plusDays(3));

        when(taskRepository.findById(1L)).thenReturn(Optional.of(testTask));
        when(taskRepository.save(any(Task.class))).thenAnswer(inv -> {
            Task t = inv.getArgument(0);
            t.setUpdatedAt(LocalDateTime.now());
            return t;
        });

        TaskResponse response = taskService.updateTask(1L, updateRequest);

        assertNotNull(response);
        assertEquals("Updated Title", response.getTitle());
        assertEquals(Priority.CRITICAL, response.getPriority());
    }

    @Test
    @DisplayName("Should throw exception for non-existent task")
    void shouldThrowForNonExistentTask() {
        when(taskRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> taskService.getTaskById(999L));
    }

    @Test
    @DisplayName("Should delete task")
    void shouldDeleteTask() {
        doNothing().when(taskRepository).deleteById(1L);

        assertDoesNotThrow(() -> taskService.deleteTask(1L));
        verify(taskRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should get tasks assigned to user")
    void shouldGetUserTasks() {
        when(userService.findByUsername("testuser")).thenReturn(testUser);
        when(taskRepository.findByAssigneeId(1L)).thenReturn(List.of(testTask));

        List<TaskResponse> tasks = taskService.getMyTasks("testuser");

        assertFalse(tasks.isEmpty());
        assertEquals(1, tasks.size());
        assertEquals("Test Task", tasks.get(0).getTitle());
    }
}
