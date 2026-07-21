# CMX-InternXpert

CMX InternXpert is an Android application prototype developed to demonstrate a QR Code-based Attendance Management System. The application showcases a simple attendance workflow for internship management, allowing users to scan QR codes, record attendance locally, and view attendance history.

## Objective

The objective of this project is to demonstrate a complete attendance workflow in a simple Android application for client presentations.

## Features

- User Login
- Dashboard
- QR Code Attendance Scanning
- Attendance Success Confirmation
- Attendance History
- Local Data Storage using SharedPreferences
- Material Design 3 User Interface

## Application Flow

```
Splash Screen
      ↓
Login
      ↓
Dashboard
      ↓
Scan QR Code
      ↓
Attendance Marked Successfully
      ↓
Attendance History
```

## Tech Stack

### Design
- Figma

### Development
- Android Studio
- Java
- XML
- Material Design 3

### Libraries
- ZXing QR Scanner
- RecyclerView

### Storage
- SharedPreferences

### Version Control
- Git
- GitHub

## Project Structure

```
app/
├── java/
│   ├── activities/
│   ├── adapters/
│   ├── models/
│   ├── utils/
│   └── MainActivity.java
│
├── res/
│   ├── drawable/
│   ├── layout/
│   ├── mipmap/
│   ├── values/
│   └── xml/
│
└── AndroidManifest.xml
```

## Installation

### Clone the Repository

```bash
git clone https://github.com/shreyacode11/CMX-InternXpert.git
```

### Open the Project

1. Open Android Studio.
2. Select **Open an Existing Project**.
3. Navigate to the cloned repository.
4. Allow Gradle to sync.

### Run the Application

- Connect an Android device or start an emulator.
- Click **Run** in Android Studio.

## Attendance Workflow

1. Launch the application.
2. Login with the provided credentials.
3. Navigate to the Dashboard.
4. Tap **Scan QR**.
5. Scan the attendance QR code.
6. Attendance is saved locally.
7. View attendance records in the Attendance History screen.

## Git Workflow

The project follows a feature-branch workflow.

- `main` – Stable production branch
- `ui` – User Interface implementation
- `feature/attendance` – Attendance functionality

Changes are developed independently and merged into the `main` branch after testing.


## Contributors

- **Shreya B. Saboji**
- **Ravi Kumar**



## License

This project was developed for demonstration and internship purposes.
