package pl.aiotunerhub.camviewnext;
import android.app.Activity;import android.graphics.Color;import android.graphics.Typeface;import android.graphics.drawable.GradientDrawable;import android.widget.*;import android.view.*;
final class Ui {
 static final int BG=0xff101924,CARD=0xff1d2b3a,FG=0xffedf5fc,ACCENT=0xff64d9ea,MUTED=0xffa4b7ca;
 static int dp(Activity a,int v){return Math.round(v*a.getResources().getDisplayMetrics().density);}
 static LinearLayout col(Activity a){LinearLayout l=new LinearLayout(a);l.setOrientation(LinearLayout.VERTICAL);return l;}
 static LinearLayout row(Activity a){LinearLayout l=new LinearLayout(a);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
 static TextView text(Activity a,String s,int size,int color){TextView t=new TextView(a);t.setText(s);t.setTextColor(color);t.setTextSize(size);return t;}
 static Button button(Activity a,String s,Runnable r){Button b=new Button(a);b.setText(s);b.setAllCaps(false);b.setTextColor(FG);b.setMinHeight(dp(a,48));b.setOnClickListener(v->r.run());return b;}
 static void equal(LinearLayout row,Button... bs){for(Button b:bs)row.addView(b,new LinearLayout.LayoutParams(0,-2,1));}
 static void pad(Activity a,View v,int x){int n=dp(a,x);v.setPadding(n,n,n,n);}
 static void card(View v){GradientDrawable d=new GradientDrawable();d.setColor(CARD);d.setCornerRadius(18);v.setBackground(d);}
 static void heading(LinearLayout l,Activity a,String s){TextView t=text(a,s,23,FG);t.setTypeface(null,Typeface.BOLD);l.addView(t);}
 static void toast(Activity a,String s){Toast.makeText(a,s,Toast.LENGTH_LONG).show();}
}
