package com.dayflow.life;
import android.content.BroadcastReceiver;import android.content.Context;import android.content.Intent;import android.app.AlarmManager;import android.app.PendingIntent;
public class PrayerAlarmReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c,Intent i){
  long until=System.currentTimeMillis()+600000L;
  c.getSharedPreferences("dayflow",0).edit().putBoolean("focus_active",true).putLong("focus_until",until).apply();
  Intent end=new Intent(c,FocusEndReceiver.class);
  PendingIntent pi=PendingIntent.getBroadcast(c,712,end,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
  try{am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,until,pi);}catch(SecurityException ex){am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,until,pi);}
 }
}