package com.mintahn.client.hud;

import java.util.LinkedList;
import java.util.Queue;

public class CpsTracker {
    private static final Queue<Long> LEFT_CLICKS = new LinkedList<>();
    private static final Queue<Long> RIGHT_CLICKS = new LinkedList<>();

    public static void addLeftClick() { LEFT_CLICKS.add(System.currentTimeMillis()); }
    public static void addRightClick() { RIGHT_CLICKS.add(System.currentTimeMillis()); }

    public static int getLeftCps() { return cleanAndCount(LEFT_CLICKS); }
    public static int getRightCps() { return cleanAndCount(RIGHT_CLICKS); }

    private static int cleanAndCount(Queue<Long> queue) {
        long now = System.currentTimeMillis();
        while (!queue.isEmpty() && now - queue.peek() > 1000L) {
            queue.poll();
        }
        return queue.size();
    }
}
