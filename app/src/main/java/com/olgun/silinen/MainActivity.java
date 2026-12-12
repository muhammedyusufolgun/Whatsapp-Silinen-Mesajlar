package com.olgun.silinen;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
public class MainActivity extends Activity {
 int d(int x){return Math.round(x*getResources().getDisplayMetrics().density);}
 void openHistory(){
  for(String action:new String[]{"android.settings.NOTIFICATION_HISTORY","android.settings.NOTIFICATION_HISTORY_SETTINGS",Settings.ACTION_ALL_APPS_NOTIFICATION_SETTINGS,Settings.ACTION_SETTINGS}){
   try{startActivity(new Intent(action));return;}catch(Exception ignored){}
  }
  Toast.makeText(this,"Ayarlar > Bildirimler > Gelişmiş ayarlar > Bildirim geçmişi",Toast.LENGTH_LONG).show();
 }
 void openWhatsApp(){
  try{Intent i=getPackageManager().getLaunchIntentForPackage("com.whatsapp");if(i==null)i=getPackageManager().getLaunchIntentForPackage("com.whatsapp.w4b");if(i!=null){startActivity(i);return;}}catch(Exception ignored){}
  Toast.makeText(this,"WhatsApp bulunamadı",Toast.LENGTH_LONG).show();
 }
 public void onCreate(Bundle b){
  super.onCreate(b);
  LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.WHITE);
  root.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets z=i.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());v.setPadding(z.left+d(16),z.top+d(16),z.right+d(16),z.bottom+d(16));return i;});
  setContentView(root);
  TextView title=new TextView(this);title.setText("WhatsApp Bildirim Geçmişi");title.setTextSize(22);title.setTextColor(Color.WHITE);title.setBackgroundColor(0xff075e54);title.setGravity(Gravity.CENTER);root.addView(title,new LinearLayout.LayoutParams(-1,d(56)));
  Button pull=new Button(this);pull.setText("Mesajları Çek");pull.setOnClickListener(v->openHistory());root.addView(pull);
  Button wa=new Button(this);wa.setText("WhatsApp'ı Aç");wa.setOnClickListener(v->openWhatsApp());root.addView(wa);
  TextView info=new TextView(this);info.setText("Mesajları Çek, Android bildirim geçmişini açar. Geçmiş kapalıysa Ayarlar > Bildirimler > Gelişmiş ayarlar > Bildirim geçmişi bölümünden etkinleştirin. Yalnızca geçmişte kaydedilen bildirimler görüntülenebilir. Uygulama mesajları doğrudan okuyamaz veya içeri aktaramaz.");info.setTextSize(16);info.setTextColor(0xff333333);info.setPadding(0,d(16),0,0);root.addView(info);
 }
}