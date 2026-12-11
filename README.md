# Android Security Lab

A hands-on Android remote diagnostics and secure communication learning project built using Java, Python, Android SDK, and Kali Linux.

## Project Overview

Android Security Lab demonstrates how an Android application can collect device diagnostic information and securely transmit it to a Linux-based controller over a private network.

The project was developed as a practical learning exercise covering Android development, Linux networking, HTTPS, API authentication, and secure client-server communication.

## Architecture

The project contains two main components:

**1. Android Client**
- Developed using Java and Android SDK.
- Built using Gradle.
- Collects device information.
- Reads battery percentage and charging state.
- Reads total and available internal storage.
- Checks network connectivity.
- Transmits diagnostic reports to the controller.
- Uses a visible Android foreground service for periodic reporting.

**2. Python Controller**
- Runs on Kali Linux.
- Implements an HTTPS server.
- Receives JSON device reports.
- Authenticates requests using an API token.
- Uses TLS certificates for encrypted communication.
- Provides endpoints for health checks and device-status retrieval.

## Technologies

- Kali Linux
- Java
- Android SDK
- Gradle
- Python 3
- HTTPS / TLS
- JSON
- REST-style API endpoints
- Git and GitHub
- Oracle VirtualBox

## Implemented Features

- Android application development.
- Device diagnostic collection.
- Battery percentage and charging status.
- Internal storage capacity and available storage.
- Network connectivity reporting.
- Authenticated HTTPS communication.
- Python-based device controller.
- Periodic diagnostic reporting.
- Device status retrieval.

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/health` | Controller health check |
| GET | `/device/status` | Retrieve latest device report |
| POST | `/device/report` | Submit diagnostic information |

All endpoints require API-token authentication in the current implementation.

## Test Environment

- Android device: Huawei RNE-L21
- Android version: 8.0.0
- Controller: Kali Linux
- Virtualization: Oracle VirtualBox
- Network: Private Wi-Fi LAN

## Security Design

- HTTPS communication using TLS.
- API-token authentication.
- Private CA certificate for the lab environment.
- No private keys or authentication tokens should be committed to the repository.
- Device diagnostics operate through an explicitly configured Android application.

## Current Limitations

- Tested primarily on one Android device.
- The controller currently stores only the latest device report.
- Reporting depends on the Android foreground service remaining active.
- Android and manufacturer battery-management policies may interrupt background execution.
- Camera integration has not yet been implemented.
- This is a learning prototype, not a production device-management platform.

## Future Development

- Improved credential management using Android Keystore.
- Better service lifecycle and reporting reliability.
- Multi-device support.
- Browser-based monitoring dashboard.
- Permission-based Camera2 integration.
- Secure image transfer.
- Additional Android application security testing.

## Purpose

This project was developed to gain practical experience in Android development, Linux administration, networking, API security, TLS, and secure application communication.
