package net.fortresswars.core.tasks;

import net.fortresswars.core.entities.Pauseable;
import net.fortresswars.core.kits.Refreshable;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public abstract class RepeatableTask implements Runnable, Pauseable<RepeatableTask>, Refreshable {

    private final PauseableTask task;

    private long period;
    private long counter;

    public static RepeatableTask createTask(Runnable runnable) {
        return new RepeatableTask() {
            @Override
            public void run() {
                runnable.run();
            }
        };
    }

    public RepeatableTask() {
        this.task = PauseableTask.createTask(this::runHandler);
    }

    private void runHandler() {
        if (counter <= 0) {
            counter = period;
            run();
        } else {
            counter--;
        }
    }

    public @NotNull RepeatableTask runTaskTimer(@NotNull Plugin plugin, long delay, long period) throws IllegalArgumentException, IllegalStateException {
        if (this.isCancelled()) {
            throw new IllegalStateException("Cannot run a cancelled task.");
        }
        this.period = period;
        task.runTaskTimer(plugin, delay, 1);
        return this;
    }

    public @NotNull RepeatableTask runTaskTimerAsynchronously(@NotNull Plugin plugin, long delay, long period) throws IllegalArgumentException, IllegalStateException {
        if (this.isCancelled()) {
            throw new IllegalStateException("Cannot run a cancelled task.");
        }
        this.period = period;
        task.runTaskTimerAsynchronously(plugin, delay, 1);
        return this;
    }

    public boolean isCancelled() {
        return task.isCancelled();
    }

    public void cancel() {
        task.cancel();
    }

    @Override
    public RepeatableTask pause() {
        this.task.pause();
        return this;
    }

    @Override
    public RepeatableTask unpause() {
        this.task.unpause();
        return this;
    }

    @Override
    public boolean isPaused() {
        return this.task.isPaused();
    }

    @Override
    public void refresh() {
        this.counter = 0;
    }

    @Override
    public void refresh(int ticks) {
        this.counter -= ticks;
    }

    @Override
    public void refresh(double percentage) {
        this.counter -= (long) (this.period * percentage);
    }
}
