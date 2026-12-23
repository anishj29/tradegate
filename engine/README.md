# engine

The risk engine: accounts, orders, limits, risk rules and per-account locking.

Plain Java 21 with no framework code, so its concurrency can be tested alone.

Run the tests from the repository root:

    ./gradlew :engine:test
