# codeit-examples

Runnable code for the **codeit** programming Shorts on YouTube and Instagram.

Every claim made in a video has a JUnit test here, so you don't have to take our word for it: run it yourself.

## Run

Requires **Java 17+**. Gradle is included.

```bash
git clone https://github.com/nautiyalsandeep/codeit-examples.git
cd codeit-examples
./gradlew test            # Windows: gradlew.bat test
```

Run the tests for one video:

```bash
./gradlew test --tests "com.codeit.shorts.tests.ConcurrentSkipListMapTest"
```

Each test's name quotes the line from the video it proves.

## Videos

| # | Topic | Tests |
|---|---|---|
| 001 | Java has no `ConcurrentTreeMap`. Use `ConcurrentSkipListMap` instead | [ConcurrentSkipListMapTest](src/test/java/com/codeit/shorts/tests/ConcurrentSkipListMapTest.java) |
