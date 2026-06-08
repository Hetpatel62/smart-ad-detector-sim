#!/usr/bin/env python3
# simulated_detector.py
# Simulates frame-difference detections and POSTs events to backend.

import argparse
import os
import time
import random
import uuid
from pathlib import Path

import requests

try:
    import cv2
except ImportError:
    cv2 = None

BACKEND_DEFAULT = "http://localhost:8081/api/detections"
VIDEO_DEFAULT = "sample_local.mp4"


def post_event(endpoint, event):
    try:
        response = requests.post(endpoint, json=event, timeout=5)
        print("Posted", response.status_code, response.text)
    except Exception as exc:
        print("Error posting:", exc)


def make_event(video_name, change_value):
    return {
        "videoName": video_name,
        "timestamp": time.strftime("%H:%M:%S"),
        "changeValue": change_value
    }


def detect_changes_from_video(video_path, threshold):
    if cv2 is None:
        raise RuntimeError("OpenCV is not installed. Install opencv-python-headless to enable video detection.")

    path = Path(video_path)
    if not path.exists():
        raise FileNotFoundError(f"Video file not found: {video_path}")

    capture = cv2.VideoCapture(str(path))
    if not capture.isOpened():
        raise RuntimeError(f"Unable to open video file: {video_path}")

    last_gray = None
    events = []
    frame_index = 0

    while True:
        success, frame = capture.read()
        if not success:
            break

        gray = cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY)
        if last_gray is not None:
            diff = cv2.absdiff(gray, last_gray)
            change_value = float(diff.sum())
            if change_value >= threshold:
                events.append((frame_index, change_value))
        last_gray = gray
        frame_index += 1

    capture.release()
    return events


def run_simulation(args):
    endpoint = os.getenv("BACKEND", args.backend)
    if args.video and cv2 is not None:
        try:
            events = detect_changes_from_video(args.video, args.threshold)
            if not events:
                print("No significant scene changes detected in the video. Falling back to synthetic events.")
            else:
                for index, change_value in events[: args.count]:
                    event = make_event(Path(args.video).name, change_value)
                    post_event(endpoint, event)
                    time.sleep(args.delay)
                return
        except Exception as exc:
            print("Video detection fallback:", exc)

    print(f"Simulated detector running. Posting synthetic events to backend: {endpoint}")
    for _ in range(args.count):
        event = make_event(args.video or VIDEO_DEFAULT, random.uniform(1e6, 5e7))
        post_event(endpoint, event)
        time.sleep(args.delay)


def parse_args():
    parser = argparse.ArgumentParser(description="Simulated Smart Ad Detector")
    parser.add_argument("--backend", default=BACKEND_DEFAULT, help="Backend API endpoint")
    parser.add_argument("--video", default=VIDEO_DEFAULT, help="Optional local video file to inspect")
    parser.add_argument("--count", type=int, default=5, help="Number of events to post")
    parser.add_argument("--delay", type=float, default=1.0, help="Seconds between events")
    parser.add_argument("--threshold", type=float, default=1e7, help="Frame-difference threshold for detections")
    return parser.parse_args()


if __name__ == '__main__':
    arguments = parse_args()
    run_simulation(arguments)
