# careerlog-api

매일 업무를 기록하고, 쌓인 기록과 GitHub PR로 이력서 초안을 만드는 **커리어로그**의 API 서버.

## 스택
- Java 21, Spring Boot 4.2, Gradle (Kotlin DSL)
- Spring Web MVC, MyBatis, Flyway, MariaDB 11.4
- Spring Security + OAuth2 Client (GitHub 로그인 · JWT 예정)
- springdoc-openapi (Swagger UI), Actuator
- 테스트: JUnit 5 + Testcontainers(MariaDB)

## 로컬 실행
Docker Desktop 을 켠 상태에서:

```bash
./gradlew bootRun
```

`spring-boot-docker-compose` 가 `compose.yaml` 의 MariaDB 를 자동으로 띄우고 연결한다.

- 헬스 체크: http://localhost:8080/api/ping
- Swagger: http://localhost:8080/swagger-ui.html
- Actuator: http://localhost:8080/actuator/health

## DB 구조
테이블 설계와 화면별 사용 테이블은 [docs/ERD.md](docs/ERD.md) 참고.

## DB 접속 (DataGrip, DBeaver 등)
- host `localhost` / port **3307** / db `careerlog` / user·password `careerlog`

## MyBatis 규칙
- Mapper 인터페이스: 각 도메인 패키지 (`com.careerlog.user.UserMapper`)
- Mapper XML: `src/main/resources/mapper/<도메인>/<이름>Mapper.xml`
- 컬럼 `snake_case` → 필드 `camelCase` 자동 매핑
- `created_at` / `updated_at` 은 DB 기본값으로 관리
- 스키마 변경은 Flyway 마이그레이션(`db/migration/V{n}__설명.sql`)으로만

## 테스트
```bash
./gradlew test
```
Testcontainers 가 MariaDB 컨테이너를 띄우므로 Docker 가 실행 중이어야 한다.

## 패키지 구조
```
com.careerlog
 ├─ auth      GitHub OAuth2, JWT
 ├─ user
 ├─ worklog   오늘 기록 (문제·행동·결과·수치)
 ├─ project
 ├─ tag
 ├─ github    PR 동기화, 기록 연결
 ├─ stats     모아보기 통계
 ├─ resume    이력서 초안 (2단계)
 └─ common    config, exception, response, entity
```

## 진행 순서
1. [x] 프로젝트 기반 (Flyway, 공통 응답·예외, Swagger)
2. [ ] GitHub OAuth 로그인 + JWT
3. [ ] 기록 / 프로젝트 / 태그 CRUD
4. [ ] GitHub PR 동기화 · 기록 연결
5. [ ] 모아보기 통계 API
6. [ ] Dockerfile · Nginx · 배포 · GitHub Actions
7. [ ] 이력서 초안 (템플릿 → 나중에 LLM)
