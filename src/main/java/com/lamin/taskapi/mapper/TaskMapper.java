package com.lamin.taskapi.mapper;

import com.lamin.taskapi.dto.TaskResponse;
import com.lamin.taskapi.model.Task;

public class TaskMapper {

    public static TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.isDone());
    }
}