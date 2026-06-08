package com.smartad.backend.repository;

import com.smartad.backend.model.DetectionEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DetectionEventRepository extends JpaRepository<DetectionEvent, String> {
    List<DetectionEvent> findByVideoNameContainingIgnoreCase(String videoName);
    List<DetectionEvent> findByChangeValueGreaterThanEqual(double changeValue);
    List<DetectionEvent> findByTimestampBetween(String start, String end);
}
