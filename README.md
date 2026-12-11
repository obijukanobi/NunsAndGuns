# NunsAndGuns

First game for code Academy - No convent is safe ever again

Group project developed in less than a week of off hours coding and with only with 3 weeks of Java
Quite proud of the result, but needs a serious refactoring and improvement

Designed to run on a 1920x1080 screen. Sorry about that... will be the first improvement! Promise!

### UNDER DEVELOPMENT ###

To do:
- Adapt to any screen (a must!);
- Animation Sprites (couldn't do it in a week, sorry);
- Boss mechanics and improved enemy behaviour;
- More weapons!!!!
- More buffs!

## v2027

Updated version that runs on current Java and adapts to any screen.

- Builds with Gradle and Java 21 (`build.xml`/Ant removed)
- The game still draws on a virtual 1920x1080 space, which is now scaled to any
  screen size, keeping the aspect ratio (black bars when the screen isn't 16:9)
- The `notSoSimpleGraphics` library is now included as source code
  (`src/org/academiadecodigo/notsosimplegraphics`), rewritten with the same API
- High scores are saved to `~/.nunsandguns/highscores.nun` (they could not be saved inside the jar)
- Sound no longer uses the deprecated `java.applet` API, and the game keeps running without a sound card

### Run

```bash
./gradlew run
```

### Build a runnable jar

```bash
./gradlew jar
java -jar build/libs/NunsAndGuns.jar
```

Controls: `W A S D` to move, mouse to aim, click or `Space` to shoot, `P` to pause.
