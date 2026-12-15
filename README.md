# Jiwon Eom — Portfolio Website

프로젝트와 개발 기록을 관리자 대시보드에서 직접 등록·운영할 수 있도록 구축한 풀스택 개인 포트폴리오 웹 서비스입니다.

- **배포 URL**: https://wonjiee.vercel.app/

## 기술 스택

| 구분 | 기술 |
| --- | --- |
| **Frontend** | Vue 3, Vite, Pinia, Vue Router, Bootstrap 5, Markdown-it |
| **Backend** | Java 21, Spring Boot, Spring Security, JWT, Spring Data JPA |
| **Database** | MySQL 호환 클라우드 DB (TiDB Cloud) |
| **Infra & Deploy** | Vercel (Frontend), Render + Docker (Backend), UptimeRobot |

## 주요 기능

- **프로젝트 포트폴리오**: 마크다운 기반 상세 설명, 기술 스택 태그, 유튜브 플레이 영상 임베드, 메인 추천(`featured`) 및 노출 순서 관리
- **기술 블로그**: 마크다운 게시글 작성·수정·삭제, 상단 고정(`pinned`) 및 본문 미리보기 자동 추출
- **방문자 문의**: 이메일·메시지 전송 및 관리자 페이지 내 문의 내역 확인·관리
- **관리자 대시보드**: JWT 인증 기반 관리자 로그인(`/login`), 토큰 만료 감지 및 라우트 보호

## 프로젝트 구조

```text
portfolio-site/
├── frontend/   # Vue 3 + Vite SPA 클라이언트
└── backend/    # Spring Boot REST API 서버 (Docker 기반 배포)
```

## 주요 개선 및 운영 기록

- **SPA 라우팅 및 스크롤 복원**: Vercel rewrite 설정으로 새로고침 404 문제를 해결하고, 섹션 해시 이동 및 브라우저 뒤로가기 시 스크롤 위치 복원 로직 구현
- **클라우드 DB 마이그레이션**: Railway MySQL에서 SSL 연결 기반 TiDB Cloud로 이전하여 프론트엔드·백엔드·DB 전체 무료 플랜 운영 환경 구축
- **리소스 최적화**: 프로젝트 및 프로필 이미지를 WebP 포맷으로 전환해 이미지 용량을 약 95% 절감
