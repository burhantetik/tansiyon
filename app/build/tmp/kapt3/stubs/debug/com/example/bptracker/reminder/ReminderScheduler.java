package com.example.bptracker.reminder;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/example/bptracker/reminder/ReminderScheduler;", "", "()V", "KEY_ENABLED", "", "KEY_HOUR", "KEY_MINUTE", "PREFS", "REQUEST_CODE", "", "armAlarm", "", "context", "Landroid/content/Context;", "hour", "minute", "cancel", "getHour", "getMinute", "isEnabled", "", "pendingIntent", "Landroid/app/PendingIntent;", "prefs", "Landroid/content/SharedPreferences;", "rescheduleNextDay", "schedule", "app_debug"})
public final class ReminderScheduler {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS = "bp_reminder_prefs";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ENABLED = "enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_HOUR = "hour";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_MINUTE = "minute";
    private static final int REQUEST_CODE = 1001;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.bptracker.reminder.ReminderScheduler INSTANCE = null;
    
    private ReminderScheduler() {
        super();
    }
    
    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return null;
    }
    
    public final boolean isEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final int getHour(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0;
    }
    
    public final int getMinute(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0;
    }
    
    public final void schedule(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int hour, int minute) {
    }
    
    public final void cancel(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void armAlarm(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int hour, int minute) {
    }
    
    public final void rescheduleNextDay(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    private final android.app.PendingIntent pendingIntent(android.content.Context context) {
        return null;
    }
}