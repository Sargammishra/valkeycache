package org.example;

import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;

public class Main {
    public static void main(String[] args) {

        String redisUrl = "redis://localhost:6379";

        if (System.getenv("REDIS_URL") != null) {
            redisUrl = System.getenv("REDIS_URL");
        }

        System.out.println("Redis URL "+redisUrl);

        RedisClient client = RedisClient.create(redisUrl);

        try (StatefulRedisConnection<String, String> connection = client.connect()) {
            RedisCommands<String, String> commands = connection.sync();
            commands.set("test-key", "Hello from Valkey!");

            String value = commands.get("test-key");
            System.out.println("Value from Valkey: " + value);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            client.shutdown();
        }
    }
}