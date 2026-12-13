# ERD

```mermaid
erDiagram
    users ||--o{ projects : has
    users ||--o{ tags : has
    users ||--o{ work_logs : writes
    users ||--o{ pull_requests : owns
    projects |o--o{ work_logs : groups
    work_logs ||--o{ work_log_tags : ""
    tags ||--o{ work_log_tags : ""
    work_logs ||--o{ work_log_pull_requests : ""
    pull_requests ||--o{ work_log_pull_requests : ""

    users {
        BIGINT id PK
        BIGINT github_id UK
        VARCHAR login
        VARCHAR name
        VARCHAR email
        VARCHAR avatar_url
        VARCHAR github_access_token "암호화 저장"
    }
    projects {
        BIGINT id PK
        BIGINT user_id FK
        VARCHAR name "user 내 UNIQUE"
        DATE started_on
        DATE ended_on
    }
    tags {
        BIGINT id PK
        BIGINT user_id FK
        VARCHAR name "user 내 UNIQUE"
    }
    work_logs {
        BIGINT id PK
        BIGINT user_id FK
        BIGINT project_id FK "nullable"
        DATE log_date
        VARCHAR title
        TEXT problem
        TEXT action
        TEXT result
        VARCHAR metric
        VARCHAR status "DRAFT / SAVED"
    }
    pull_requests {
        BIGINT id PK
        BIGINT user_id FK
        BIGINT github_pr_id "user 내 UNIQUE"
        VARCHAR repo_full_name
        INT number
        VARCHAR title
        VARCHAR state "OPEN / MERGED / CLOSED"
        INT additions
        INT deletions
        DATETIME opened_at
        DATETIME merged_at
    }
    work_log_tags {
        BIGINT work_log_id PK
        BIGINT tag_id PK
    }
    work_log_pull_requests {
        BIGINT work_log_id PK
        BIGINT pull_request_id PK
    }
```

## 화면 ↔ 테이블

| 화면 | 쓰는 테이블 |
|---|---|
| 오늘 기록 (작성 폼) | `work_logs`, `projects`, `tags`, `work_log_tags`, `work_log_pull_requests` |
| 오늘 GitHub 활동 | `pull_requests` (+ 연결 여부는 `work_log_pull_requests`) |
| 이번 주 / 연속 기록 | `work_logs.log_date` 로 계산 (별도 테이블 없음) |
| 모아보기 통계 | `work_logs` 집계 (수치 비율 = `metric` 이 비어있지 않은 비율) |
| 프로젝트별 성과 | `projects` + `work_logs` + `work_log_pull_requests` 집계 |
| 많이 쓴 태그 | `work_log_tags` GROUP BY `tag_id` |
| 이력서 초안 | 2단계에서 `resumes`, `resume_sections` 추가 (V3) |

## 규칙
- 모든 데이터는 `user_id` 로 소유자를 구분한다. 조회 쿼리에는 항상 `user_id` 조건을 건다.
- 사용자 삭제 시 하위 데이터는 `ON DELETE CASCADE`, 프로젝트 삭제 시 기록은 남기고 `project_id` 만 NULL.
- 스키마 변경은 새 Flyway 파일(`V{n}__설명.sql`)로만 한다. 이미 적용된 파일은 수정하지 않는다.
