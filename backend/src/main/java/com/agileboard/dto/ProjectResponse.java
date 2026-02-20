package com.agileboard.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponse {
    private Long id;
    private String name;
    private String description;
    private String projectKey;
    private Long ownerId;
    private String ownerName;
    private List<MemberInfo> members;
    private List<ColumnResponse> columns;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ProjectResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProjectKey() {
        return projectKey;
    }

    public void setProjectKey(String projectKey) {
        this.projectKey = projectKey;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public List<MemberInfo> getMembers() {
        return members;
    }

    public void setMembers(List<MemberInfo> members) {
        this.members = members;
    }

    public List<ColumnResponse> getColumns() {
        return columns;
    }

    public void setColumns(List<ColumnResponse> columns) {
        this.columns = columns;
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
    public static ProjectResponseBuilder builder() {
        return new ProjectResponseBuilder();
    }

    public static class ProjectResponseBuilder {
        private Long id;
        private String name;
        private String description;
        private String projectKey;
        private Long ownerId;
        private String ownerName;
        private List<MemberInfo> members;
        private List<ColumnResponse> columns;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public ProjectResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public ProjectResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public ProjectResponseBuilder description(String description) {
            this.description = description;
            return this;
        }

        public ProjectResponseBuilder projectKey(String projectKey) {
            this.projectKey = projectKey;
            return this;
        }

        public ProjectResponseBuilder ownerId(Long ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        public ProjectResponseBuilder ownerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }

        public ProjectResponseBuilder members(List<MemberInfo> members) {
            this.members = members;
            return this;
        }

        public ProjectResponseBuilder columns(List<ColumnResponse> columns) {
            this.columns = columns;
            return this;
        }

        public ProjectResponseBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public ProjectResponseBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public ProjectResponse build() {
            ProjectResponse r = new ProjectResponse();
            r.id = this.id;
            r.name = this.name;
            r.description = this.description;
            r.projectKey = this.projectKey;
            r.ownerId = this.ownerId;
            r.ownerName = this.ownerName;
            r.members = this.members;
            r.columns = this.columns;
            r.createdAt = this.createdAt;
            r.updatedAt = this.updatedAt;
            return r;
        }
    }

    // Nested MemberInfo class
    public static class MemberInfo {
        private Long id;
        private String username;
        private String fullName;
        private String avatarUrl;
        private String role;

        public MemberInfo() {
        }

        public MemberInfo(Long id, String username, String fullName, String avatarUrl, String role) {
            this.id = id;
            this.username = username;
            this.fullName = fullName;
            this.avatarUrl = avatarUrl;
            this.role = role;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getAvatarUrl() {
            return avatarUrl;
        }

        public void setAvatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public static MemberInfoBuilder builder() {
            return new MemberInfoBuilder();
        }

        public static class MemberInfoBuilder {
            private Long id;
            private String username;
            private String fullName;
            private String avatarUrl;
            private String role;

            public MemberInfoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public MemberInfoBuilder username(String username) {
                this.username = username;
                return this;
            }

            public MemberInfoBuilder fullName(String fullName) {
                this.fullName = fullName;
                return this;
            }

            public MemberInfoBuilder avatarUrl(String avatarUrl) {
                this.avatarUrl = avatarUrl;
                return this;
            }

            public MemberInfoBuilder role(String role) {
                this.role = role;
                return this;
            }

            public MemberInfo build() {
                return new MemberInfo(id, username, fullName, avatarUrl, role);
            }
        }
    }

    // Nested ColumnResponse class
    public static class ColumnResponse {
        private Long id;
        private String name;
        private Integer position;
        private String color;
        private List<TaskResponse> tasks;

        public ColumnResponse() {
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getPosition() {
            return position;
        }

        public void setPosition(Integer position) {
            this.position = position;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }

        public List<TaskResponse> getTasks() {
            return tasks;
        }

        public void setTasks(List<TaskResponse> tasks) {
            this.tasks = tasks;
        }

        public static ColumnResponseBuilder builder() {
            return new ColumnResponseBuilder();
        }

        public static class ColumnResponseBuilder {
            private Long id;
            private String name;
            private Integer position;
            private String color;
            private List<TaskResponse> tasks;

            public ColumnResponseBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public ColumnResponseBuilder name(String name) {
                this.name = name;
                return this;
            }

            public ColumnResponseBuilder position(Integer position) {
                this.position = position;
                return this;
            }

            public ColumnResponseBuilder color(String color) {
                this.color = color;
                return this;
            }

            public ColumnResponseBuilder tasks(List<TaskResponse> tasks) {
                this.tasks = tasks;
                return this;
            }

            public ColumnResponse build() {
                ColumnResponse c = new ColumnResponse();
                c.id = this.id;
                c.name = this.name;
                c.position = this.position;
                c.color = this.color;
                c.tasks = this.tasks;
                return c;
            }
        }
    }
}
