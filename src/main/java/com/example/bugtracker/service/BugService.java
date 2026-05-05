package com.example.bugtracker.service;

import com.example.bugtracker.model.Bug;
import com.example.bugtracker.model.BugStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BugService {

    private final List<Bug> bugStore = new ArrayList<>();
    private long nextId = 1;

    public synchronized Bug createBug(Bug input) {
        if (input == null) {
            throw new IllegalArgumentException("Bug payload is required.");
        }
        if (isBlank(input.getTitle())) {
            throw new IllegalArgumentException("Title is required.");
        }
        if (isBlank(input.getDescription())) {
            throw new IllegalArgumentException("Description is required.");
        }

        Bug newBug = new Bug(
                nextId,
                input.getTitle().trim(),
                input.getDescription().trim(),
                BugStatus.OPEN
        );
        nextId++;
        bugStore.add(newBug);
        return newBug;
    }

    public synchronized List<Bug> getAllBugs() {
        return new ArrayList<>(bugStore);
    }

    public synchronized Bug updateBugStatus(Long id, BugStatus newStatus) {
        if (id == null) {
            throw new IllegalArgumentException("Bug id is required.");
        }

        if (newStatus == null) {
            throw new IllegalArgumentException("Status is required.");
        }

        Bug bug = findById(id);
        validateTransition(bug.getStatus(), newStatus);
        bug.setStatus(newStatus);
        return bug;
    }

    public synchronized List<Bug> getBugsByStatus(String status) {
        BugStatus requestedStatus = BugStatus.from(status);

        List<Bug> result = new ArrayList<>();
        for (Bug bug : bugStore) {
            if (requestedStatus == bug.getStatus()) {
                result.add(bug);
            }
        }
        return result;
    }

    private Bug findById(Long id) {
        for (Bug bug : bugStore) {
            if (bug.getId().equals(id)) {
                return bug;
            }
        }
        throw new NoSuchElementException("Bug not found with id: " + id);
    }

    private void validateTransition(BugStatus current, BugStatus next) {
        if (current.equals(next)) {
            return;
        }

        boolean validTransition =
                (current == BugStatus.OPEN && next == BugStatus.IN_PROGRESS) ||
                (current == BugStatus.IN_PROGRESS && next == BugStatus.CLOSED);

        if (!validTransition) {
            throw new IllegalStateException("Invalid transition. Allowed: OPEN -> IN_PROGRESS -> CLOSED.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
