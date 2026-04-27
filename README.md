# Affine Cipher String Utility

A small Java 17 string-manipulation library that implements three non-trivial
operations behind a clean interface, plus a JUnit 5 test suite that exercises
the documented boundary conditions.

The headline feature is an **Affine Cipher** over a 62-symbol alphabet
(`a-z`, `A-Z`, `0-9`), which generalises the more familiar 26-letter Caesar/affine
cipher. Non-alphanumeric characters pass through unchanged so that the cipher
preserves the visual structure of arbitrary text.

## What's interesting in this code

| Concern | Where it shows up |
|---|---|
| Defensive API design | `MyString.setString` rejects empty/all-symbol input up front; per-operation checks distinguish `IllegalArgumentException`, `NullPointerException`, and a custom `MyIndexOutOfBoundsException`. |
| Modular arithmetic | `MyString.encrypt` computes `E(x) = (a·x + b) mod 62` with a forward/inverse mapping between characters and `[0, 61]`. |
| Substring-bounded transforms | `convertDigitsToNamesInSubstring` rewrites only digits in a 1-indexed inclusive range, leaving the surrounding text untouched. |
| Test design | The test suite covers happy paths, edge cases (single character, digits-only, no-op ranges), and every documented exception path. |

## Layout

```
affine-cipher-string-utility/
├── build.gradle
├── settings.gradle
└── src/
    ├── main/java/com/maxwellv/strings/
    │   ├── MyStringInterface.java       # public contract & docs
    │   ├── MyString.java                # implementation
    │   └── MyIndexOutOfBoundsException.java
    └── test/java/com/maxwellv/strings/
        └── MyStringTest.java            # JUnit 5 suite
```

## Building & testing

Requires JDK 17+.

```bash
./gradlew test
```

Or, using a system Gradle:

```bash
gradle test
```

If you don't have Gradle, you can also compile by hand:

```bash
# compile
javac -d out $(find src/main/java -name '*.java')

# run a quick smoke test in jshell
jshell --class-path out
jshell> import com.maxwellv.strings.*;
jshell> var s = new MyString();
jshell> s.setString("Cat & 5 DogS");
jshell> s.encrypt(5, 3);
$X ==> "oBD & u tJAb"
```

## API at a glance

```java
MyStringInterface s = new MyString();
s.setString("My numbers are 11, 96, and thirteen");
s.countAlphabeticWords();       // → 5

s.setString("abc416d");
s.convertDigitsToNamesInSubstring(2, 7);
s.getString();                  // → "abcFourOneSixd"

s.setString("Cat & 5 DogS");
s.encrypt(5, 3);                // → "oBD & u tJAb"
```

### Affine cipher details

The 62-symbol alphabet is laid out as
`a, A, b, B, ..., z, Z, 0, 1, ..., 9` and indexed `0..61`.

- The first parameter `a` must be coprime to 62 (any odd value in `[0, 61]`
  except 31). This is the multiplicative key.
- The second parameter `b` must be in `[1, 61]` and is the additive key.

The implementation enforces both constraints with explicit
`IllegalArgumentException` messages.

## What this project demonstrates

- Designing a small, well-documented Java API and pairing it with JUnit 5
  tests that drive behaviour from the specification.
- Implementing classic cryptographic transforms cleanly (no off-by-one in the
  62-symbol mapping, deterministic round-trip on alphanumerics).
- Distinguishing argument-validation errors from boundary errors via
  separate exception types.
