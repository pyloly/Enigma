<img width="963" height="435" alt="Снимок экрана 2026-12-14 121601" src="https://github.com/user-attachments/assets/b7dccac1-00b3-4645-81c3-cece33071f32" />
<img width="963" height="435" alt="Снимок экрана 2026-12-14 121601" src="https://github.com/user-attachments/assets/1f2db4e9-2a5f-42c5-8fee-daa70c48e330" />
# Enigma Cipher Prototype (Java)

A console-based Java project that demonstrates text encryption and decryption using a **key-generated substitution alphabet**. The program also stores rotor-like settings with the encrypted message and uses those settings to search for a matching key during decryption.

> **Project note:** This is an educational cipher prototype inspired by the idea of Enigma. It is **not** a historically accurate simulation of the Enigma machine and should not be used to protect sensitive information.

## Presentation

[Open the project presentation](PASTE_PRESENTATION_LINK_HERE)

## Video Demonstration

[Watch the project demonstration](PASTE_VIDEO_LINK_HERE)

## 1. Project Overview

The application lets a user choose between two operations:

- **HIDE**: enter a message, generate a key, create a shuffled alphabet, encrypt the message, and print the encrypted data together with settings.
- **DECODE**: enter the encrypted data, read the stored settings, search for a matching key, recreate the same shuffled alphabet, and decrypt the message.

The main workflow is controlled by `EnigmaCode.java`. The other classes separate key generation, substitution, encoding/decoding of numeric positions, and key search.

### Supported characters

The substitution alphabet in `EnigmaProtatip.java` contains:

- English uppercase letters `A-Z`
- The symbols `!@#$%^&*+-/?`
- A space character

During encryption, input is converted to uppercase. Characters that are not in the supported alphabet are copied unchanged.

## 2. Design and Architecture

The source code is divided into the following classes:

| File | Responsibility |
|---|---|
| `EnigmaCode.java` | Runs the console interaction and coordinates the HIDE and DECODE operations. |
| `EnigmaProtatip.java` | Defines the supported alphabet, creates a shuffled substitution alphabet, and encrypts/decrypts text. |
| `EnigmaKey.java` | Generates a time-derived key and creates rotor, position, and reflector settings from a key. |
| `EnigmaMain.java` | Converts the three numeric positions to a string and parses them back into an integer array. |
| `EnigmaDecode.java` | Searches keys from `0` to `999999` for settings matching those stored in the encrypted data. |
| `Poligon.java` | Contains a small standalone substring experiment; it is not part of the main encryption/decryption workflow. |

### High-level workflow

**HIDE**

1. The user enters a message.
2. `EnigmaKey.eKey()` generates a key based on the current date and time.
3. `EnigmaProtatip.generateCipher(key)` creates a repeatable shuffled alphabet using `Random(key)`.
4. `EnigmaProtatip.encrypt(text, cipher)` replaces supported characters with their corresponding shuffled characters.
5. The program combines the encoded positions, encrypted message, three rotor digits, and reflector into one output string.

**DECODE**

1. The user enters the encrypted output.
2. `EnigmaCode` extracts the stored positions, rotor digits, reflector, and encrypted message.
3. `EnigmaMain.decode()` converts the position string back into an integer array.
4. `EnigmaDecode.findKey()` searches for a key that generates the same settings.
5. The program recreates the substitution alphabet and calls `EnigmaProtatip.decrypt()`.

### Encrypted data format

The output is assembled in this order:

```text
[8-character positions][encrypted message][3 rotor digits][1 reflector letter]
```

The position section uses two digits per number, separated by the letter `o`. For example:

```text
22o09o25
```

represents the integer array:

```text
[22, 9, 25]
```

The encrypted message itself is placed between the position section and the final four settings characters.

## 3. Algorithms and Data Structures

| Algorithm / structure | How it is used |
|---|---|
| `ArrayList<Character>` | Temporarily stores the characters of the supported alphabet so they can be shuffled. |
| `Collections.shuffle(list, new Random(key))` | Shuffles the alphabet deterministically. The same seed recreates the same shuffled order. |
| `Random` | Produces repeatable pseudo-random values from a key. |
| `String.indexOf()` | Finds a character's index in the original or shuffled alphabet. |
| `int[]` | Stores the three rotor values and three numeric positions. |
| `Arrays.equals()` | Compares generated settings with the settings read from the encrypted message. |
| `for` loops | Process characters, build settings, and iterate through candidate keys. |
| Brute-force search | `findKey()` checks candidate keys from `0` up to (but not including) `1000000`. |

