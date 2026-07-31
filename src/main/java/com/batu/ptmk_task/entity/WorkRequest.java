package com.batu.ptmk_task.entity;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.batu.ptmk_task.exception.InvalidStatusTransitionException;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "work_requests")
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class WorkRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "number")
    private UUID workRequestId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "author_id",
            nullable = false,
            updatable = false
    )
    private Employee author;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assignee_id", nullable = false)
    private Employee assignee;

    @Column(nullable = false, length = 500)
    private String description;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "due_at", nullable = false)
    private Instant dueAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RequestStatus status = RequestStatus.NEW;

    public WorkRequest(
            Employee author,
            Employee assignee,
            String description,
            Instant dueAt
    ) {
        this.author = Objects.requireNonNull(author);
        this.assignee = Objects.requireNonNull(assignee);
        this.description = Objects.requireNonNull(description);
        this.dueAt = Objects.requireNonNull(dueAt);
        this.status = RequestStatus.NEW;
    }

    public void transitionTo(RequestStatus target) {
        if (!status.canTransitionTo(target)) {
            throw new InvalidStatusTransitionException(status, target);
        }

        status = target;
    }

    public void setAssignee(Employee assignee) {
        this.assignee = Objects.requireNonNull(assignee);
    }
}
