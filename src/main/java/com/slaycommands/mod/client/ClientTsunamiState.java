package com.slaycommands.mod.client;

public class ClientTsunamiState {
    public static int ticksRemaining = 0;

    public static void start(int ticks) {
        ticksRemaining = ticks;
    }

    public static void tick() {
        if (ticksRemaining > 0) {
            ticksRemaining--;
        }
    }
}