### Main methods

| Method | Purpose |
|---|---|
| `eKey()` | Creates a key using the current date and time. |
| `rotarKey(long key)` | Derives three rotor values, three positions, and a reflector from the key. |
| `generateCipher(long key)` | Builds a shuffled version of the supported alphabet. |
| `encrypt(String text, String cipher)` | Converts plaintext into ciphertext using the shuffled alphabet. |
| `decrypt(String text, String cipher)` | Converts ciphertext back into plaintext. |
| `encode(int[] numbers)` | Converts numeric positions into a formatted string. |
| `decode(String code)` | Parses the formatted position string into an integer array. |
| `findKey(int[] rotors, int[] positions, String reflector)` | Searches for a key that produces matching settings. |

## 4. Challenges

Some of the main implementation challenges are:

- **Keeping encryption reversible:** encryption and decryption must use the same alphabet mapping in opposite directions.
- **Recreating the same shuffled alphabet:** the key is used as the seed for `Random`, so the same key produces the same shuffled alphabet.
- **Storing settings with the message:** the output string combines positions, ciphertext, rotor values, and reflector information. The decoder must extract each part correctly.
- **Recovering the key:** the decryption workflow searches candidate keys and compares the settings generated by each candidate.
- **Handling unsupported characters:** characters outside the defined alphabet are copied unchanged rather than looked up in the substitution alphabet.

## 5. Possible Improvements

The current implementation can be improved in several ways:

1. Validate the encrypted input before calling `substring()` or parsing numbers, so malformed or too-short input does not cause runtime errors.
2. Add a clear exit option and update the main menu loop so the user can start another operation or quit.
3. Add automated tests for encryption/decryption, supported and unsupported characters, and invalid input.
4. Use `StringBuilder` instead of repeated string concatenation when building results.
5. Separate parsing and validation of the encrypted message into dedicated methods.
6. Improve key management. A time-derived seed and a small brute-force search are not secure cryptographic key-management methods.
7. If a historically accurate Enigma simulation is the goal, implement actual rotor wiring, rotor stepping, and reflector behavior.

## 6. Screenshots

Add screenshots of the **actual running program** to the repository, then update the image paths below.

### Main menu

![Main menu](<img width="963" height="435" alt="Снимок экрана 2026-12-14 121601" src="https://github.com/user-attachments/assets/5009a77a-23ca-4638-959c-782c10361542" />
)

### Encryption example

![Encryption example](<img width="932" height="344" alt="Снимок экрана 2026-12-14 121617" src="https://github.com/user-attachments/assets/aec2d001-9de0-4de5-981b-1b3ac245bcfd" />
)

### Decryption example

![Decryption example](![Uploading Снимок экрана 2026-12-14 121638.png…]()
)

> Create a `screenshots/` folder in the repository and place the corresponding PNG files there. These image paths are placeholders until you add your screenshots.

## 7. How to Run

### Requirements

- Java Development Kit (JDK) installed
- A terminal or Java IDE

### Compile

From the project root directory:

```bash
javac src/*.java
```

### Run

```bash
java -cp src EnigmaCode
```

If your IDE is used, open the `src` folder as the source folder and run `EnigmaCode.java`.

## 8. Testing

The supplied project archive contains Java source files only. It does **not** include a separate automated test suite or input/output test files.

For the final submission, add at least 10 test cases in separate input and expected-output files. Include normal cases and edge cases such as:

- A message containing uppercase letters
- A message containing lowercase letters
- A message containing spaces
- A message containing supported symbols
- A message containing characters outside the supported alphabet
- A one-character message
- A message containing only spaces
- A longer message
- An empty message (if empty input is intended to be supported)
- Invalid or incomplete encrypted input

Record the actual program output for each test. Do not mark a test as passed until you have run it and checked the result.

## 9. Project Structure

```text
EnigmaProject-java/
└── src/
    ├── EnigmaCode.java
    ├── EnigmaDecode.java
    ├── EnigmaKey.java
    ├── EnigmaMain.java
    ├── EnigmaProtatip.java
    └── Poligon.java
```

---

**Educational purpose:** This project demonstrates modular Java programming, deterministic pseudo-random generation, substitution-based text transformation, string processing, arrays, collections, and a simple brute-force search.
