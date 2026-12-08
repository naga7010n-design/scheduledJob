package com.example.scheduledjob.repository;

import com.example.scheduledjob.entity.PostRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordRepository extends JpaRepository<PostRecord,Integer> {
}
