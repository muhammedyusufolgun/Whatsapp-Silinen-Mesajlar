package com.olgun.silinen;
import android.app.*; import android.os.*; import android.content.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import org.json.*;
public class MainActivity extends Activity {
 LinearLayout rows; android.content.SharedPreferences p; final android.content.SharedPreferences.OnSharedPreferenceChangeListener listener=(a,b)->runOnUiThread(()->refresh());
 int d(int x){return Math.round(x*getResources().getDisplayMetrics().density);}
 TextView label(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER);return t;}
 public void onCreate(Bundle b){super.onCreate(b); getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE); LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.WHITE);root.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets z=i.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());v.setPadding(z.left+d(12),z.top+d(8),z.right+d(12),z.bottom+d(32));return i;});setContentView(root);
 TextView title=label("Güvenli Mesaj Arşivi",20,Color.WHITE);title.setTypeface(null,Typeface.BOLD);title.setSingleLine(true);title.setAutoSizeTextTypeUniformWithConfiguration(10,20,1,android.util.TypedValue.COMPLEX_UNIT_SP);GradientDrawable bg=new GradientDrawable();bg.setColor(0xffd50000);bg.setCornerRadius(d(12));title.setBackground(bg);root.addView(title,new LinearLayout.LayoutParams(-1,d(48)));
 TextView info=label("Mesajları manuel ekleyin. Otomatik bildirim kaydı yoktur.",14,0xff444444);root.addView(info);
 Button add=new Button(this);add.setText("Mesaj ekle");add.setOnClickListener(v->addMessage());root.addView(add);
 Button clear=new Button(this);clear.setText("Tüm kayıtları sil");clear.setOnClickListener(v->clearMessages());root.addView(clear);
 ScrollView scroll=new ScrollView(this);scroll.setVerticalScrollBarEnabled(true);LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,0,1);sp.topMargin=d(20);root.addView(scroll,sp);rows=new LinearLayout(this);rows.setOrientation(1);scroll.addView(rows);p=getSharedPreferences("messages",0);p.registerOnSharedPreferenceChangeListener(listener);refresh();
 }
 void addMessage(){
  EditText input=new EditText(this);input.setHint("Mesaj metni");input.setMinLines(3);
  new AlertDialog.Builder(this).setTitle("Mesaj ekle").setView(input).setNegativeButton("İptal",null).setPositiveButton("Kaydet",(x,y)->{
   String value=input.getText().toString().trim();if(value.isEmpty())return;
   try{JSONArray a=SecureStore.read(p);JSONObject o=new JSONObject();o.put("title","Manuel kayıt");o.put("text",value);o.put("time",System.currentTimeMillis());a.put(o);while(a.length()>2000)a.remove(0);SecureStore.write(p,a);refresh();}catch(Exception e){Toast.makeText(this,"Kayıt başarısız",Toast.LENGTH_SHORT).show();}
  }).show();
 }
 void clearMessages(){new AlertDialog.Builder(this).setMessage("Tüm kayıtlar silinsin mi?").setNegativeButton("İptal",null).setPositiveButton("Sil",(x,y)->{try{SecureStore.write(p,new JSONArray());refresh();}catch(Exception e){Toast.makeText(this,"Silme başarısız",Toast.LENGTH_SHORT).show();}}).show();}
 protected void onResume(){super.onResume();if(p!=null)refresh();} protected void onDestroy(){if(p!=null)p.unregisterOnSharedPreferenceChangeListener(listener);super.onDestroy();}
 void refresh(){rows.removeAllViews();try{JSONArray a=SecureStore.read(p);if(a.length()==0)rows.addView(label("Henüz kayıtlı mesaj yok",14,0xff888888));for(int i=a.length()-1;i>=0;i--){JSONObject o=a.getJSONObject(i);TextView t=label(o.optString("title")+"\n"+o.optString("text")+"\n"+java.text.DateFormat.getDateTimeInstance().format(new java.util.Date(o.optLong("time"))),15,0xff222222);t.setGravity(Gravity.START);t.setPadding(d(10),d(10),d(10),d(10));rows.addView(t);View line=new View(this);line.setBackgroundColor(0xffeeeeee);rows.addView(line,new LinearLayout.LayoutParams(-1,d(1)));}}catch(Exception e){rows.addView(label("Güvenli kayıt okunamadı",14,0xffaa0000));}}
}