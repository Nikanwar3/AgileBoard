package com.agileboard.dto;

import jakarta.validation.constraints.NotNull;

public class TaskMoveRequest {

    @NotNull(message = "Target column ID is required")
    private Long targetColumnId;

    private int newPosition;

    public TaskMoveRequest() {
    }

    public TaskMoveRequest(Long targetColumnId, int newPosition) {
        this.targetColumnId = targetColumnId;
        this.newPosition = newPosition;
    }

    public Long getTargetColumnId() {
        return targetColumnId;
    }

    public void setTargetColumnId(Long targetColumnId) {
        this.targetColumnId = targetColumnId;
    }

    public int getNewPosition() {
        return newPosition;
    }

    public void setNewPosition(int newPosition) {
        this.newPosition = newPosition;
    }
}
