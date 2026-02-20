package com.agileboard.service;

import com.agileboard.dto.ProjectRequest;
import com.agileboard.dto.ProjectResponse;
import com.agileboard.dto.TaskResponse;
import com.agileboard.model.*;
import com.agileboard.repository.BoardColumnRepository;
import com.agileboard.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {

        private final ProjectRepository projectRepository;
        private final BoardColumnRepository boardColumnRepository;
        private final UserService userService;

        public ProjectService(ProjectRepository projectRepository, BoardColumnRepository boardColumnRepository,
                        UserService userService) {
                this.projectRepository = projectRepository;
                this.boardColumnRepository = boardColumnRepository;
                this.userService = userService;
        }

        private static final String[][] DEFAULT_COLUMNS = {
                        { "Backlog", "#6B7280" },
                        { "To Do", "#3B82F6" },
                        { "In Progress", "#F59E0B" },
                        { "In Review", "#8B5CF6" },
                        { "Done", "#10B981" }
        };

        @Transactional
        public Project createProject(ProjectRequest request, String username) {
                if (projectRepository.existsByProjectKey(request.getProjectKey().toUpperCase())) {
                        throw new RuntimeException("Project key already exists");
                }

                User owner = userService.findByUsername(username);

                Project project = Project.builder()
                                .name(request.getName())
                                .description(request.getDescription())
                                .projectKey(request.getProjectKey().toUpperCase())
                                .owner(owner)
                                .build();

                project.getMembers().add(owner);
                Project savedProject = projectRepository.save(project);

                for (int i = 0; i < DEFAULT_COLUMNS.length; i++) {
                        BoardColumn column = BoardColumn.builder()
                                        .name(DEFAULT_COLUMNS[i][0])
                                        .color(DEFAULT_COLUMNS[i][1])
                                        .position(i)
                                        .project(savedProject)
                                        .build();
                        boardColumnRepository.save(column);
                }

                return savedProject;
        }

        public List<ProjectResponse> getUserProjects(String username) {
                User user = userService.findByUsername(username);
                List<Project> projects = projectRepository.findAllByUser(user);
                return projects.stream().map(this::toProjectResponse).collect(Collectors.toList());
        }

        public ProjectResponse getProjectById(Long id) {
                Project project = projectRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Project not found"));
                return toFullProjectResponse(project);
        }

        @Transactional
        public void addMember(Long projectId, Long userId) {
                Project project = projectRepository.findById(projectId)
                                .orElseThrow(() -> new RuntimeException("Project not found"));
                User user = userService.findById(userId);
                project.getMembers().add(user);
                projectRepository.save(project);
        }

        @Transactional
        public void removeMember(Long projectId, Long userId) {
                Project project = projectRepository.findById(projectId)
                                .orElseThrow(() -> new RuntimeException("Project not found"));
                User user = userService.findById(userId);
                project.getMembers().remove(user);
                projectRepository.save(project);
        }

        @Transactional
        public void deleteProject(Long projectId) {
                projectRepository.deleteById(projectId);
        }

        private ProjectResponse toProjectResponse(Project project) {
                return ProjectResponse.builder()
                                .id(project.getId())
                                .name(project.getName())
                                .description(project.getDescription())
                                .projectKey(project.getProjectKey())
                                .ownerId(project.getOwner().getId())
                                .ownerName(project.getOwner().getFullName())
                                .members(project.getMembers().stream()
                                                .map(m -> ProjectResponse.MemberInfo.builder()
                                                                .id(m.getId())
                                                                .username(m.getUsername())
                                                                .fullName(m.getFullName())
                                                                .avatarUrl(m.getAvatarUrl())
                                                                .role(m.getRole().name())
                                                                .build())
                                                .collect(Collectors.toList()))
                                .createdAt(project.getCreatedAt())
                                .updatedAt(project.getUpdatedAt())
                                .build();
        }

        private ProjectResponse toFullProjectResponse(Project project) {
                List<BoardColumn> columns = boardColumnRepository.findByProjectIdOrderByPositionAsc(project.getId());

                ProjectResponse response = toProjectResponse(project);
                response.setColumns(columns.stream()
                                .map(col -> ProjectResponse.ColumnResponse.builder()
                                                .id(col.getId())
                                                .name(col.getName())
                                                .position(col.getPosition())
                                                .color(col.getColor())
                                                .tasks(col.getTasks().stream()
                                                                .map(this::toTaskResponse)
                                                                .collect(Collectors.toList()))
                                                .build())
                                .collect(Collectors.toList()));

                return response;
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
