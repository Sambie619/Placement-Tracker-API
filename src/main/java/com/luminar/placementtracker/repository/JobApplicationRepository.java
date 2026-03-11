package com.luminar.placementtracker.repository;

import com.luminar.placementtracker.dto.application.ApplicationResponse;
import com.luminar.placementtracker.entity.ApplicationStatus;
import com.luminar.placementtracker.entity.JobApplication;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    @EntityGraph(attributePaths = "company")
    Optional<JobApplication> findByIdAndUserId(Long id, Long userId);

    @Query("""
            select new com.luminar.placementtracker.dto.application.ApplicationResponse(
                ja.id,
                c.id,
                c.name,
                ja.roleTitle,
                ja.source,
                ja.applicationDate,
                ja.status,
                ja.followUpDate,
                ja.notes,
                ja.createdAt,
                ja.updatedAt
            )
            from JobApplication ja
            join ja.company c
            where ja.user.id = :userId
            order by ja.updatedAt desc
            """)
    List<ApplicationResponse> findResponsesByUserIdOrderByUpdatedAtDesc(@Param("userId") Long userId);

    @Query("""
            select new com.luminar.placementtracker.dto.application.ApplicationResponse(
                ja.id,
                c.id,
                c.name,
                ja.roleTitle,
                ja.source,
                ja.applicationDate,
                ja.status,
                ja.followUpDate,
                ja.notes,
                ja.createdAt,
                ja.updatedAt
            )
            from JobApplication ja
            join ja.company c
            where ja.user.id = :userId and ja.status = :status
            order by ja.updatedAt desc
            """)
    List<ApplicationResponse> findResponsesByUserIdAndStatusOrderByUpdatedAtDesc(@Param("userId") Long userId,
                                                                                  @Param("status") ApplicationStatus status);

    @Query("""
            select new com.luminar.placementtracker.dto.application.ApplicationResponse(
                ja.id,
                c.id,
                c.name,
                ja.roleTitle,
                ja.source,
                ja.applicationDate,
                ja.status,
                ja.followUpDate,
                ja.notes,
                ja.createdAt,
                ja.updatedAt
            )
            from JobApplication ja
            join ja.company c
            where ja.id = :id and ja.user.id = :userId
            """)
    Optional<ApplicationResponse> findResponseByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);

    long countByUserId(Long userId);

    long countByUserIdAndStatus(Long userId, ApplicationStatus status);
}