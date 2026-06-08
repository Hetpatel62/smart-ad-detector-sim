package com.smartad.backend.service;

import com.smartad.backend.exception.ResourceNotFoundException;
import com.smartad.backend.model.DetectionEvent;
import com.smartad.backend.repository.DetectionEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class DetectionEventService {
    private static final Logger logger = LoggerFactory.getLogger(DetectionEventService.class);
    private final DetectionEventRepository repository;

    public DetectionEventService(DetectionEventRepository repository) {
        this.repository = repository;
    }

    public DetectionEvent addEvent(DetectionEvent event) {
        if (event.getId() == null || event.getId().isBlank()) {
            event.setId(UUID.randomUUID().toString());
        }
        logger.info("Saving detection event {} for video {}", event.getId(), event.getVideoName());
        return repository.save(event);
    }

    public List<DetectionEvent> getEvents(String videoName, Double minChangeValue, String startTimestamp, String endTimestamp) {
        if (videoName != null && !videoName.isBlank()) {
            return repository.findByVideoNameContainingIgnoreCase(videoName);
        }
        if (minChangeValue != null) {
            return repository.findByChangeValueGreaterThanEqual(minChangeValue);
        }
        if (startTimestamp != null && endTimestamp != null) {
            return repository.findByTimestampBetween(startTimestamp, endTimestamp);
        }
        return repository.findAll();
    }

    public DetectionEvent getOne(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Detection event not found: " + id));
    }

    public void deleteOne(String id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Detection event not found: " + id);
        }
        repository.deleteById(id);
        logger.info("Deleted detection event {}", id);
    }

    public void deleteAll() {
        repository.deleteAll();
        logger.info("Deleted all detection events");
    }
}
