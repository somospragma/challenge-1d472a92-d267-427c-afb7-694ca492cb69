package com.pragma.domain;

import java.util.UUID;

public class Request {
    private UUID id;
    private String idempotencyKey;
    private String channel;
    private String payload;

    public Request(UUID id, String idempotencyKey, String channel, String payload) {
        this.id = id;
        this.idempotencyKey = idempotencyKey;
        this.channel = channel;
        this.payload = payload;
    }

    public UUID getId() {
        return id;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public String getChannel() {
        return channel;
    }

    public String getPayload() {
        return payload;
    }
}