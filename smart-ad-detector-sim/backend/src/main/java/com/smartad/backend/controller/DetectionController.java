package com.smartad.backend.controller;

import com.smartad.backend.model.DetectionEvent;
import com.smartad.backend.service.DetectionEventService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/detections")
@Validated
public class DetectionController {

    private static final Logger logger = LoggerFactory.getLogger(DetectionController.class);
    private final DetectionEventService service;

    public DetectionController(DetectionEventService service) {
        this.service = service;
    }

    @PostMapping
    public DetectionEvent addEvent(@Valid @RequestBody DetectionEvent event) {
        logger.info("Received detection event for video {}", event.getVideoName());
        return service.addEvent(event);
    }

    @GetMapping
    public List<DetectionEvent> getAll(@RequestParam(required = false) String videoName,
                                       @RequestParam(required = false) Double minChangeValue,
                                       @RequestParam(required = false) String startTimestamp,
                                       @RequestParam(required = false) String endTimestamp) {
        return service.getEvents(videoName, minChangeValue, startTimestamp, endTimestamp);
    }

    @GetMapping("/{id}")
    public DetectionEvent getOne(@PathVariable String id) {
        return service.getOne(id);
    }

    @DeleteMapping("/{id}")
    public void deleteOne(@PathVariable String id) {
        service.deleteOne(id);
    }

    @DeleteMapping
    public void deleteAll() {
        service.deleteAll();
    }
}
