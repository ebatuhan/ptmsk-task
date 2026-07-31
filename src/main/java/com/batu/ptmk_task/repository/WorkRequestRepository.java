package com.batu.ptmk_task.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.batu.ptmk_task.entity.RequestStatus;
import com.batu.ptmk_task.entity.WorkRequest;
import com.batu.ptmk_task.repository.projection.CompletedRequestCountByAssigneeProjection;
import com.batu.ptmk_task.repository.projection.OverdueRequestCountProjection;
import com.batu.ptmk_task.repository.projection.WorkRequestCountByStatusProjection;

public interface WorkRequestRepository extends JpaRepository<WorkRequest, UUID> {
     @Query("""
               SELECT wr
               FROM WorkRequest wr
               WHERE (:status IS NULL OR wr.status = :status)
                  AND (:assigneeId IS NULL
                       OR wr.assignee.employeeId = :assigneeId)
                  AND (:authorDepartmentId IS NULL
                       OR wr.author.department.departmentId = :authorDepartmentId)
                 AND (:overdue = FALSE OR (
                      wr.dueAt < CURRENT_TIMESTAMP
                      AND wr.status <>
                          com.batu.ptmk_task.entity.RequestStatus.COMPLETED
                 ))
               """)
     Page<WorkRequest> findAllByFilter(
               @Param("status") RequestStatus status,

               @Param("assigneeId") UUID assigneeId,

               @Param("authorDepartmentId") UUID authorDepartmentId,

               @Param("overdue") boolean overdue,

               Pageable pageable);

     @Query("""
               SELECT wr.status as status, COUNT(wr) as count
               FROM WorkRequest wr
               GROUP BY wr.status
                """)
     List<WorkRequestCountByStatusProjection> countGroupedByStatus();

     @Query("""
               SELECT COUNT(wr) as count
               FROM WorkRequest wr
               WHERE wr.dueAt < CURRENT_TIMESTAMP
               AND wr.status <> com.batu.ptmk_task.entity.RequestStatus.COMPLETED
               """)
     OverdueRequestCountProjection countOverdueRequests();

     @Query(value = """
               SELECT
                   wr.assignee AS employee,
                   COUNT(wr) AS count
               FROM WorkRequest wr
               WHERE wr.status = com.batu.ptmk_task.entity.RequestStatus.COMPLETED
               GROUP BY wr.assignee
               ORDER BY COUNT(wr) DESC
               """, countQuery = """
               SELECT COUNT(DISTINCT wr.assignee.employeeId)
               FROM WorkRequest wr
               WHERE wr.status = com.batu.ptmk_task.entity.RequestStatus.COMPLETED
               """)
     Page<CompletedRequestCountByAssigneeProjection> findCompletedRequestCountsByAssignee(Pageable pageable);
}
