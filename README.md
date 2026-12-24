# SY World Core

**SY 패밀리를 한 모드로.** 던전, 마을 도면, 지팡이, 기계가 jar 하나에 들어 있다.
[SY World](https://github.com/syang0531/syworld) 모드팩의 핵심 모드다.

Minecraft **26.2** / **NeoForge 26.2.0.88** (Java 25) · 다른 모드에 의존하지 않는다 ·
[CurseForge](https://www.curseforge.com/minecraft/mc-mods/syworldcore) · MIT

## 무엇이 들어 있나

2.0.0에서 따로 배포하던 모드 넷을 하나로 합쳤다. 각각은 이제 이 모드의 **모듈**이다.

| 모듈 | 한 줄 | 자세히 |
|---|---|---|
| **SY Dungeon** | 손으로 지은 조각을 직소가 이어 붙여 매번 다른 던전 스물일곱 가지 | [modules/sydungeon](modules/sydungeon/README.md) |
| **SY Village** | 마을 건물 전부의 도면, 떠나지 않는 골렘, 이주하는 가족 | [modules/syvillage](modules/syvillage/README.md) |
| **SY Magic** | 지팡이 한 자루와 바닐라 재료로 만드는 마법책 | [modules/symagic](modules/symagic/README.md) |
| **SY Works** | 이미 캔 잡템을 바닐라 재료와 경험치로 되돌리는 기계 셋 | [modules/syworks](modules/syworks/README.md) |

## 따로 쓰던 모드에서 넘어오기

- **기존 월드는 그대로 열린다.** 블록·아이템·구조물의 ID를 바꾸지 않았다
  (`syworks:kiln`, `sydungeon:dungeon` 그대로다). 모드 ID만 `syworldcore` 하나가 됐다.
- **예전 jar 넷은 지운다.** SY Dungeon · SY Village · SY Magic · SY Works를 SY World Core와
  함께 넣으면 같은 ID를 두 번 등록하게 되므로, 로더가 시작할 때 어느 jar를 빼야 하는지 알려 주고 멈춘다.
- SY Village 설정 파일(`syvillage-common.toml`, `syvillage-client.toml`)도 이름이 그대로라 이어서 쓴다.

## 빌드

```bash
./gradlew build        # 컴파일 + 단위 테스트(SY Village) + 데이터 검증(SY Dungeon)
./gradlew runClient    # 개발 클라이언트
./gradlew runServer    # 전용 서버
./gradlew runData      # 데이터 생성 (SY Works · SY Magic) → src/generated/resources
```

## 저장소 구조

```
src/main/                     모드에 하나뿐인 것: @Mod 클래스, neoforge.mods.toml, pack.mcmeta, logo
src/generated/resources/      데이터 생성 결과 (모듈 공용)
modules/<모듈>/src/           모듈의 코드와 리소스
modules/<모듈>/docs · tools   모듈의 설계 문서와 도구
docs/                         통합 기록, CurseForge 등록 정보
```

모듈마다 `src/` · `docs/` · `tools/`를 통째로 두었다. 모듈 문서와 도구가 쓰는 경로
(`docs/concepts.md`, `python tools/validate_data.py`)는 **그 모듈 폴더 기준**으로 그대로 맞는다.
Gradle은 저장소 루트에서 돈다.

- 작업 지침: [CLAUDE.md](CLAUDE.md)
- 배포: [PUBLISHING.md](PUBLISHING.md)
- 어떻게 합쳤나: [docs/통합-기록.md](docs/통합-기록.md)
- 변경 내역: [CHANGELOG.md](CHANGELOG.md)
