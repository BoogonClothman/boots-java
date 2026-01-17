package com.boogon.boots.core;

import java.util.UUID;

/**
 * Message class for communication within the framework.
 * This is the fundamental carrier for all inter-component communication,
 * using generics to hold payloads of any type.
 *
 * @param <T> the type of the payload
 */
public class Message<T> {
    private final String mid;
    private final String source;
    private final long timestamp;
    private final T payload;

    /**
     * Private constructor to enforce the use of factory method.
     *
     * @param mid unique message identifier
     * @param source identifier of the component that originated the message
     * @param timestamp message creation timestamp (Unix time)
     * @param payload the actual payload data
     */
    private Message(String mid, String source, long timestamp, T payload) {
        this.mid = mid;
        this.source = source;
        this.timestamp = timestamp;
        this.payload = payload;
    }

    /**
     * Create a new message instance.
     * This is the recommended factory method. It automatically generates a message id and timestamp.
     *
     * @param <T> the type of the payload
     * @param source identifier of the component sending this message
     * @param payload the actual data to be transmitted
     * @return an instance of Message object with auto-generated `mid` and `timestamp`
     *
     * @throws NullPointerException if source or payload is null
     * Examples:
     * <pre>{@code
     * Message<Map<String, Object>> msg = Message.newInstance(
     *     "audio_processor",
     *     Map.of("format", "wav", "data", new byte[]{...})
     * );
     * assert msg instanceof Message;
     * assert msg.getSource().equals("audio_processor");
     * }</pre>
     */
    public static <T> Message<T> create(String source, T payload) {
        if (source == null) {
            throw new NullPointerException("Argument 'source' cannot be null.");
        }
        if (payload == null) {
            throw new NullPointerException("Argument 'payload' cannot be null.");
        }

        return new Message<>(
                generateId(),
                source,
                generateTimestamp(),
                payload
        );
    }

    private static String generateId() {
        return UUID.randomUUID().toString();
    }

    private static long generateTimestamp() {
        return System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "Message(" +
                "mid='" + mid + "'" +
                ", source='" + source + "'" +
                ", timestamp=" + timestamp +
                ", payload=" + payload +
                "}";
    }
}