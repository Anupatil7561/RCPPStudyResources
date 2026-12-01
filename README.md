# RCPP Study Resources 📚

**RCPP Study Resources** is an Android application developed to provide students with easy access to academic study materials in one place. The application helps students access notes, video lectures, manuals, and previous question banks according to their branch, semester, and subject.

The application also provides a teacher-side facility to upload and manage study resources, making academic material easily accessible to students.

## 🚀 Features

- **User Authentication:** Secure login and registration functionality.
- **Branch Selection:** Access study materials according to the selected engineering branch.
- **Semester-wise Organization:** Study resources organized semester-wise.
- **Subject-wise Resources:** Easily find materials for individual subjects.
- **Study Notes:** Access subject-related notes.
- **Video Lectures:** Learn through video lecture resources.
- **Practical Manuals:** Access practical manuals for different subjects.
- **Previous Question Banks:** Prepare for examinations using previous question papers.
- **Teacher Upload Facility:** Teachers can upload and manage academic resources.
- **Firebase Integration:** Firebase is used for backend services and application functionality.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Android application development |
| XML | User interface design |
| Android Studio | Development environment |
| Firebase | Backend services and authentication |
| Gradle | Build automation and dependency management |

## 📱 Application Workflow

1. Launch the application.
2. Register or log in to your account.
3. Select your engineering branch.
4. Choose the required semester.
5. Select a subject.
6. Access available study materials:
   - Notes
   - Video Lectures
   - Practical Manuals
   - Previous Question Banks

**Teacher Workflow:**
1. Log in using teacher access.
2. Select the relevant branch, semester, and subject.
3. Upload the required study materials.
4. Make resources available to students.

## 📂 Project Structure

```text
RCPPStudyResources/
│
├── app/
│   ├── libs/
│   ├── src/
│   │   └── main/
│   │       ├── assets/
│   │       ├── java/
│   │       ├── res/
│   │       └── AndroidManifest.xml
│   │
│   ├── build.gradle.kts
│   └── proguard-rules.pro
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

## ⚙️ Installation and Setup

Follow these steps to run the project locally:

1. Clone the repository:

   ```bash
   git clone YOUR_GITHUB_REPOSITORY_URL
   ```

2. Open Android Studio.

3. Select **Open** and choose the cloned project folder.

4. Allow Gradle to sync and download the required dependencies.

5. Configure Firebase:
   - Create or select a Firebase project.
   - Register the Android application using its package name.
   - Add the required `google-services.json` file to the app module.

6. Connect an Android device or start an emulator.

7. Click **Run** to build and launch the application.

## 🎯 Project Objective

The main objective of RCPP Study Resources is to create a centralized digital platform where students can easily access academic resources anytime and anywhere. It reduces the effort required to search for study materials and provides an organized learning experience.

## 📄 License

This project is developed for educational purposes.
