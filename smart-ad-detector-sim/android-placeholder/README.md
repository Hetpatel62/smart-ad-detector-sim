# Android Placeholder

This folder contains a conceptual outline for an Android client that would capture video or camera frames
and send detection events to the backend API. It is not a full Android project.

## How it would work
- capture frames from camera or video playback
- compute a simple frame-difference score
- create detection events with `videoName`, `timestamp`, and `changeValue`
- POST events to `http://<backend-host>:8081/api/detections`

## Sample activity concept
```java
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(...);
        // capture a frame or video segment
        // compute a change score
        // send an HTTP POST to the backend
    }
}
```

## Backend API to call
- POST `/api/detections`
- GET `/api/detections`
- GET `/api/health`

## Notes
- The current repository includes a working backend and a Python simulator.
- This placeholder documents the Android integration path for future work.
