package com.example.nohotbarquickmove;

public final class QuickMoveState {
    // ThreadLocal: клиент и встроенный сервер работают в разных потоках
    public static final ThreadLocal<Boolean> ACTIVE = ThreadLocal.withInitial(() -> false);

    private QuickMoveState() {
    }

    public static final ThreadLocal<Boolean> CLICK = ThreadLocal.withInitial(() -> false);
}

