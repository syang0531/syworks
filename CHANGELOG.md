# 변경 내역

릴리스 워크플로가 `## <버전>` 구간을 그대로 뽑아 CurseForge 변경 내역과 GitHub Release 본문으로 씁니다.
버전을 올릴 때 **맨 위에** 새 구간을 추가하세요. 테스트 버전(`2.0.0-beta.1`)은 제 구간이 없으면
정식 버전(`2.0.0`)의 구간을 씁니다.

합치기 전 모듈별 내역은 [SY Works](modules/syworks/CHANGELOG.md) ·
[SY Magic](modules/symagic/CHANGELOG.md) · [SY Village](modules/syvillage/CHANGELOG.md) ·
[SY Dungeon](modules/sydungeon/CHANGELOG.md)에 그대로 있습니다.

## 2.0.1

- **새 로고.** 모드 목록과 CurseForge 페이지의 그림이 SY World Core 것으로 바뀌었다 —
  가운데 코어를 던전·마을·기계·마법 네 장면이 둘러싼다
- 모드 정보의 홈페이지 주소가 새 CurseForge 주소(`mc-mods/syworldcore`)를 가리킨다

기능은 2.0.0과 같다.

## 2.0.0

**SY Works가 SY World Core가 됐다.** 따로 배포하던 모드 넷을 jar 하나로 합쳤다.

- **들어 있는 것** — SY Works 1.1.2 · SY Magic 1.0.0 · SY Village 1.0.0 · SY Dungeon 1.0.0.
  기능은 합치기 전과 같다
- **기존 월드는 그대로 열린다.** 블록·아이템·구조물·제작법의 ID를 바꾸지 않았다.
  모드 ID만 `syworldcore` 하나가 됐다
- **SY Dungeon · SY Village · SY Magic · SY Works jar는 지워야 한다.** 함께 넣으면 같은 ID를
  두 번 등록하게 되므로, 시작할 때 어느 jar를 빼야 하는지 알려 주고 멈춘다
- SY Village 설정 파일은 이름이 그대로다(`syvillage-common.toml`, `syvillage-client.toml`)
