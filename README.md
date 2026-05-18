# Project Title: 79

## Android App Development using GenAl-Grama-Suvidha Portal

> Grama-Suvidha is a transparency-focused village development tracker that turns local infrastructure updates into a digital progress board for every citizen.

## 1. Problem Statement

Rural infrastructure projects often suffer from a transparency gap. Citizens in a Panchayat frequently do not know the real progress of local works such as community halls, pond rejuvenation, or road repair. This lack of visibility reduces community ownership and limits citizen engagement.

## 2. Vision

Grama-Suvidha is designed to close that gap by providing a simple, easy-to-use platform that displays all government-funded village projects, their budgets, completion timelines, and live progress status. The app creates a digital notice board so every villager knows exactly where development stands.

## 3. App Usage & User Flow

### Project List
- Displays all ongoing works in the local area
- Examples include: `Main Road Repair`, `Borewell Installation`, `Community Hall Renovation`

### Progress View
- Tap any project to view detailed progress
- Shows a percentage progress bar, current status, budget, and expected completion date

### Citizen Feedback
- Built-in simple rating system (1-5 stars)
- `Report Issue` button for local feedback and accountability

### Language Support
- Full UI support in Kannada and English
- Villagers can toggle between languages for better accessibility

## 4. Technical Implementation

### Data Handling
- Uses `LiveData` for dynamic updates to the UI
- Project data is stored locally in a JSON asset and cached in Room
- Offline support ensures project lists remain available without network access

### Local Data Simulation
- Mock project list defined in `app/src/main/assets/projects.json`
- The app simulates project progress and before/after photo display using Coil

### Architecture
- Kotlin + Android Jetpack
- `ViewModel` + `LiveData`
- `Room` database for persistence
- `viewBinding` for safer UI code
- `Navigation` component for screen flow

## 5. Impact Goals

- **Good Governance:** Improves transparency for grassroots development
- **Citizen Engagement:** Helps residents switch from passive observers to active progress pilots
- **Infrastructure Quality:** Encourages peer monitoring and better construction standards

## 6. Success Criteria

- Offline viewing of project lists after caching
- Progress bar reflects the percentage stored in the database
- Kannada and English toggle support is available
- Mock API structure is documented and used consistently

## 7. Project Structure

- `app/src/main/java/com/gramasuvidha/` - source code
- `app/src/main/res/` - UI layouts, drawables, themes, multilingual strings
- `app/src/main/assets/projects.json` - mock API data
- `app/src/main/AndroidManifest.xml` - app permissions and activity declarations

## 8. Setup Instructions

1. Clone the repository:
   ```bash
   git clone https://github.com/SharathKumarAL/grama-suvidha.git
   cd grama-suvidha
   ```
2. Open the project in Android Studio.
3. Sync Gradle and let dependencies download.
4. Run the app on an emulator or device.

## 9. Build Configuration

- `minSdkVersion`: 24
- `targetSdkVersion`: 34
- `compileSdkVersion`: 34
- Kotlin JVM target: 17

## 10. Notes

- Internet permission is included for future app extensions
- The app currently uses local JSON data and Room persistence for project tracking
- Kannada localization is supported using resource files
