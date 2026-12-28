package com.dsh.dakacheck;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/** 旷工检查的定时入口。 */
public class WardenReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.i("Daka", "warden tick");
        Scheduler.ensureWarden(context);   // 重排明天
        if (!Config.kaoqinOn(context)) return;
        // 调试：am broadcast -a com.dsh.dakacheck.WARDEN_TICK -n .../.WardenReceiver
        // （exported=false，普通 adb 进不来；这里不加调试开关）

        // 14:30 自动同步：月末最后一个周一允许响铃提醒处理考勤异常。
        // 其他日子、以及手动同步都不响铃。
        boolean lastMonday = Warden.isLastMonday();
        Warden.check(context, false, lastMonday);
        Log.i("Daka", "warden auto ring=" + lastMonday);
    }
}
