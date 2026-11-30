# 🗺️ Journey To The Farlands

![GitHub License](https://img.shields.io/github/license/Ayydxn/JourneyToTheFarlands)
![GitHub Issues](https://img.shields.io/github/issues/Ayydxn/JourneyToTheFarlands)
![GitHub Pull Requests](https://img.shields.io/github/issues-pr/Ayydxn/JourneyToTheFarlands)

Journey To The Farlands is a Minecraft that reintroduces the Farlands into the game, while also adding some extra content on top of it like new advancements and things to discover deep within the Farlands.

---

## 🔽 Installation

> **NOTE:** The mod is still under development and no stable builds have been released yet. Check back later!

---

## 🐛 Reporting Issues

If you encounter bugs or crashes, please report them using the [issue tracker](https://github.com/Ayydxn/JourneyToTheFarlands/issues).

Before opening a new issue:
* Use the search bar to check if your issue has already been reported.
* Ensure you include your mod loader, Minecraft version, operating system, and relevant log files (`latest.log` or crash reports).

Duplicate issues or those missing the required diagnostic logs may be closed.

---

## 🛠 Building From Sources

Journey To The Farlands uses a standard Gradle multi-project setup via Architectury. You can build artifacts for all supported mod loaders by executing the default Gradle `build` task:

```bash
./gradlew build
```

Once the build completes, the compiled `.jar` files will be located in the following folders:

* **Specific Loader / Common JARs:** Inside the `build/libs` folder of that module's directory (For example, `fabric/build/libs` or `common/build/libs`).
* **Universal Multi-Loader JAR:** Inside the root `build/forgix` directory. (If absent, run the `mergeJars` task from Forgix)

---

## 📜 License

Journey To The Farlands is licensed under the free and open-source license, GNU LGPLv3. For more information, please read the [license](https://choosealicense.com/licenses/lgpl-3.0/).