package com.example.bptracker.export;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a8\u0006\u000f"}, d2 = {"Lcom/example/bptracker/export/CsvExporter;", "", "()V", "escapeCsv", "", "value", "export", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "readings", "", "Lcom/example/bptracker/data/BpReading;", "app_debug"})
public final class CsvExporter {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.bptracker.export.CsvExporter INSTANCE = null;
    
    private CsvExporter() {
        super();
    }
    
    public final void export(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.bptracker.data.BpReading> readings) {
    }
    
    private final java.lang.String escapeCsv(java.lang.String value) {
        return null;
    }
}