# Furnace

[한국어](#한국어) · [English](#english)

## 한국어

Furnace 는 Minecraft 1.21.1 서버입니다. 바닐라와 같은 결과를 내는 것을 목표로 하면서, 멀티스레드로 동작해 성능을 높입니다. 서버 본체와 함께 플러그인 API(`furnace-api`)와 Bukkit·Paper·Spigot 플러그인 호환 계층(`furnace-compat-paper`)을 제공합니다.

- **바닐라와 같은 동작**: 내부 구조는 자유롭게 바꾸되, 게임에서 관측되는 동작은 바닐라와 같게 합니다.
- **멀티스레드**: 월드 생성과 월드 처리를 여러 스레드로 나눕니다.
- **플러그인 호환**: 특정 플러그인이 아니라 일반적인 Bukkit·Paper·Spigot 플러그인을 지원하는 것을 목표로 합니다.
- **자체 플러그인 API**: `furnace-api` 로 플러그인을 만들 수 있습니다.

### 커뮤니티

Furnace 공식 디스코드: https://discord.gg/xbmFpemc8j

### 플러그인 호환에 대한 안내

Bukkit·Paper·Spigot 플러그인 호환은 해당 개발팀 또는 권리자가 Furnace 에서의 사용을 금하면 언제든 중단될 수 있습니다. 사전 예고 없이 중단될 수 있으며, 중단된 플러그인은 호환 지원 목록에서 제외되고 계속 동작한다고 보장하지 않습니다. 이 정책은 특정 플러그인을 겨냥하지 않고 모든 호환 계층에 같이 적용됩니다.

### 저장소에 없는 것

Mojang 의 약관(EULA) 때문에 아래 내용은 이 저장소와 배포 파일에 담지 않습니다. 서버가 처음 필요할 때 공식 주소에서 받아 자기 컴퓨터에서 만듭니다.

| 없는 것 | 언제, 어디에 만들어지나 |
|---|---|
| 바닐라 구조물, 데이터 팩, 영어 언어 파일 | 처음 켤 때 Mojang 서버 jar 를 받아 `cache/` 에 풉니다 |
| 블록·아이템 같은 게임 값 표 | 처음 켤 때 Mojang 서버 jar 에서 뽑아 `cache/` 에 만듭니다 |
| 플러그인이 쓰는 서버 내부 클래스(Mojang·Paper 코드) | Bukkit·Paper 플러그인을 처음 켤 때 PaperMC 에서 Paper 를 받아 `plugins/.libraries/compat` 에 만듭니다 |

처음 한 번만 인터넷이 필요하고 1분 안쪽이 더 걸립니다(4코어에서 표 18초, 플러그인용 27초). 결과는 저장해 다시 씁니다. 인터넷이 없는 서버는 같은 Furnace 판을 쓰는 다른 서버의 `cache` 와 `plugins/.libraries` 폴더를 복사해 오면 됩니다.

**이렇게 만들어진 클래스와 파일은 다시 배포하지 마세요.** Mojang 코드가 들어 있습니다.

### 소스에서 빌드하기

필요한 것: JDK 21, Git, 인터넷(Maven Central). Linux 에서 확인했고 Windows 는 확인하지 않았습니다.

```bash
git clone https://github.com/Furnace-MC/Furnace.git
cd Furnace
./gradlew :furnace-server:fatJar
```

1. 결과 파일은 `furnace-server/build/libs/furnace-server.jar` 입니다.
2. 빈 폴더에서 `java -XX:MaxTenuringThreshold=1 -XX:MaxGCPauseMillis=50 -jar furnace-server.jar` 를 한 번 실행해 생긴 `eula.txt` 를 읽고 동의한 뒤 다시 실행합니다. 로그에 `Extracted … vanilla data files` 와 `Done` 이 나오면 됩니다. 두 `-XX` 옵션은 메모리 청소로 틱이 멈추는 시간을 짧게 합니다.
3. `plugins/bukkit-plugins/` 에 Bukkit·Paper 플러그인을 넣고 켜면 `Plugin compatibility classes are ready` 가 한 번 나옵니다.

### 지원해 준 곳

Furnace 를 지원해 준 곳입니다.

- **애베베호스팅** — [홈페이지](https://furrr.kr/) · [디스코드](https://discord.gg/Av6GzPMmkU)

### 라이선스

| 모듈 | 라이선스 |
|---|---|
| 서버 본체(`furnace-server`), `furnace-compat-paper`, 시험·도구 모듈 | GPL-3.0-only |
| `furnace-api` | MIT |

플러그인이 `furnace-api` 에만 의존하면 플러그인의 라이선스는 자유입니다. 바닐라 Mojang 서버·클라이언트에서 추출한 데이터와 Mojang 의 코드·자산은 이 저장소의 라이선스 대상이 아니며 Mojang 의 약관(EULA)을 따릅니다.

### 책임 제한

Furnace 는 보증 없이 있는 그대로 제공합니다. 사용해서 생긴 데이터 손실이나 서버 문제 등은 법이 허용하는 범위에서 만든 사람과 기여자가 책임지지 않습니다. 자세한 내용은 [이용 안내와 책임 제한](DISCLAIMER.md)을 읽어 주세요.

## English

Furnace is a Minecraft 1.21.1 server. It aims to produce the same results as vanilla while running multithreaded for better performance. Alongside the server it ships a plugin API (`furnace-api`) and a Bukkit/Paper/Spigot plugin compatibility layer (`furnace-compat-paper`).

- **Vanilla-identical behavior**: internals are free to differ, but behavior observable in game matches vanilla.
- **Multithreaded**: world generation and world processing are spread across multiple threads.
- **Plugin compatibility**: the goal is to support ordinary Bukkit, Paper, and Spigot plugins in general, not specific plugins.
- **Own plugin API**: build plugins against `furnace-api`.

### Community

Official Furnace Discord: https://discord.gg/xbmFpemc8j

### Plugin compatibility notice

Compatibility with Bukkit, Paper, and Spigot plugins may be withdrawn at any time if a plugin's developer team or rights holder prohibits its use in Furnace. Support may end without prior notice; a plugin whose support has ended is removed from the compatibility list and is not guaranteed to keep working. This policy is not aimed at any particular plugin and applies to the whole compatibility layer.

### What is not in this repository

Because of Mojang's EULA, the following is not included here or in our downloads. The server builds it on your machine from official downloads when it first needs it.

| Not included | When and where it is created |
|---|---|
| Vanilla structures, data pack, English language file | On first start the server downloads the Mojang server jar and extracts it into `cache/` |
| Game value tables (blocks, items and so on) | On first start they are extracted from the Mojang server jar into `cache/` |
| Server internals used by plugins (Mojang and Paper code) | The first time a Bukkit or Paper plugin is loaded, Paper is downloaded from PaperMC and the classes are built into `plugins/.libraries/compat` |

This needs internet once and adds under a minute (on 4 cores: 18 s for the tables, 27 s for plugin classes). The result is reused. For a server without internet, copy the `cache` and `plugins/.libraries` folders from another server running the same Furnace build.

**Do not redistribute the generated classes or files.** They include Mojang code.

### Building from source

Requirements: JDK 21, Git, internet access (Maven Central). Tested on Linux, not on Windows.

```bash
git clone https://github.com/Furnace-MC/Furnace.git
cd Furnace
./gradlew :furnace-server:fatJar
```

1. The result is `furnace-server/build/libs/furnace-server.jar`.
2. Run `java -XX:MaxTenuringThreshold=1 -XX:MaxGCPauseMillis=50 -jar furnace-server.jar` in an empty folder, read and accept `eula.txt`, and run it again. The log should show `Extracted … vanilla data files` and `Done`. The two `-XX` options keep garbage collection pauses short.
3. With a Bukkit or Paper plugin in `plugins/bukkit-plugins/`, the log shows `Plugin compatibility classes are ready` once.

### Supporters

Those who support Furnace.

- **애베베호스팅** — [Website](https://furrr.kr/) · [Discord](https://discord.gg/Av6GzPMmkU)

### License

| Module | License |
|---|---|
| Server (`furnace-server`), `furnace-compat-paper`, test and tool modules | GPL-3.0-only |
| `furnace-api` | MIT |

A plugin that depends only on `furnace-api` may use any license. Data extracted from the vanilla Mojang server or client, and Mojang code and assets, are not covered by this repository's license and remain subject to Mojang's EULA.

### Disclaimer

Furnace is provided as is, without warranty. To the extent the law allows, its authors and contributors are not liable for data loss, server problems or other damage from using it. See [DISCLAIMER.md](DISCLAIMER.md).
