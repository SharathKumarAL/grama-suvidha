# Grama-Suvidha — Mock API Structure Documentation

> **Project Title:** Android App Development using GenAI - Grama-Suvidha Portal  
> **Requirement:** Students must document their Mock API structure.

---

## Overview

Grama-Suvidha uses a **local JSON file** (`app/src/main/assets/projects.json`) to simulate
a REST API response. On first launch the app parses this file, inserts all records into a
**Room (SQLite) database**, and then serves all subsequent reads from that local database.
This gives the app full **offline capability** — once data is cached, no network is needed.

---

## Simulated Endpoint

```
GET /api/v1/projects
```

**Source file:** `app/src/main/assets/projects.json`  
**Parsed by:** `ProjectRepository.loadProjectsFromJson()`  
**Stored in:** Room table `projects` (see `ProjectDao`)

---

## Project Object Schema

| Field            | Type    | Description                                              | Example                        |
|-----------------|---------|----------------------------------------------------------|--------------------------------|
| `id`            | Int     | Unique project identifier                                | `1`                            |
| `name`          | String  | Display name of the project                              | `"Road Construction - Main Street"` |
| `description`   | String  | Full description of the project work                     | `"Construction of a 2.5 km..."` |
| `budget`        | String  | Allocated budget in INR (formatted)                      | `"18,50,000"`                  |
| `status`        | String  | Current status: `"Completed"`, `"In Progress"`, `"Not Started"` | `"In Progress"`        |
| `progress`      | Int     | Completion percentage (0–100)                            | `65`                           |
| `startDate`     | String  | Project start date (human-readable)                      | `"15 Feb 2024"`                |
| `endDate`       | String  | Expected completion date                                 | `"31 Aug 2024"`                |
| `villageName`   | String  | Gram Panchayat name                                      | `"Hosakere Gram Panchayat"`    |
| `beforeImageUrl`| String  | URL of the site photo **before** the project started     | `"https://..."` (or empty)     |
| `afterImageUrl` | String  | URL of the site photo **after** the project completed    | `"https://..."` (or empty)     |

---

## Sample JSON Response

```json
[
  {
    "id": 2,
    "name": "Drinking Water Pipeline Extension",
    "description": "Extension of the existing drinking water pipeline...",
    "budget": "32,00,000",
    "status": "In Progress",
    "progress": 65,
    "startDate": "15 Feb 2024",
    "endDate": "31 Aug 2024",
    "villageName": "Hosakere Gram Panchayat",
    "beforeImageUrl": "https://example.com/images/water_before.jpg",
    "afterImageUrl": "https://example.com/images/water_after.jpg"
  }
]
```

---

## Feedback Object Schema (Local-only — not sent to server)

Feedback is saved **only** to the local Room database.

| Field            | Type    | Description                              |
|-----------------|---------|------------------------------------------|
| `id`            | Int     | Auto-generated primary key               |
| `projectId`     | Int     | Foreign key linking to a project         |
| `rating`        | Float   | Citizen star rating (1.0 – 5.0)          |
| `comment`       | String  | Optional citizen comment                 |
| `isIssueReported` | Boolean | Whether the citizen flagged an issue  |
| `timestamp`     | Long    | Unix epoch milliseconds of submission    |

---

## Data Flow Diagram

```
App Launch
    │
    ▼
Room DB empty?
    │ YES ──► Parse projects.json ──► Insert into Room DB
    │ NO
    ▼
LiveData<List<Project>> from Room
    │
    ▼
ProjectViewModel ──► UI (ProjectListActivity, ProjectDetailActivity)
                          │
                          ▼
                   Coil loads Before/After images from URL
                   (falls back to placeholder drawable if offline)
```

---

## Offline Behavior

| Scenario | Behavior |
|---|---|
| First launch, online | JSON parsed → cached in Room → images load via Coil |
| First launch, offline | JSON parsed locally (no network needed) → images show placeholder |
| Subsequent launches (any) | Data served from Room DB — fully offline |
| Feedback submission | Saved to local Room DB — no network required |

---

## Status Values

| Status String   | Progress Range | UI Color |
|----------------|---------------|----------|
| `"Completed"`  | 100           | Green    |
| `"In Progress"`| 1 – 99        | Orange   |
| `"Not Started"`| 0             | Grey     |

---

## Language Support

All UI strings are provided in both English and Kannada via Android string resources:
- `res/values/strings.xml` — English
- `res/values-kn/strings.xml` — ಕನ್ನಡ

The language toggle is managed by `LocaleHelper.kt` and persisted in `SharedPreferences`.
