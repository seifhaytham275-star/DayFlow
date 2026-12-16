package com.dayflow.life;
import android.content.BroadcastReceiver;import android.content.Context;import android.content.Intent;
public class FocusEndReceiver extends BroadcastReceiver { @Override public void onReceive(Context c,Intent i){c.getSharedPreferences("dayflow",0).edit().putBoolean("focus_active",false).putLong("focus_until",0).apply();} }