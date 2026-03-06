package com.lamin.taskapi.service;

import com.lamin.taskapi.dto.TaskCreateRequest;
import com.lamin.taskapi.dto.TaskResponse;
import com.lamin.taskapi.dto.TaskUpdateRequest;
import com.lamin.taskapi.mapper.TaskMapper;
import com.lamin.taskapi.model.Task;
import com.lamin.taskapi.model.User;
import com.lamin.taskapi.repository.TaskRepository;
import com.lamin.taskapi.repository.UserRepository;
import com.lamin.taskapi.security.SecurityUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repository;
    private final UserRepository users;

    public TaskService(TaskRepository repository, UserRepository users) {
        this.repository = repository;
        this.users = users;
    }

    private User getCurrentUser() {
        String username = SecurityUtils.getCurrentUsername();
        return users.findByUsername(username).orElseThrow();
    }

    public List<TaskResponse> list() {
        User user = getCurrentUser();

        return repository.findByOwner(user)
                .stream()
                .map(TaskMapper::toResponse)
                .toList();
    }

    public TaskResponse create(TaskCreateRequest req) {
        User user = getCurrentUser();

        Task task = new Task(req.title(), false, user);

        return TaskMapper.toResponse(repository.save(task));
    }

    public Optional<TaskResponse> get(long id) {
        User user = getCurrentUser();

        return repository.findByIdAndOwner(id, user)
                .map(TaskMapper::toResponse);
    }

    public Optional<TaskResponse> update(long id, TaskUpdateRequest req) {
        User user = getCurrentUser();

        return repository.findByIdAndOwner(id, user)
                .map(task -> {

                    if (req.title() != null) task.setTitle(req.title());
                    if (req.done() != null) task.setDone(req.done());

                    return TaskMapper.toResponse(repository.save(task));
                });
    }

    public boolean delete(long id) {
        User user = getCurrentUser();

        Optional<Task> task = repository.findByIdAndOwner(id, user);

        if (task.isEmpty()) return false;

        repository.delete(task.get());
        return true;
    }
}