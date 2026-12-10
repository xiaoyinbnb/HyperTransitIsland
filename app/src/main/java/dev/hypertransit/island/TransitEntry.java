package dev.hypertransit.island;

import android.app.Activity;
import android.util.Log;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * LSPosed entry point.
 *
 * This first adapter intentionally observes process/activity lifecycle only.
 * AMap's internal transit-navigation model is version-specific; do not guess
 * private class names or fields and do not fabricate live station values.
 */
public final class TransitEntry implements IXposedHookLoadPackage {
    private static final String TAG = "HyperTransitIsland";
    private static final String TARGET_PACKAGE = "com.autonavi.minimap";

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) {
        if (!TARGET_PACKAGE.equals(lpparam.packageName)) return;

        XposedBridge.log(TAG + ": attached to " + lpparam.packageName
                + " process=" + lpparam.processName);

        try {
            XposedBridge.hookAllMethods(Activity.class, "onResume", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    Activity activity = (Activity) param.thisObject;
                    String name = activity.getClass().getName();
                    Log.i(TAG, "AMap activity resumed: " + name);
                    XposedBridge.log(TAG + ": activity=" + name);
                }
            });
        } catch (Throwable error) {
            XposedBridge.log(TAG + ": lifecycle hook failed: " + Log.getStackTraceString(error));
        }
    }
}
