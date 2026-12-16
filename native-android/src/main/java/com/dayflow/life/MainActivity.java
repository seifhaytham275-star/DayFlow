package com.dayflow.life;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;
public class MainActivity extends BridgeActivity {
 @Override public void onCreate(Bundle savedInstanceState){ registerPlugin(DayFlowPlugin.class); super.onCreate(savedInstanceState); }
}