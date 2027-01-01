package net.fortresswars.core.tasks;

import net.fortresswars.core.entities.Pauseable;
import net.fortresswars.core.kits.Refreshable;
import org.bukkit.plugin.java.JavaPlugin;

public class RefreshableTask implements Refreshable, Pauseable<Void> {

    private PauseableTask cooldownTask;
    private final Runnable callback;
    private final int delay;
    private final int duration;
    private int remainingDuration;
    private boolean isExpired;

    /**
     * Creates a refreshable task with a delay and duration that it should run for
     * @param delay delay for the task
     * @param duration how long the task should run for
     * @param callback callback when the task completes
     * @return new RefreshableTask
     */
    public static RefreshableTask create(int delay, int duration, Runnable callback) {
        return new RefreshableTask(delay, duration, callback);
    }

    private RefreshableTask(int delay, int duration, Runnable callback) {
        this.remainingDuration = duration;
        this.duration = duration;
        this.delay = Math.max(0, delay);
        this.callback = callback;
    }

    public boolean start(JavaPlugin plugin) {
        if (cooldownTask != null) return false;
        if (isExpired()) return false;
        cooldownTask = PauseableTask.createTask(() -> {
            this.remainingDuration -= 1;
            if (this.remainingDuration > 0) return;
            cancel();
            callback.run();
        }).runTaskTimer(plugin, delay, 1);
        return true;
    }

    public boolean cancel() {
        if (isExpired()) return false;
        if (cooldownTask != null) {
            cooldownTask.cancel();
            cooldownTask = null;
        }
        isExpired = true;
        return true;
    }

    public boolean isExpired() {
        return isExpired;
    }

    @Override
    public void refresh() {
        if (isExpired()) return;
        remainingDuration = 0;
    }

    @Override
    public void refresh(int ticks) {
        if (isExpired()) return;
        if (ticks <= 0) return;
        remainingDuration = Math.max(remainingDuration - ticks, 0);
    }

    @Override
    public void refresh(double percentage) {
        if (isExpired()) return;
        final int ticks = (int) (duration * percentage / 100.0);
        this.refresh(ticks); // Can call this.refresh() because there is no super.refresh()
    }

    @Override
    public Void pause() {
        if (cooldownTask != null) {
            cooldownTask.pause();
        }
        return null;
    }

    @Override
    public Void unpause() {
        if (cooldownTask != null) {
            cooldownTask.unpause();
        }
        return null;
    }

    @Override
    public boolean isPaused() {
        return cooldownTask != null && cooldownTask.isPaused();
    }
}
