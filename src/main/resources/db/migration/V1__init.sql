-- 사용자 (GitHub 로그인)
CREATE TABLE users (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    github_id     BIGINT       NOT NULL UNIQUE,
    login         VARCHAR(100) NOT NULL,
    name          VARCHAR(100),
    email         VARCHAR(255),
    avatar_url    VARCHAR(500),
    created_at    DATETIME(6)  NOT NULL,
    updated_at    DATETIME(6)  NOT NULL
);
