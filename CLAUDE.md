# 커리어로그 API (careerlogAPI)

매일 업무를 기록(문제·행동·결과·수치)하고, 쌓인 기록과 GitHub PR로 이력서 초안을 만드는 서비스의 API 서버.
지금은 API만 개발 중이고, 화면(프론트)은 나중에 별도 저장소로 만든다.

## 스택
- Java 21, Spring Boot 4.2, Gradle (**Groovy DSL**: build.gradle, settings.gradle)
- MariaDB 11.4 + **MyBatis**(XML 매퍼) + Flyway
- Spring Security + JWT(jjwt 0.12), 나중에 GitHub OAuth2
- Swagger(springdoc), Actuator, Lombok
- 테스트: JUnit 5, Testcontainers(MariaDB)

## 실행 / 테스트
- Docker Desktop 이 켜져 있어야 한다.
- 실행: `./gradlew bootRun` 또는 IntelliJ 에서 CareerlogApplication 실행
  - spring-boot-docker-compose 가 compose.yaml 의 MariaDB 를 자동으로 띄운다.
- 테스트: `./gradlew test`
- 로컬 DB: localhost:**3307** / careerlog / careerlog / careerlog (3306 은 다른 MySQL 이 쓰는 중)
- Swagger: http://localhost:8080/swagger-ui.html
  - `POST /api/dev/login?githubId=1` 로 토큰 발급 → Authorize 에 토큰 입력 (local 프로필 전용, 해당 githubId 의 개발용 사용자를 찾거나 만든다)

## 패키지 구조
```
com.careerlog
 ├─ auth      JWT (JwtProvider, JwtAuthenticationFilter, EntryPoint), 개발용 로그인
 ├─ user / project / tag / worklog / github / stats / resume
 └─ common    config, exception(ErrorCode, BusinessException), response(ApiResponse)
resources/mapper/<도메인>/<이름>Mapper.xml
resources/db/migration/V{n}__설명.sql
```
도메인마다 Controller → Service → Mapper(인터페이스) + XML, dto 는 record.

## 규칙
- 응답은 항상 `ApiResponse` 로 감싼다. 에러는 `throw new BusinessException(ErrorCode.XXX)`.
- 모든 조회·수정·삭제 SQL 에 `user_id = #{userId}` 조건. 남의 데이터는 404.
- 로그인 사용자 id 는 컨트롤러에서 `@AuthenticationPrincipal Long userId` 로 받는다.
- DB 스키마 변경은 새 Flyway 파일로만. **이미 적용된 V1, V2 는 수정 금지.**
- 컬럼은 snake_case, 필드는 camelCase (map-underscore-to-camel-case 켜져 있음).
- created_at / updated_at 은 DB 기본값으로 관리.
- Spring Boot 4 는 Jackson 3 → `tools.jackson.databind...` 를 import (com.fasterxml 아님).
- 테이블 설계는 docs/ERD.md 참고.

## Git
- **커밋과 PR 은 사용자가 직접 한다. 요청받지 않으면 커밋하지 않는다.**
- 기능마다 `feat/xxx` 브랜치 → PR → main 머지.

## 진행 상황
- [x] 0. 기반 (Spring Boot, MariaDB, MyBatis, Flyway, 공통 응답·예외, Swagger)
- [x] DB 스키마 V2 (projects, tags, work_logs, pull_requests, 연결 테이블)
- [x] 1. JWT 인증 뼈대 (JwtProvider, 필터, 401 EntryPoint, /api/dev/login, /api/me 임시)
- [ ] 2. 프로젝트 / 태그 CRUD  ← 다음
- [ ] 3. 오늘 기록(work_logs) CRUD
- [ ] 4. GitHub OAuth 로그인 + PR 동기화
- [ ] 5. 모아보기 통계 API
- [ ] 6. 배포 (Dockerfile, compose.prod, Nginx, EC2, GitHub Actions)
- [ ] 7. 이력서 초안 (템플릿 방식, 나중에 LLM 으로 교체)

## 작업 방식
- 사용자는 공부하면서 직접 짜는 중이다. "설명해 줘"라고 하면 코드를 바로 고치지 말고 방법과 예시 코드로 설명한다.
