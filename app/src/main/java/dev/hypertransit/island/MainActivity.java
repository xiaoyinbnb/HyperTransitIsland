package dev.hypertransit.island;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable rounded(int color, int radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radiusDp));
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dp(18), dp(16), dp(18), dp(16));
        c.setBackground(rounded(Color.WHITE, 22));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.bottomMargin = dp(12);
        c.setLayoutParams(lp);
        return c;
    }

    private void addLine(LinearLayout parent, String title, String detail) {
        parent.addView(text(title, 16, Color.rgb(25, 30, 40), true));
        TextView sub = text(detail, 13, Color.rgb(105, 112, 125), false);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(5);
        parent.addView(sub, p);
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(245, 247, 251));
        getWindow().setNavigationBarColor(Color.rgb(245, 247, 251));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
                | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(18), dp(22), dp(18), dp(18));
        page.setBackgroundColor(Color.rgb(245, 247, 251));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(page);

        page.addView(text("HyperTransitIsland", 27, Color.rgb(20, 27, 42), true));
        TextView version = text("公交导航超级岛 · 0.2.0-dev", 14, Color.rgb(90, 105, 130), false);
        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(-1, -2);
        vp.topMargin = dp(6);
        vp.bottomMargin = dp(18);
        page.addView(version, vp);

        LinearLayout hero = card();
        hero.setBackground(rounded(Color.rgb(225, 239, 255), 24));
        addLine(hero, "为公交出行打造的流体云", "目标设备：K100PM · HyperOS 4 · Android 17");
        page.addView(hero);

        LinearLayout status = card();
        addLine(status, "模块状态", "已包含 LSPosed 入口；需在 LSPosed 中启用并仅勾选高德地图。");
        page.addView(status);

        LinearLayout data = card();
        addLine(data, "实时站点数据", "尚未接入高德当前版本的公交导航内部数据。此版本不会伪造当前站、下一站或倒计时。");
        page.addView(data);

        LinearLayout next = card();
        addLine(next, "下一步实机适配", "开启模块后启动高德并进入一次公交导航。通过 LSPosed 日志 / logcat 收集脱敏的 Activity 类名，再据此开发版本适配器。");
        page.addView(next);

        LinearLayout note = card();
        addLine(note, "兼容性说明", "工程使用 compileSdk 36、targetSdk 35 和 Xposed API 82。Android 17 / HyperOS 4 的最终兼容性仍需目标机验证。");
        page.addView(note);

        setContentView(scroll);
    }
}
