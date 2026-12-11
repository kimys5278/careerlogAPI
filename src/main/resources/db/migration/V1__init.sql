-- 사용자 (GitHub 로그인)
CREATE TABLE users (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    github_id   BIGINT       NOT NULL UNIQUE,
    login       VARCHAR(100) NOT NULL,
    name        VARCHAR(100),
    email       VARCHAR(255),
    avatar_url  VARCHAR(500),
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;
