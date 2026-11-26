# PlaceMate Backend API

Spring Boot backend REST API for the **PlaceMate** placement portal.

## Tech Stack
- **Framework:** Spring Boot (Java 24)
- **Persistence:** Spring Data JPA
- **Database:** MySQL 9.7.2

## Base URL
- **Local:** `http://localhost:8080/api`
- **LAN (same network):** `http://<YOUR_IPV4>:8080/api` (configured with `server.address=0.0.0.0`)
- **Remote testing across locations:** Expose port `8080` via a tunnel (such as `ngrok http 8080`) and use `<TUNNEL_URL>/api`

## API Endpoints
- `GET /api/overview/{studentId}` — Dashboard summary (`studentName`, `totalOpportunities`, `targetRoleMatchPercentage`, `applicationsCount`)
- `GET /api/opportunities` — All seeded opportunities (optional query: `?type=INTERNSHIP` or `?type=PLACEMENT`)
- `GET /api/opportunities/recommended?studentId={studentId}` — Opportunities ranked by skill match percentage
- `GET /api/opportunities/{id}/skill-gap?studentId={studentId}` — Detailed `matchedSkills` and `missingSkills` with `learningTip`
- `PUT /api/students/{studentId}/skills` — Update student skills (`{"skillsCsv": "HTML, CSS, JavaScript, React"}`)
- `POST /api/applications` — Submit an application (`{"studentId": 1, "opportunityId": 1}`)
- `GET /api/applications/student/{studentId}` — Retrieve submitted applications for a student
- `POST /api/opportunities` — Create a new opportunity (`{"title":"...","companyName":"...","opportunityType":"INTERNSHIP","compensationText":"...","requiredSkillsCsv":"...","postedById":2}`)

## Running Locally
1. Ensure **Java 24** and **MySQL 9.7.2** are running.
2. Check database settings in `src/main/resources/application.properties`[cite: 6, 13].
3. Run the application using the Maven wrapper[cite: 7, 14]:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(On Windows Command Prompt: `mvnw.cmd spring-boot:run`)*[cite: 7, 14]
