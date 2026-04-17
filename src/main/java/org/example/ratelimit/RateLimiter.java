package org.example.ratelimit;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class RateLimiter {
    private final int maxRequests;
    private final long windowSizeInMillis;
    private final ConcurrentHashMap<String, RequestCounter> requestCounts = new ConcurrentHashMap<>();

    public RateLimiter(int maxRequests, long windowSizeInMillis) {
        this.maxRequests = maxRequests;
        this.windowSizeInMillis = windowSizeInMillis;
    }

    public boolean isAllowed(String key) {
        long currentTime = System.currentTimeMillis();
        requestCounts.putIfAbsent(key, new RequestCounter(0, currentTime));
        RequestCounter counter = requestCounts.get(key);

        synchronized (counter) {
            if (currentTime - counter.timestamp > windowSizeInMillis) {
                // Reset counter
                counter.count = 1;
                counter.timestamp = currentTime;
                return true;
            } else {
                if (counter.count < maxRequests) {
                    counter.count++;
                    return true;
                } else {
                    return false;
                }
            }
        }
    }

    private static class RequestCounter {
        int count;
        long timestamp;

        RequestCounter(int count, long timestamp) {
            this.count = count;
            this.timestamp = timestamp;
        }
    }
}