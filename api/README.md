# jd2 (Spring Boot)

Minimal Spring Boot 4 / Java 25 REST wrapper around JDownloader 2's local API (`http://localhost:3128`).

## Quick Cheat Sheet (Node → Maven)

| What you want | Node equivalent | This project (`jd2/`) |
| --- | --- | --- |
| Install dependencies | `npm i` | `./mvnw dependency:resolve` *(or just run any `./mvnw` command; Maven downloads deps automatically)* |
| Run in dev | `npm run dev` | `./mvnw spring-boot:run` |
| Run all tests | `npm test` | `./mvnw test` |
| Build production JAR | `npm run build` | `./mvnw package -DskipTests` |
| Clean build | `rm -rf dist && npm run build` | `./mvnw clean package -DskipTests` |

> **Java version**: Requires **Java 25**. If `java -version` isn't 25, prefix commands with:
> `JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-25.jdk/Contents/Home`

---

## 1. Start the JDownloader 2 Container

From `jd2/`:

```bash
docker compose up -d
```

- Exposes JD2 local API on `http://localhost:3128`
- Mounts `./downloads` (gitignored) to `/downloads` inside the container
- Verify JD2 is ready: `curl http://localhost:3128/help`

Stop it with:

```bash
docker compose down
```

---

## 2. Run the App (Dev)

```bash
./mvnw spring-boot:run
```

- Listens on `http://localhost:8080`
- Calls JD2 at `jd_instance.url` (configured in `src/main/resources/application.properties` as `http://localhost:3128/`)

---

## 3. Run Tests

- **All tests** (unit tests run always; live tests run if `http://localhost:3128/help` is reachable, otherwise they skip):
  ```bash
  ./mvnw test
  ```
- **Unit tests only** (mocked JD2 clients, no Docker needed):
  ```bash
  ./mvnw test -Dtest=CoreLoopControllerTest
  ```
- **Live end-to-end core loop test** (requires JD2 running on `localhost:3128`):
  ```bash
  ./mvnw test -Dtest=CoreLoopIntegrationTest
  ```
- **Per-controller live endpoint type tests**:
  ```bash
  ./mvnw test -Dtest="*LiveTest"
  ```

---

## 4. Build & Run for Production

`Dockerfile` copies `target/jd2-0.0.1-SNAPSHOT.jar`, so build the JAR first, then build the image:

```bash
./mvnw clean package -DskipTests
docker build -t jd2-api .
docker run -p 8080:8080 -e JD_INSTANCE_URL=http://host.docker.internal:3128/ jd2-api
```

---

## Core Loop Endpoints

- `POST /v1/linkgrabberv2/addLinks` — `{"links": "...", "packageName": "...", "destinationFolder": "/downloads"}`
- `GET /v1/linkgrabberv2/isCollecting`
- `GET /v1/linkgrabberv2/queryLinks`
- `POST /v1/linkgrabberv2/moveToDownloadlist` — `{"linkIds": [...], "packageIds": [...]}`
- `POST /v1/linkgrabberv2/clearList`
- `GET /v1/downloadsV2/queryLinks`
- `POST /v1/downloadsV2/cleanup` — `{"linkIds": [...], "packageIds": [...], "deleteFiles": true}`
- `GET /v1/downloadcontroller/getCurrentState`
- `POST /v1/downloadcontroller/start`
- `POST /v1/downloadcontroller/stop`

