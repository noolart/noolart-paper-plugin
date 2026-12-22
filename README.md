# Noolart Paper Plugin

An archived Minecraft Paper 1.16.5 experiment combining geology-themed gameplay, procedural structures, world-editing tools, and a basic in-game economy.

This is the original legacy project, separate from later Paper plugin projects. It remains a source-code reference; it is not a production-ready server release.

## What is in the source

| Area | Implementation |
| --- | --- |
| Geology | Material properties, cross-sections, electrical prospecting, and map visualizations |
| Generation | Perlin/random terrain, CSV model placement, image-derived maps and models |
| Economy | Balance files, item shop, experience shop and custom recipes |
| Server tools | Region copy/paste, script invocation, map/image utilities |

The [plugin descriptor](NoolartPaper/src/main/resources/plugin.yml) is the authoritative list of available commands. The historical video and text creation implementations were not included in the repository; their stale command registrations have been removed rather than replaced with hypothetical features.

## Build

- JDK 8+ that supports the legacy Java 8 bytecode target.
- Maven 3.x.
- Paper API 1.16.5 snapshot and the dependencies declared in the [POM](NoolartPaper/pom.xml).

```bash
git clone https://github.com/noolart/noolart-paper-plugin.git
cd noolart-paper-plugin
mvn -f NoolartPaper/pom.xml clean package
```

If built successfully, the artifact is `NoolartPaper/target/NoolartPaperPlugin-1.0-SNAPSHOT.jar`. The project has not been migrated to current Paper APIs. Historical snapshot availability can affect reproducibility.

## Runtime data

The original plugin expects server-local assets which are not part of this source repository, including:

- `materials.yml`, `shop.csv`, and `expShop/expShop*.csv`;
- `mccsv/`, `imgs/`, `res/`, and player-data templates;
- project-specific Python scripts such as `seism.py`, `electrical.py`, `image_paste.py`, `graphic.py`, `materials.py`, and `img.py`.

Do not deploy the plugin to a live server without recreating and validating these assets. Python scripts run with the server process's operating-system permissions, so use only trusted scripts; some historical integrations are synchronous and may block the server.

Privileged commands now require `noolartpaper.admin` (operator default). General shop, experience shop and balance commands remain accessible as before. Rules defined in event listeners still require a separate gameplay and security review on a staging server.

## Verification

A standalone Java 8-compatible script-path regression check is available without a Minecraft server:

```bash
mvn -f NoolartPaper/pom.xml test-compile
java -cp "NoolartPaper/target/classes:NoolartPaper/target/test-classes" com.noolart.noolartpaperplugin.util.ScriptPathSmokeChecks
```

Use `;` instead of `:` as the classpath separator on Windows. The Maven build and standalone regression check were verified using JDK 21 with the declared Java 8 bytecode target and the legacy Paper API. Runtime behavior has not been verified on a Paper server.

See [CHANGELOG.md](CHANGELOG.md) for the maintenance changes. Original repository author metadata is retained. No license file was supplied.
