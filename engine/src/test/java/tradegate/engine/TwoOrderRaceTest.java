package tradegate.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.junit.jupiter.api.Test;

class TwoOrderRaceTest {

    @Test
    void onlyOneOfTwoOrdersIsApproved() throws Exception {
        // 1. Create the account (amounts are in cents)

        // 2. Create a pool with two threads, and a "start" latch

        // 3. Submit two tasks. Each waits on the latch, then places an order

        // 4. Open the latch

        // 5. Get both results and count the approvals

        // 6. Assert the count, then shut down the pool
    }
}