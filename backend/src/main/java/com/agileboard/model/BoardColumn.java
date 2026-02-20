package com.agileboard.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "board_columns")
public class BoardColumn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    private int position;

    @Column(length = 7)
    private String color;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @OneToMany(mappedBy = "column", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<Task> tasks = new ArrayList<>();

    public BoardColumn() {
    }

    // Getters and Setters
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

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    // Builder
    public static BoardColumnBuilder builder() {
        return new BoardColumnBuilder();
    }

    public static class BoardColumnBuilder {
        private Long id;
        private String name;
        private int position;
        private String color;
        private Project project;
        private List<Task> tasks;

        public BoardColumnBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BoardColumnBuilder name(String name) {
            this.name = name;
            return this;
        }

        public BoardColumnBuilder position(int position) {
            this.position = position;
            return this;
        }

        public BoardColumnBuilder color(String color) {
            this.color = color;
            return this;
        }

        public BoardColumnBuilder project(Project project) {
            this.project = project;
            return this;
        }

        public BoardColumnBuilder tasks(List<Task> tasks) {
            this.tasks = tasks;
            return this;
        }

        public BoardColumn build() {
            BoardColumn c = new BoardColumn();
            c.id = this.id;
            c.name = this.name;
            c.position = this.position;
            c.color = this.color;
            c.project = this.project;
            if (this.tasks != null)
                c.tasks = this.tasks;
            return c;
        }
    }
}
