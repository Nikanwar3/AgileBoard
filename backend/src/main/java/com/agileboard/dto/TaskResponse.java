package com.agileboard.dto;

import com.agileboard.model.Priority;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private int position;
    private LocalDate deadline;
    private Integer storyPoints;
    private String labels;
    private Long columnId;
    private String columnName;
    private Long assigneeId;
    private String assigneeName;
    private String assigneeAvatar;
    private String reporterName;
    private Long projectId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TaskResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Integer getStoryPoints() {
        return storyPoints;
    }

    public void setStoryPoints(Integer storyPoints) {
        this.storyPoints = storyPoints;
    }

    public String getLabels() {
        return labels;
    }

    public void setLabels(String labels) {
        this.labels = labels;
    }

    public Long getColumnId() {
        return columnId;
    }

    public void setColumnId(Long columnId) {
        this.columnId = columnId;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }

    public String getAssigneeName() {
        return assigneeName;
    }

    public void setAssigneeName(String assigneeName) {
        this.assigneeName = assigneeName;
    }

    public String getAssigneeAvatar() {
        return assigneeAvatar;
    }

    public void setAssigneeAvatar(String assigneeAvatar) {
        this.assigneeAvatar = assigneeAvatar;
    }

    public String getReporterName() {
        return reporterName;
    }

    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // Builder
    public static TaskResponseBuilder builder() {
        return new TaskResponseBuilder();
    }

    public static class TaskResponseBuilder {
        private Long id;
        private String title;
        private String description;
        private Priority priority;
        private int position;
        private LocalDate deadline;
        private Integer storyPoints;
        private String labels;
        private Long columnId;
        private String columnName;
        private Long assigneeId;
        private String assigneeName;
        private String assigneeAvatar;
        private String reporterName;
        private Long projectId;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public TaskResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public TaskResponseBuilder title(String title) {
            this.title = title;
            return this;
        }

        public TaskResponseBuilder description(String description) {
            this.description = description;
            return this;
        }

        public TaskResponseBuilder priority(Priority priority) {
            this.priority = priority;
            return this;
        }

        public TaskResponseBuilder position(int position) {
            this.position = position;
            return this;
        }

        public TaskResponseBuilder deadline(LocalDate deadline) {
            this.deadline = deadline;
            return this;
        }

        public TaskResponseBuilder storyPoints(Integer storyPoints) {
            this.storyPoints = storyPoints;
            return this;
        }

        public TaskResponseBuilder labels(String labels) {
            this.labels = labels;
            return this;
        }

        public TaskResponseBuilder columnId(Long columnId) {
            this.columnId = columnId;
            return this;
        }

        public TaskResponseBuilder columnName(String columnName) {
            this.columnName = columnName;
            return this;
        }

        public TaskResponseBuilder assigneeId(Long assigneeId) {
            this.assigneeId = assigneeId;
            return this;
        }

        public TaskResponseBuilder assigneeName(String assigneeName) {
            this.assigneeName = assigneeName;
            return this;
        }

        public TaskResponseBuilder assigneeAvatar(String assigneeAvatar) {
            this.assigneeAvatar = assigneeAvatar;
            return this;
        }

        public TaskResponseBuilder reporterName(String reporterName) {
            this.reporterName = reporterName;
            return this;
        }

        public TaskResponseBuilder projectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }

        public TaskResponseBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public TaskResponseBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public TaskResponse build() {
            TaskResponse r = new TaskResponse();
            r.id = this.id;
            r.title = this.title;
            r.description = this.description;
            r.priority = this.priority;
            r.position = this.position;
            r.deadline = this.deadline;
            r.storyPoints = this.storyPoints;
            r.labels = this.labels;
            r.columnId = this.columnId;
            r.columnName = this.columnName;
            r.assigneeId = this.assigneeId;
            r.assigneeName = this.assigneeName;
            r.assigneeAvatar = this.assigneeAvatar;
            r.reporterName = this.reporterName;
            r.projectId = this.projectId;
            r.createdAt = this.createdAt;
            r.updatedAt = this.updatedAt;
            return r;
        }
    }
}
