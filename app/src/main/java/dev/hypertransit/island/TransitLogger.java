package dev.hypertransit.island;

import android.content.Context;
import android.util.Log;

import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class TransitLogger {

    private static final Object LOCK = new Object();
    private static File logFile;

    private TransitLogger() {}

    public static void init(Context context) {
        synchronized (LOCK) {
            try {
                File directory = new File(
                        context.getFilesDir(),
                        "HyperTransitIsland"
                );

                if (!directory.exists() && !directory.mkdirs()) {
                    Log.e("HyperTransitIsland", "无法创建日志目录");
                    return;
                }

                logFile = new File(
                        directory,
                        "HyperTransitIsland.log"
                );

                write("INFO", "独立日志系统初始化成功");
                write("INFO", "日志路径：" + logFile.getAbsolutePath());

            } catch (Throwable error) {
                Log.e("HyperTransitIsland", "日志初始化失败", error);
            }
        }
    }

    public static void write(String level, String message) {
        synchronized (LOCK) {
            String time = new SimpleDateFormat(
                    "yyyy-MM-dd HH:mm:ss.SSS",
                    Locale.getDefault()
            ).format(new Date());

            String line = time + " [" + level + "] "
                    + message + "\n";

            try {
                if (logFile == null) {
                    Log.println(Log.WARN, "HyperTransitIsland",
                            "日志尚未初始化：" + line);
                    return;
                }

                if (logFile.exists()
                        && logFile.length() > 1024 * 1024) {
                    File oldFile = new File(
                            logFile.getParentFile(),
                            "HyperTransitIsland.log.old"
                    );
                    if (oldFile.exists()) oldFile.delete();
                    logFile.renameTo(oldFile);
                }

                try (FileWriter writer = new FileWriter(logFile, true)) {
                    writer.write(line);
                    writer.flush();
                }

            } catch (Throwable error) {
                Log.e("HyperTransitIsland", "写入日志失败", error);
            }
        }
    }
}
