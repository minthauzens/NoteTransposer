# Note Transposer

This project reads a JSON file containing a sequence of musical notes, transposes them by a given number of semitones, and writes the result to an output file.

## Features
- Reads notes in the form `[[octave, noteNumber], ...]` from a JSON file.
- Transposes notes by a specified number of semitones.
- Validates that all notes remain within the keyboard range (-27 to 60).
- If any note falls outside the allowed range, an error is thrown and no output file is created.

#### Octave/NoteNumber to Semitone Conversion

Internally, notes are represented as a single integer called frequency, which counts semitones from a reference point.

The formula to convert an <octave, noteNumber> pair to semitones is:
```
frequency = octave * 12 + (noteNumber - 1)
```
- octave is an integer that can be negative or positive.
- noteNumber is 1-based (i.e., noteNumber = 1 is the first note in the octave).

##### Example Calculations
```
Minimum allowed value: (-3, 10)
frequency = (-3 * 12) + (10 - 1)
frequency = -36 + 9
frequency = -27

Maximum allowed value: (5, 1)
frequency = (5 * 12) + (1 - 1)
frequency = 60 + 0
frequency = 60
```
##### Range

This explains the validation in code:
frequency __must be between -27 and 60__ (inclusive)

Any value outside this range means the note is outside the playable keyboard range, and the program will throw an error instead of creating an output file.

## Requirements
- Java 21+
- Gradle

## Build
```bash
./gradlew build
```
## Run
```bash
java -jar ./release/task.jar <inputFile> <semitoneInterval> <outputFile>
```
or (after freshly building a new jar file)

```bash
java -jar ./build/libs/app-1.0-SNAPSHOT.jar <inputFile> <semitoneInterval> <outputFile>
```

### Example
```bash
java -jar ./build/libs/app-1.0-SNAPSHOT.jar ./src/main/resources/input-valid.json -3 ./src/main/resources/output.json
```

## Test
```bash
./gradlew test
```

