# Order Service - Sample (with tests & MariaDB)

Changes made:
- Unit test for OrderService (Mockito)
- Integration test for OrderController (SpringBootTest with H2 in-memory DB)
- Default local profile uses H2 for quick runs (no external DB required)
- docker-compose uses MariaDB (you said you prefer MariaDB) and MongoDB
- GitHub Actions workflow builds, tests, builds Docker image, and pushes to Docker Hub

Quick start (local in-memory DB):
1. Build & test: mvn -B package
2. Run: mvn spring-boot:run
3. API endpoints:
   - POST /api/orders?customer=Alice&amount=12.5
   - GET  /api/orders

Quick start (Docker + MariaDB + MongoDB):
1. Edit docker-compose.yml if you want different DB passwords.
2. Start stack: docker-compose up --build
3. The service runs at http://localhost:8080

GitHub Actions Docker publish:
- The workflow is configured to push to Docker Hub.
- You must create repository secrets in GitHub:
  - DOCKERHUB_USERNAME
  - DOCKERHUB_TOKEN (a Docker Hub access token or password)
