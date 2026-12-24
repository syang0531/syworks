# SY World Core 배포 가이드

배포처는 둘이다. **GitHub Releases**(이 저장소)와 **CurseForge** 프로젝트 `1604711`.

> **CurseForge 프로젝트는 옛 SY Works의 것이다.** 새 프로젝트 승인을 기다리지 않으려고 이미 승인된
> 프로젝트를 이어 쓴다. 주소는 <https://www.curseforge.com/minecraft/mc-mods/syworldcore>로 바꾼다(slug `syworldcore`, 옛 slug는 `syworks`).
> 프로젝트 이름·설명에 넣을 내용은 [`docs/curseforge/등록정보.md`](docs/curseforge/등록정보.md).

## 흐름

| 단계 | 하는 일 | 결과 |
|---|---|---|
| 1 | 변경을 PR로 올린다 | `Build`와 `Server smoke test`가 돈다 |
| 2 | PR 브랜치에 `vX.Y.Z-beta.N` 태그를 민다 | GitHub **Pre-release** + CurseForge **Beta** |
| 3 | CurseForge 앱에서 받아 실제 환경에서 확인한다 | 문제가 있으면 고쳐서 `beta.N+1` |
| 4 | 괜찮으면 PR을 `main`에 머지한다 | |
| 5 | `main`에 `vX.Y.Z` 태그를 민다 | GitHub **Latest** + CurseForge **Release** |

```bash
git tag v2.0.0-beta.1 && git push origin v2.0.0-beta.1     # 테스트
git tag v2.0.0 && git push origin v2.0.0                   # 정식 (main에서)
```

태그 대신 GitHub의 Actions → Release → **Run workflow**에 버전을 넣어도 된다. 이때는 워크플로가
태그를 직접 만든다. 정식 버전은 `main`에서만 돌릴 수 있다.

> **클라우드 작업 세션은 태그를 만들 수 없다.** `git push`로도 GitHub API로도 태그 쓰기가 거부되고(403),
> 워크플로 수동 실행도 막혀 있다. 공개 배포를 시작하는 한 걸음은 사람이 누른다 — 2.0.0-beta.1과 2.0.0 둘 다
> Stan이 GitHub의 **Releases → Draft a new release**에서 만들었다. 아래 주소를 열어 태그와 Target을 확인하고
> Publish를 누르면 태그가 생기고 워크플로가 돈다(워크플로가 그 릴리스에 jar와 변경 내역을 채운다).
>
> - 테스트: `https://github.com/syang0531/syworks/releases/new?tag=vX.Y.Z-beta.N&target=<PR 브랜치>&prerelease=1`
> - 정식: `https://github.com/syang0531/syworks/releases/new?tag=vX.Y.Z&target=main`

## 워크플로가 하는 일 (`.github/workflows/`)

| 파일 | 언제 | 무엇을 |
|---|---|---|
| `build.yml` | PR, `main` 푸시 | `./gradlew build` — 컴파일, 단위 테스트, 던전 데이터 검증 |
| `smoke.yml` | PR, `main` 푸시, 릴리스 직전 | 전용 서버를 띄워 월드가 `Done`까지 가는지, 우리 네임스페이스를 가리키는 ERROR가 없는지 |
| `release.yml` | `v*` 태그, 수동 실행 | smoke 통과 후 빌드 → CurseForge 업로드 → GitHub Release |

- 버전은 **태그에서 온다.** `gradle.properties`의 `mod_version`은 로컬 빌드용 기본값이다
- 채널은 버전 문자열이 정한다. `-alpha`가 있으면 Alpha, 그 밖의 `-`가 있으면 Beta, 없으면 Release
- 변경 내역은 `CHANGELOG.md`의 `## <버전>` 구간이다. 테스트 버전은 제 구간이 없으면 정식 버전 구간을 쓴다
- 업로드는 저장소 시크릿 `CURSEFORGE_TOKEN`을 쓴다. 필수 의존성은 없다(NeoForge뿐)

## 정식 배포 전 체크

- [ ] `CHANGELOG.md` 맨 위에 `## X.Y.Z` 구간이 있는가
- [ ] `gradle.properties`의 `mod_version`이 같은 버전인가
- [ ] beta를 Stan이 실제 환경에서 확인했는가
- [ ] PR이 `main`에 머지됐는가
- [ ] 릴리스 뒤 [SY World 모드팩](https://github.com/syang0531/syworld)의 모드 목록을 새 파일로 올렸는가
  (팩에는 CurseForge에서 **승인된 파일만** 넣을 수 있다)

## 로컬에서 직접 올리기 (비상용)

```bash
CURSEFORGE_TOKEN=xxxx RELEASE_TYPE=beta ./gradlew publishCurseForge -Pmod_version=2.0.0-beta.1 --no-configuration-cache
```
