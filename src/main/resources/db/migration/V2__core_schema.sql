-- =========================================================
-- V2: 커리어로그 핵심 테이블
--   오늘 기록 / 프로젝트 / 태그 / GitHub PR 과 그 연결
--   (이력서 초안 테이블은 2단계에서 V3 로 추가)
-- =========================================================

-- GitHub API 호출용 토큰 (애플리케이션에서 암호화해서 저장)
ALTER TABLE users
    ADD COLUMN github_access_token VARCHAR(1000) NULL AFTER avatar_url;


-- 프로젝트 -------------------------------------------------
CREATE TABLE projects (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT       NOT NULL,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(500) NULL,
    started_on  DATE         NULL,
    ended_on    DATE         NULL,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT uk_projects_user_name UNIQUE (user_id, name),
    CONSTRAINT fk_projects_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;


-- 태그 -----------------------------------------------------
CREATE TABLE tags (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT      NOT NULL,
    name        VARCHAR(50) NOT NULL,
    created_at  DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_tags_user_name UNIQUE (user_id, name),
    CONSTRAINT fk_tags_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;


-- 오늘 기록 (업무일지) ---------------------------------------
--   문제 / 행동 / 결과 / 수치  → 나중에 이력서 문장의 재료
CREATE TABLE work_logs (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT       NOT NULL,
    project_id  BIGINT       NULL,
    log_date    DATE         NOT NULL,
    title       VARCHAR(200) NOT NULL,
    problem     TEXT         NULL,
    action      TEXT         NULL,
    result      TEXT         NULL,
    metric      VARCHAR(500) NULL,                 -- 예: 평균 응답 800ms → 120ms
    status      VARCHAR(20)  NOT NULL DEFAULT 'DRAFT', -- DRAFT(임시 저장) / SAVED(기록 저장)
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_work_logs_user    FOREIGN KEY (user_id)    REFERENCES users (id)    ON DELETE CASCADE,
    CONSTRAINT fk_work_logs_project FOREIGN KEY (project_id) REFERENCES projects (id) ON DELETE SET NULL,
    CONSTRAINT ck_work_logs_status  CHECK (status IN ('DRAFT', 'SAVED')),
    INDEX idx_work_logs_user_date (user_id, log_date),
    INDEX idx_work_logs_project (project_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;


-- 기록 ↔ 태그 (N:M) -----------------------------------------
CREATE TABLE work_log_tags (
    work_log_id BIGINT NOT NULL,
    tag_id      BIGINT NOT NULL,
    PRIMARY KEY (work_log_id, tag_id),
    CONSTRAINT fk_wlt_work_log FOREIGN KEY (work_log_id) REFERENCES work_logs (id) ON DELETE CASCADE,
    CONSTRAINT fk_wlt_tag      FOREIGN KEY (tag_id)      REFERENCES tags (id)      ON DELETE CASCADE,
    INDEX idx_wlt_tag (tag_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;


-- GitHub PR (동기화해서 저장) --------------------------------
CREATE TABLE pull_requests (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id         BIGINT       NOT NULL,
    github_pr_id    BIGINT       NOT NULL,          -- GitHub 의 PR 고유 id
    repo_full_name  VARCHAR(200) NOT NULL,          -- 예: kimys5278/careerlogAPI
    number          INT          NOT NULL,
    title           VARCHAR(500) NOT NULL,
    url             VARCHAR(500) NOT NULL,
    state           VARCHAR(20)  NOT NULL,          -- OPEN / MERGED / CLOSED
    additions       INT          NOT NULL DEFAULT 0,
    deletions       INT          NOT NULL DEFAULT 0,
    opened_at       DATETIME     NOT NULL,
    merged_at       DATETIME     NULL,
    closed_at       DATETIME     NULL,
    synced_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT uk_pull_requests_user_pr UNIQUE (user_id, github_pr_id),
    CONSTRAINT fk_pull_requests_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT ck_pull_requests_state CHECK (state IN ('OPEN', 'MERGED', 'CLOSED')),
    INDEX idx_pull_requests_user_opened (user_id, opened_at)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;


-- 기록 ↔ PR (N:M) -------------------------------------------
CREATE TABLE work_log_pull_requests (
    work_log_id     BIGINT NOT NULL,
    pull_request_id BIGINT NOT NULL,
    PRIMARY KEY (work_log_id, pull_request_id),
    CONSTRAINT fk_wlpr_work_log     FOREIGN KEY (work_log_id)     REFERENCES work_logs (id)     ON DELETE CASCADE,
    CONSTRAINT fk_wlpr_pull_request FOREIGN KEY (pull_request_id) REFERENCES pull_requests (id) ON DELETE CASCADE,
    INDEX idx_wlpr_pull_request (pull_request_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;
