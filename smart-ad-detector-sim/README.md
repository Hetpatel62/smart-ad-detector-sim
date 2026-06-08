# Smart Ad Detector (Simulated)

**Tech stack:** Java Spring Boot, Spring Data JPA, H2 database, Python simulator, web UI, Docker support.

This project is a simulation of an ad/scene detection system. It includes:
- a Java backend API that stores detection events,
- a Python simulator that sends detection events to the backend,
- a simple browser UI to view stored detections,
- Docker support for containerized deployment.

The system does not use a real camera or complete Android app yet. It demonstrates the pipeline:
1. generate or simulate detection events,
2. send them to a backend REST API,
3. store them in a database,
4. view and query them from a browser.

## Project structure
- `backend/` : Spring Boot application
  - `src/main/java` : backend Java source code
  - `src/main/resources/application.properties` : backend configuration
  - `src/main/resources/static/index.html` : browser UI
- `simulated_detector.py` : Python simulator that posts detection events
- `requirements.txt` : Python dependencies for the simulator
- `backend/Dockerfile` : Docker build for the backend
- `Dockerfile.simulator` : Docker build for the simulator
- `docker-compose.yml` : build and run backend + simulator together
- `android-placeholder/` : placeholder notes for a possible Android client

## What the project does
- `simulated_detector.py` posts detection event objects to the backend API.
- events include `videoName`, `timestamp`, and `changeValue`.
- backend stores events in an H2 database using Spring Data JPA.
- browser UI loads events from `/api/detections` and displays them.
- backend supports filtering, deletion, and health check.

## How to run the project
### Start the backend
1. Open terminal in `backend/`
2. Run:
   ```cmd
   mvn spring-boot:run
   ```
3. Browse to:
   ```text
   http://localhost:8081/
   ```
4. Live API endpoints:
   - `http://localhost:8081/api/detections`
   - `http://localhost:8081/api/health`

### Run the simulator
1. From the project root, install Python dependencies:
   ```cmd
   pip install -r requirements.txt
   ```
2. Run the simulator:
   ```cmd
   python simulated_detector.py
   ```
3. If OpenCV is installed, you can run a local video file:
   ```cmd
   python simulated_detector.py --video sample_local.mp4 --count 10 --threshold 1e7
   ```

### Test the backend
From `backend/` run:
```cmd
mvn test
```

## Run with Docker (optional)
If Docker is installed, from the project root run:
```cmd
docker compose up --build
```
Then open `http://localhost:8081/`.



## Notes for GitHub
- Keep the repository clean and include only source, config, and documentation.
- If you want, you can also add a `.gitignore` file that excludes `backend/target/` and Python cache files.
