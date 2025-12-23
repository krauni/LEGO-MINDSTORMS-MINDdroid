# LEGO MINDSTORMS MINDdroid - Agent Development Guide

## Build Commands
- **Build project**: `./gradlew build`
- **Debug build**: `./gradlew assembleDebug`
- **Release build**: `./gradlew assembleRelease`
- **Install debug**: `./gradlew installDebug`
- **Clean build**: `./gradlew clean`
- **Lint check**: `./gradlew lint` (lint rules disable MissingTranslation)

## Testing
No test framework is currently configured. Tests should be added using Android's standard testing setup with JUnit.

## Code Style Guidelines

### Import Organization
Follow the defined import layout order (from Project.xml):
1. android imports
2. com imports  
3. junit imports
4. net imports
5. org imports
6. java imports
7. javax imports
8. third-party imports
9. static imports

### Language Conventions
- **Kotlin**: Use official Kotlin style guide (KOTLIN_OFFICIAL)
- **Java**: Follow Android conventions, 150-character line limit
- **XML**: 4-space continuation indent, attributes ordered by name
- **File headers**: Include GPL v3 copyright notice for all source files

### Naming Patterns
- Classes: PascalCase (e.g., `BTCommunicator`, `MINDdroid`)
- Methods: camelCase (e.g., `updateMotorControl`, `actionButtonPressed`)
- Constants: UPPER_SNAKE_CASE (e.g., `MENU_TOGGLE_CONNECT`, `UPDATE_TIME`)
- Variables: camelCase, descriptive names
- Resource IDs: snake_case with prefixes (ic_ for icons, etc.)

### Architecture
- Android app structure with ViewBinding enabled
- Bluetooth communication via LCP protocol
- Support for multiple robot types (Tribot, Robogator, leJOS)
- Handler-based message passing between UI and BT threads

### Error Handling
- Use try-catch for IOException in BT operations
- Show Toast messages for user feedback
- Handle Bluetooth permissions at runtime
- Graceful degradation when sensors fail

### Key Files
- Main activity: `MindDroid/src/main/java/com/lego/minddroid/MINDdroid.kt`
- BT communication: `BTCommunicator.java`
- Build config: `MindDroid/build.gradle`
- Splash menu: `SplashMenu.kt`