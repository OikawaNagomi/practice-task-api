CREATE TABLE tasks
(
    id         BIGSERIAL PRIMARY KEY,                          -- タスクID。1から自動採番
    content    VARCHAR(50) NOT NULL,                           -- タスクの内容。最大50文字、必須
    status     VARCHAR(20) NOT NULL,                           -- 状態を表示。必須
    created_at TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP, -- 作成日時
    updated_at TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP  -- 更新日時
);