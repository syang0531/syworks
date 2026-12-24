# SY World Core

마인크래프트 자바 에디션 모드. **SY 패밀리 네 모드를 합친 한 모드**이고, SY World 모드팩의 핵심이다.
어떻게 합쳤는지는 `docs/통합-기록.md`.

## 환경

| 항목 | 값 |
|---|---|
| Minecraft | 26.2 (Java Edition) |
| 모드로더 | NeoForge 26.2.0.88 |
| Java | 25 |
| modid | `syworldcore` |
| 빌드 | `./gradlew build` / 실행 `./gradlew runClient` — **저장소 루트에서** |
| 배포 | CurseForge 프로젝트 `1604711` (옛 SY Works). `PUBLISHING.md` |

## 모듈

| 모듈 | 폴더 | 네임스페이스 · 패키지 | 작업 지침 |
|---|---|---|---|
| SY Dungeon | `modules/sydungeon/` | `sydungeon` · `com.syang.sydungeon` | `modules/sydungeon/CLAUDE.md` |
| SY Village | `modules/syvillage/` | `syvillage` · `com.syang.syvillage` | `modules/syvillage/CLAUDE.md` |
| SY Magic | `modules/symagic/` | `symagic` · `com.syang.symagic` | `modules/symagic/docs/기획.md` · `진행상황.md` |
| SY Works | `modules/syworks/` | `syworks` · `com.syang.syworks` | `modules/syworks/docs/정체성-재설계.md` · `진행상황.md` |

**모듈을 고치기 전에 그 모듈의 작업 지침을 먼저 읽는다.** 던전과 마을은 각자 불변 원칙이 있고,
이 문서는 그것을 대신하지 않는다.

**모듈 문서와 도구의 경로는 그 모듈 폴더 기준이다.** `modules/sydungeon/CLAUDE.md`가
`docs/concepts.md`나 `python tools/validate_data.py`라고 쓰면 `modules/sydungeon/` 안에서의 경로다.
예외는 Gradle뿐이다 — `./gradlew`, `build/`, `run/`, `gradle.properties`는 저장소 루트에 있다.

## 통합 규칙

### 1. 모드 ID는 하나, 콘텐츠 ID는 넷 그대로

`@Mod`는 `com.syang.syworldcore.SyWorldCore` 하나뿐이고, 모듈의 `init(modBus, container)`를 차례로 부른다.
블록·아이템·구조물·제작법·태그는 **합치기 전의 네임스페이스에 그대로 등록한다**
(`syworks:` · `symagic:` · `syvillage:` · `sydungeon:`).

> **네임스페이스를 `syworldcore:`로 옮기지 않는다.** 저장된 월드는 그 ID를 그대로 품고 있다.
> 옮기면 놓아 둔 기계가 사라지고, 가방 속 지팡이가 사라지고, 이미 생성된 던전이 구조물로 인식되지 않는다.

모듈 클래스의 `MOD_ID` / `MODID` 상수는 그래서 **네임스페이스**라는 뜻으로만 쓴다.

### 2. 모드 ID를 따라가는 것은 둘이다

- **`@EventBusSubscriber(modid = SyWorldCore.MOD_ID)`** — 로드된 모드의 ID가 아니면 그 클래스는
  **말없이 건너뛴다.** 모듈의 네임스페이스 상수를 쓰면 이벤트가 하나도 안 온다
- **설정 파일 이름** — 기본값이 `<모드 ID>-common.toml`이다. 모듈이 설정을 등록할 때는 파일 이름을
  직접 준다(`SyVillage.init`). 안 주면 플레이어가 쓰던 설정이 버려진다

### 3. jar에 하나뿐인 것은 루트 `src/`에 둔다

`neoforge.mods.toml` · `pack.mcmeta` · `logo.png` · `@Mod` 클래스. 모듈의 `src/main/resources`에
같은 경로의 파일을 두면 빌드가 중복으로 실패한다.

### 4. 데이터 생성 결과는 루트 `src/generated/resources` 하나다

`runData`는 출력 폴더가 하나라 모든 모듈의 생성기가 여기에 쓴다. 손으로 고치지 않는다.
provider의 `getName()`은 모듈끼리 겹치면 안 된다(겹치면 datagen이 시작할 때 실패한다).

### 5. 새 모듈을 더할 때

1. `modules/<이름>/src/main/{java,resources}`를 만들고 `build.gradle`의 `moduleNames`에 이름을 넣는다
2. 모듈 진입 클래스에 `public static void init(IEventBus, ModContainer)`를 두고 `SyWorldCore`에서 부른다
3. 네임스페이스는 모듈 이름을 쓴다. 따로 배포한 적이 있는 모드라면 `neoforge.mods.toml`에
   `incompatible`로 적는다

## 코드 규약

- 식별자·주석·커밋 메시지는 영어. 설계 문서는 한국어
- 영구 기록은 전부 이 저장소의 md 파일로 남긴다
- 로깅은 모듈마다 제 로거(`SyDungeon.LOGGER` 등)를 쓴다

## 배포

`PUBLISHING.md`. 요약: PR → `vX.Y.Z-beta.N` 태그(CurseForge Beta) → Stan이 확인 → main 머지 →
`vX.Y.Z` 태그(CurseForge Release). 태그를 밀면 서버를 띄워 월드 생성까지 확인한 뒤에 올라간다.
