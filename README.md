# Crowdfund Backend (Spring Boot)
## Quick start
1. Ensure MySQL is running and you have a database `crowdfund_db`.
2. Default DB credentials in `src/main/resources/application.properties`:
   - username: root
   - password: rootpassword
3. Build & run:
   ```
   mvn -f pom.xml spring-boot:run
   ```
4. API endpoints:
   - `POST /api/campaigns` - create campaign
   - `GET /api/campaigns` - list campaigns
5. CORS is enabled for `http://localhost:5173`.
