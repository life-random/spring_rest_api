---
name: git-commit
description: Use when reviewing repository changes and preparing or creating a Git commit with an accurate, conventional commit message.
---

# Git Commit

저장소 변경을 코드와 diff 근거로 분석해 목적에 맞는 커밋 메시지를 만들고, 안전하게 커밋한다.

## 절차

1. 사용자가 커밋을 요청하면 우선 `git add .`를 실행해 현재 작업 트리의 변경사항을 스테이징한다. 이는 사용자가 명시적으로 지정한 선호다. 그 다음 `git status --short` 및 `git diff --cached --stat`으로 스테이징 결과를 파악하고 staged diff를 살핀다. 커밋되지 않은 사용자 변경을 덮어쓰거나 되돌리지 않는다.
2. 파일 목록만 보고 추측하지 않는다. 관련 소스, 테스트, 설정 및 diff를 읽어 실제 목적과 동작 변화를 파악한다. 필요한 경우 `git diff --check`로 공백 오류도 확인한다.
3. 변경 경계와 의도를 확인한다. 서로 무관한 변경은 섞지 않는다. 이미 staged된 변경과 unstaged 변경을 구분하며, 기존 staged 내용을 임의로 unstaging하지 않는다.
4. 저장소의 기존 커밋 메시지 관례를 `git log -5 --pretty=%s`로 확인한다. 별도 관례가 없으면 Conventional Commits 형식을 사용한다 (`feat`, `fix`, `refactor`, `test`, `docs`, `build`, `chore`).
5. 제목은 명령형 또는 변경을 명확히 표현하는 짧은 문장으로 작성하고, 가능하면 50자 안팎으로 제한한다. 메시지는 diff가 실제로 바꾼 점을 표현해야 하며, 근거 없는 효과나 구현 세부를 부풀리지 않는다. 필요할 때만 본문에 이유와 핵심 내용을 적는다.
6. 사용자 요청이 “메시지 작성/제안”이면 메시지를 보여주고 멈춘다. 사용자가 커밋까지 명시적으로 요청한 경우에만 커밋한다. 명시 요청이 있으면 확인 질문 없이 진행하고, 1단계에서 `git add .`로 스테이징한 현재 변경 전체를 대상으로 삼는다. 커밋 대상에 비밀정보, 생성물, 무관하거나 의도하지 않은 파일이 포함된 것을 발견하면 멈추고 이유를 보고한다.
7. 커밋 시 메시지는 `git commit -m "..."`로 전달한다. 사용자가 요청하지 않은 amend, rebase, reset, force push는 하지 않는다. 커밋 후 `git status --short`와 `git log -1 --oneline`으로 결과를 확인한다.

## 메시지 예시

- `feat: add article search endpoint`
- `fix: handle empty article titles`
- `refactor: simplify article lookup`
- `test: cover article search cases`

## 보고

완료 후 커밋 여부, 사용한 메시지, 변경 요약을 간결하게 보고한다. 차단 요인이 있으면 어떤 변경과 규칙이 충돌했는지 구체적으로 밝힌다.
