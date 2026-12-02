package petstore.utils;

import io.restassured.response.Response;

import java.util.function.Predicate;
import java.util.function.Supplier;

/*
 Replaces the fixed Thread.sleep() calls.
 The public Petstore server is eventually consistent, so we retry the call
 (only when it fails or the condition is not met yet) instead of always waiting.
*/
public class RetryUtils {

    private static final int ATTEMPTS = 5;
    private static final long WAIT_MILLIS = 1000;

    public static Response retry(Supplier<Response> Call)
    {
        return retry(Call, response -> true);
    }

    public static Response retry(Supplier<Response> Call, Predicate<Response> Condition)
    {
        Response lastResponse = null;
        AssertionError lastError = null;

        for (int i = 0; i < ATTEMPTS; i++) {
            try {
                lastResponse = Call.get();
                lastError = null;
                if (Condition.test(lastResponse)) {
                    return lastResponse;
                }
            } catch (AssertionError e) {
                lastError = e;
            }
            if (i < ATTEMPTS - 1) {
                try {
                    Thread.sleep(WAIT_MILLIS);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        if (lastError != null) {
            throw lastError;
        }
        return lastResponse; // condition never met: the caller's assertions will report the mismatch
    }
}
