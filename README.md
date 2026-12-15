# portfolio-site

프로젝트와 개발 기록을 관리자 페이지에서 직접 관리하기 위해 만든 개인 포트폴리오 사이트입니다.

- 배포 주소: https://wonjiee.vercel.app/

## 기술 스택

- **Frontend**: Vue 3, Vite, Pinia, Vue Router, Bootstrap
- **Backend**: Java 21, Spring Boot, Spring Security, JWT, JPA
- **DB**: TiDB Cloud (MySQL 호환)
- **Deploy**: Vercel (프론트엔드), Render + Docker (백엔드), UptimeRobot

## 주요 기능

- JWT 기반 관리자 로그인 (`/admin`)
- 프로젝트, 블로그 글, 방문자 문의 관리 (CRUD)
- 마크다운 본문 작성 및 유튜브 영상 임베드
- 추천 프로젝트, 상단 고정 글, 노출 순서 설정

## 구조

```text
portfolio-site/
├── frontend/   # Vue 3 + Vite
└── backend/    # Spring Boot (Docker)
```

## 해결한 문제

- SPA 새로고침 시 404 → Vercel rewrite 설정으로 처리
- 섹션 이동 후 뒤로가기 시 스크롤 위치가 어긋나는 문제 수정
- Railway MySQL 체험 종료 후 TiDB Cloud로 이전해 전체 무료 플랜으로 운영
- 이미지를 WebP로 변환해 용량을 약 1/20로 축소
