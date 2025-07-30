package com.jobverse.core.repository.job;

import com.jobverse.core.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobsRepository extends JpaRepository<Job, Long> {
}
