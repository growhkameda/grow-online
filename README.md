# Git ハンズオン用 Spring Boot プロジェクト

Git の基本操作を学ぶための、シンプルなタスク管理 API です！

## 前提条件

- Java 21 以上
- Git

Gradle は同梱の Wrapper（`gradlew`）を使うため、別途インストール不要です。

## 起動方法

```bash
# Windows
.\gradlew.bat bootRun

# macOS / Linux
./gradlew bootRun
```

起動後、ブラウザまたは curl で確認できます。

```bash
curl http://localhost:8080/api/tasks
```

## API 一覧

| メソッド | パス | 説明 |
|---------|------|------|
| GET | `/api/tasks` | タスク一覧を取得 |
| GET | `/api/tasks/{id}` | タスクを1件取得 |
| POST | `/api/tasks` | タスクを追加 |

### タスク追加の例

```bash
curl -X POST http://localhost:8080/api/tasks -H "Content-Type: application/json" -d "{\"title\": \"ブランチを作成する\"}"
```

## テスト実行

```bash
.\gradlew.bat test
```

## Git ハンズオン例

### 1. リポジトリの初期化

```bash
git init
git status
git add .
git commit -m "Initial commit: Spring Boot プロジェクトを追加"
```

### 2. 変更とコミット

`TaskController` の初期タスクを1件追加し、コミットします。

```bash
git status
git diff
git add src/main/java/com/example/githandson/controller/TaskController.java
git commit -m "feat: 初期タスクを追加"
```

### 3. ブランチとマージ

```bash
git checkout -b feature/add-health-endpoint
# 機能を追加してコミット
git checkout main
git merge feature/add-health-endpoint
```

### 4. コンフリクトの体験（任意）

2人（または2ブランチ）で同じファイルの同じ行を変更し、`git merge` でコンフリクトを解消する練習ができます。

## プロジェクト構成

```
git-hands-on/
├── build.gradle
├── settings.gradle
├── gradlew / gradlew.bat
└── src/
    ├── main/java/com/example/githandson/
    │   ├── GitHandsOnApplication.java
    │   ├── controller/TaskController.java
    │   └── model/Task.java
    └── test/java/...
```

## 次のステップ

- GitHub にリポジトリを作成して `git remote add` / `git push`
- Pull Request の作成とレビューの練習
- `.gitignore` の役割を確認（`build/` がコミットされないことを確認）
