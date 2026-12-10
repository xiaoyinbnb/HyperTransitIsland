package dev.hypertransit.island;

import android.app.Activity;
import android.util.Log;

import java.util.Set;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class TransitEntry implements IXposedHookLoadPackage {

    private static final String TAG = "HyperTransitIsland";
    private static final String TARGET_PACKAGE = "com.autonavi.minimap";

    @Override
    public void handleLoadPackage(
            final XC_LoadPackage.LoadPackageParam lpparam) {

        if (!TARGET_PACKAGE.equals(lpparam.packageName)) {
            return;
        }

        String message = "MODULE ENTRY SUCCESS"
                + " package=" + lpparam.packageName
                + " process=" + lpparam.processName;

        Log.i(TAG, message);
        XposedBridge.log(TAG + ": " + message);

        try {
            Set<XC_MethodHook.Unhook> hooks =
                    XposedBridge.hookAllMethods(
                            Activity.class,
                            "onResume",
                            new XC_MethodHook() {

                                @Override
                                protected void afterHookedMethod(
                                        MethodHookParam param) {

                                    try {
                                        Activity activity =
                                                (Activity) param.thisObject;

                                        String activityName =
                                                activity.getClass().getName();

                                        String logMessage =
                                                "ACTIVITY RESUMED: " + activityName;

                                        Log.i(TAG, logMessage);
                                        XposedBridge.log(TAG + ": " + logMessage);

                                    } catch (Throwable error) {
                                        XposedBridge.log(TAG
                                                + ": activity log error: "
                                                + Log.getStackTraceString(error));
                                    }
                                }
                            });

            String success = "ACTIVITY HOOK REGISTERED methods="
                    + hooks.size();

            Log.i(TAG, success);
            XposedBridge.log(TAG + ": " + success);

        } catch (Throwable error) {

            String failure = "ACTIVITY HOOK FAILED: "
                    + Log.getStackTraceString(error);

            Log.e(TAG, failure);
            XposedBridge.log(TAG + ": " + failure);
        }
    }
}
