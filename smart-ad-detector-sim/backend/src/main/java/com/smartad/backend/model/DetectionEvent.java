package com.smartad.backend.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;

@Entity
@Table(name = "detections")
public class DetectionEvent {

    @Id
    private String id;

    @NotBlank(message = "videoName is required")
    private String videoName;

    @NotBlank(message = "timestamp is required")
    @Pattern(regexp = "^\\d{2}:\\d{2}:\\d{2}$", message = "timestamp must use HH:MM:SS format")
    private String timestamp;

    @Positive(message = "changeValue must be positive")
    private double changeValue;

    public DetectionEvent() {
    }

    public DetectionEvent(String id, String videoName, String timestamp, double changeValue) {
        this.id = id;
        this.videoName = videoName;
        this.timestamp = timestamp;
        this.changeValue = changeValue;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVideoName() {
        return videoName;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public double getChangeValue() {
        return changeValue;
    }

    public void setChangeValue(double changeValue) {
        this.changeValue = changeValue;
    }
}
