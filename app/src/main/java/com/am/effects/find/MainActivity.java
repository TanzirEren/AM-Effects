package com.am.effects.find;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.net.Uri;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import org.json.*;
import java.io.*;
import java.util.*;

public class MainActivity extends Activity {
  static final String[] CE={"Color","Glow","Blur","Glitch","Transition","Motion","Background","Text","Mask","Distortion","3D"};
  static final String[] CB={"রং","গ্লো","ব্লার","গ্লিচ","ট্রানজিশন","মোশন","ব্যাকগ্রাউন্ড","টেক্সট","মাস্ক","বিকৃতি","থ্রিডি"};
  static final String[][] SY={{"neon","glow"},{"shake","oscillate"},{"reveal","wipe"},{"break","shatter"},{"pixel","mosaic"},{"green","chroma"},{"typing","text"},{"colour","hue"},{"color","hue"},{"zoom","blur"},{"swipe","motion"},{"flip","page"},{"রং","hue"},{"গ্লো","glow"},{"ব্লার","blur"},{"গ্লিচ","glitch"},{"ট্রানজিশন","transition"}};
  static final String[] EMO="📁 ⭐ 🎬 🎨 ✨ 🔥 💡 🌈 🎯 🎵 🧩 🚀 💎 🌙 ☀️ ⚡ 🎞️ 🖌️ 🪄 🔮 🧪 📌 🏷️ 💫 🌊 🍀 🎭 🧿 📷 🎧 🕹️ 🌸 🦋 🧊 🪐 👑 🎪 🧲 🔔 📎 🗂️ 💥 🌀 🎇 🖤 🤍 💜 💙 🧡 💚".split(" ");
  SharedPreferences sp; boolean bn; List<String[]> fx=new ArrayList<>();
  FrameLayout root,content,aside; LinearLayout navBar,panel,listBox,chipRow; View scrim;
  String cat="All",lastQ="",pf="*"; int tab=0; Runnable onBack;

  @Override protected void onCreate(Bundle b){
    super.onCreate(b); sp=getSharedPreferences("am",0); bn=sp.getBoolean("bn",false); load();
    getWindow().setStatusBarColor(0xFFFFFFFF); getWindow().setNavigationBarColor(0xFFFFFFFF);
    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR|View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
    root=new FrameLayout(this); root.setBackgroundColor(0xFFFFFFFF); root.setFitsSystemWindows(true);
    content=new FrameLayout(this); root.addView(content,-1,-1);
    navBar=new LinearLayout(this); navBar.setGravity(Gravity.CENTER); navBar.setBackground(glass(32,0xE6FFFFFF)); navBar.setElevation(dp(10));
    int[] ics={R.drawable.ic_home,R.drawable.ic_search,R.drawable.ic_heart};
    for(int i=0;i<3;i++){final int k=i; ImageView v=new ImageView(this); v.setImageResource(ics[i]); v.setPadding(dp(14),dp(14),dp(14),dp(14)); v.setOnClickListener(x->show(k)); navBar.addView(v,new LinearLayout.LayoutParams(0,-1,1));}
    FrameLayout.LayoutParams np=new FrameLayout.LayoutParams(dp(230),dp(58),Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL); np.bottomMargin=dp(16); root.addView(navBar,np);
    buildAside(); setContentView(root); show(0);
  }
  void load(){ try(BufferedReader r=new BufferedReader(new InputStreamReader(getAssets().open("effects.txt"),"UTF-8"))){ String l; while((l=r.readLine())!=null){ String[] p=l.split("\\|"); if(p.length>=7) fx.add(p);} }catch(Exception e){} }

  int dp(int v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
  String t(String e,String b){return bn?b:e;}
  String cn(String c){for(int i=0;i<CE.length;i++) if(CE[i].equals(c)) return bn?CB[i]:c; return c;}
  TextView tv(String s,int size,boolean bold){TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(0xFF111111);if(bold)v.setTypeface(Typeface.DEFAULT_BOLD);return v;}
  GradientDrawable glass(int r,int fill){GradientDrawable g=new GradientDrawable();g.setColor(fill);g.setCornerRadius(dp(r));g.setStroke(dp(1),0x22000000);return g;}
  LinearLayout.LayoutParams lp(int w,int h,int top){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h);p.topMargin=dp(top);return p;}
  JSONObject jo(String k){try{return new JSONObject(sp.getString(k,"{}"));}catch(Exception e){return new JSONObject();}}
  JSONArray ja(String k){try{return new JSONArray(sp.getString(k,"[]"));}catch(Exception e){return new JSONArray();}}
  void put(String k,Object o){sp.edit().putString(k,o.toString()).apply();}
  void set(JSONObject o,String k,Object v){try{o.put(k,v);}catch(Exception e){}}
  String[] find(String id){for(String[] f:fx) if(f[0].equals(id)) return f; return null;}
  LinearLayout col(){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(dp(18),dp(14),dp(18),dp(110));return c;}
  void swap(View c){ ScrollView s=new ScrollView(this); s.setVerticalScrollBarEnabled(false); s.addView(c);
    content.removeAllViews(); s.setAlpha(0); s.setTranslationY(dp(14)); content.addView(s,-1,-1); s.animate().alpha(1).translationY(0).setDuration(240).start(); }
  void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
  ImageView ic(int res){ImageView v=new ImageView(this);v.setImageResource(res);return v;}
  TextView btn(String s,Runnable r){TextView v=tv(s,12,true);v.setGravity(Gravity.CENTER);v.setPadding(dp(16),dp(11),dp(16),dp(11));v.setBackground(glass(20,0xFFF0F0F3));v.setOnClickListener(x->r.run());return v;}
  View back(String title){LinearLayout r=new LinearLayout(this);r.setGravity(16);TextView a=tv("←",22,true);a.setPadding(0,0,dp(14),0);a.setOnClickListener(x->goBack());r.addView(a);r.addView(tv(title,16,true));return r;}
  void goBack(){ if(onBack!=null){Runnable r=onBack;onBack=null;r.run();} else show(tab);}
  @Override public void onBackPressed(){ if(aside.getVisibility()==0) closeAside(); else if(onBack!=null) goBack(); else super.onBackPressed(); }
  void show(int i){ onBack=null; tab=i; if(i==0)home(); else if(i==1)search(); else picks();
    for(int k=0;k<3;k++){View v=navBar.getChildAt(k); v.animate().alpha(k==i?1f:.4f).scaleX(k==i?1.2f:1f).scaleY(k==i?1.2f:1f).setDuration(200).start();} }
  void chipRow(LinearLayout r,String[] keys,String[] labels,String cur,java.util.function.Consumer<String> cb){
    r.removeAllViews();
    for(int i=0;i<keys.length;i++){ final String k=keys[i]; TextView c=tv(labels[i],11,true); boolean on=k.equals(cur); c.setTextColor(on?0xFFFFFFFF:0xFF111111);
      c.setBackground(glass(18,on?0xFF111111:0xFFF0F0F3)); c.setPadding(dp(14),dp(8),dp(14),dp(8)); c.setOnClickListener(x->cb.accept(k));
      LinearLayout.LayoutParams p=lp(-2,-2,0); p.rightMargin=dp(8); r.addView(c,p);} }
  HorizontalScrollView hs(LinearLayout r){HorizontalScrollView h=new HorizontalScrollView(this);h.setHorizontalScrollBarEnabled(false);h.addView(r);return h;}
  JSONObject folder(String id){JSONArray a=ja("folders");for(int i=0;i<a.length();i++) if(a.optJSONObject(i).optString("id").equals(id)) return a.optJSONObject(i); return null;}

  View row(String[] f){ boolean pk=jo("picks").has(f[0]); LinearLayout r=new LinearLayout(this); r.setOrientation(1); r.setPadding(dp(14),dp(12),dp(14),dp(12)); r.setBackground(glass(16,0xFFF6F6F8));
    r.addView(tv(f[2]+(pk?"  ♥":""),14,true));
    TextView d=tv(cn(f[1])+" · "+(bn?f[4]:f[3]),11,false); d.setTextColor(0xFF555555); d.setMaxLines(2); d.setEllipsize(TextUtils.TruncateAt.END); r.addView(d,lp(-2,-2,3));
    String n=jo("notes").optString(f[0]); if(n.length()>0){TextView nn=tv("✎ "+n,10,false);nn.setTextColor(0xFF888888);nn.setMaxLines(1);nn.setEllipsize(TextUtils.TruncateAt.END);r.addView(nn,lp(-2,-2,3));}
    r.setOnClickListener(v->detail(f[0])); return r; }
  void fill(LinearLayout box,List<String[]> l){ box.removeAllViews(); int i=0; for(String[] f:l){ View v=row(f); v.setAlpha(0); v.animate().alpha(1).setStartDelay(Math.min(i,10)*25).setDuration(220).start(); box.addView(v,lp(-1,-2,i==0?0:8)); i++; }
    if(l.isEmpty()) box.addView(tv(t("Nothing here yet.","এখানে এখনও কিছু নেই।"),12,false)); }

  void home(){ LinearLayout c=col(); LinearLayout top=new LinearLayout(this); top.setGravity(16);
    LinearLayout m=new LinearLayout(this); m.setOrientation(1); m.setPadding(0,dp(8),dp(16),dp(8)); int[] w={22,14,18}; for(int x:w){View bar=new View(this);bar.setBackground(glass(2,0xFF111111));m.addView(bar,lp(dp(x),dp(2),3));} m.setOnClickListener(x->openAside());
    top.addView(m); TextView ti=tv("AM Effects",20,true); ti.setTypeface(Typeface.create("sans-serif-black",Typeface.BOLD_ITALIC)); ti.setLetterSpacing(.06f); top.addView(ti); c.addView(top);
    chipRow=new LinearLayout(this); c.addView(hs(chipRow),lp(-1,-2,12)); c.addView(tools(),lp(-1,-2,10));
    FrameLayout bf=new FrameLayout(this); bf.setBackgroundColor(0xFF000000); bf.setClipToOutline(true);
    bf.setOutlineProvider(new ViewOutlineProvider(){public void getOutline(View v,Outline o){o.setRoundRect(0,0,v.getWidth(),v.getHeight(),dp(18));}});
    VideoView vv=new VideoView(this); bf.addView(vv,new FrameLayout.LayoutParams(-1,-1,Gravity.CENTER));
    vv.setVideoURI(Uri.parse("android.resource://"+getPackageName()+"/"+R.raw.banner));
    vv.setOnPreparedListener(p->{p.setLooping(true);float v=sp.getBoolean("snd",true)?1f:0f;p.setVolume(v,v);vv.start();});
    c.addView(bf,lp(-1,dp(190),12));
    c.addView(tv(t("Effect of the day","আজকের ইফেক্ট"),13,true),lp(-2,-2,16)); c.addView(row(find(today())),lp(-1,-2,6)); JSONArray rc=ja("recent"); if(rc.length()>0){c.addView(tv(t("Recently viewed","সম্প্রতি দেখা"),13,true),lp(-2,-2,16)); for(int i=0;i<Math.min(3,rc.length());i++){String[] g=find(rc.optString(i)); if(g!=null)c.addView(row(g),lp(-1,-2,6));}}
    c.addView(tv(t("Recommended for you","আপনার জন্য সাজেশন"),13,true),lp(-2,-2,16));
    listBox=new LinearLayout(this); listBox.setOrientation(1); c.addView(listBox,lp(-1,-2,8)); refresh(); swap(c); }
  void refresh(){
    JSONArray fo=ja("folders"); List<String> ks=new ArrayList<>(),ls=new ArrayList<>(); ks.add("All"); ls.add(t("All","সব"));
    for(int i=0;i<CE.length;i++){ks.add(CE[i]);ls.add(bn?CB[i]:CE[i]);}
    for(int i=0;i<fo.length();i++){JSONObject o=fo.optJSONObject(i);ks.add("f:"+o.optString("id"));ls.add(o.optString("i")+" "+o.optString("n"));}
    ks.add("+"); ls.add("＋");
    chipRow(chipRow,ks.toArray(new String[0]),ls.toArray(new String[0]),cat,k->{ if(k.equals("+")){folderDlg(()->refresh());} else {cat=k;refresh();} });
    JSONObject u=jo("usage"),pk=jo("picks"); List<String[]> l=new ArrayList<>();
    for(String[] f:fx){ if(cat.equals("All")||cat.equals(f[1])||(cat.startsWith("f:")&&pk.has(f[0])&&pk.optString(f[0]).equals(cat.substring(2)))) l.add(f); }
    if(sp.getBoolean("az",false)) Collections.sort(l,(a,b2)->a[2].compareToIgnoreCase(b2[2])); else Collections.sort(l,(a,b2)->u.optInt(b2[0])-u.optInt(a[0])); fill(listBox,l); }
  void use(String id){JSONObject u=jo("usage");set(u,id,u.optInt(id)+1);put("usage",u); JSONArray o=ja("recent"),n=new JSONArray(); n.put(id); for(int i=0;i<o.length()&&n.length()<6;i++) if(!o.optString(i).equals(id)) n.put(o.optString(i)); put("recent",n);}

  void detail(String id){ String[] f=find(id); use(id); onBack=()->show(tab); LinearLayout c=col(); c.addView(back(f[2]));
    TextView ch=tv(cn(f[1]),11,true); ch.setBackground(glass(14,0xFFF0F0F3)); ch.setPadding(dp(12),dp(5),dp(12),dp(5)); c.addView(ch,lp(-2,-2,12));
    c.addView(sec(t("What it does","এটি কী করে"),bn?f[4]:f[3])); c.addView(sec(t("Where to use","কোথায় ব্যবহার করবেন"),f[5]));
    c.addView(sec(t("Key controls","গুরুত্বপূর্ণ কন্ট্রোল"),f[6]));
    c.addView(tv(t("Your note (auto-saved)","আপনার নোট (অটো সেভ)"),12,true),lp(-2,-2,16));
    EditText e=new EditText(this); e.setTextSize(12); e.setMinLines(3); e.setGravity(Gravity.TOP); e.setBackground(glass(14,0xFFF6F6F8)); e.setPadding(dp(14),dp(12),dp(14),dp(12)); e.setText(jo("notes").optString(id)); e.setHint(t("Write your tips…","আপনার টিপস লিখুন…"));
    e.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int b,int d){} public void onTextChanged(CharSequence s,int a,int b,int d){} public void afterTextChanged(Editable s){JSONObject n=jo("notes");set(n,id,s.toString());put("notes",n);}});
    c.addView(e,lp(-1,-2,8));
    LinearLayout acts=new LinearLayout(this); final TextView[] sv=new TextView[1];
    sv[0]=btn(pickLabel(id),()->saveDlg(id,sv[0])); acts.addView(sv[0],new LinearLayout.LayoutParams(0,-2,1));
    TextView cp=btn(t("Copy name","নাম কপি"),()->{((android.content.ClipboardManager)getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("fx",f[2]));toast(t("Copied","কপি হয়েছে"));});
    LinearLayout.LayoutParams p1=new LinearLayout.LayoutParams(0,-2,1); p1.leftMargin=dp(8); acts.addView(cp,p1);
    TextView sh=btn(t("Share","শেয়ার"),()->{Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,"Alight Motion: "+f[2]+" — "+f[3]);startActivity(Intent.createChooser(i,null));});
    LinearLayout.LayoutParams p2=new LinearLayout.LayoutParams(0,-2,1); p2.leftMargin=dp(8); acts.addView(sh,p2);
    c.addView(acts,lp(-1,-2,12)); final TextView[] lb=new TextView[1]; lb[0]=btn(learnLabel(id),()->{JSONObject l=jo("learned"); if(l.has(id))l.remove(id); else set(l,id,1); put("learned",l); lb[0].setText(learnLabel(id));}); c.addView(lb[0],lp(-1,-2,8));
    c.addView(tv(t("Related effects","সম্পর্কিত ইফেক্ট"),12,true),lp(-2,-2,18)); LinearLayout rl=new LinearLayout(this); rl.setOrientation(1); int n=0;
    for(String[] g:fx) if(g[1].equals(f[1])&&!g[0].equals(id)&&n++<3){ rl.addView(row(g),lp(-1,-2,8)); } c.addView(rl,lp(-1,-2,4)); swap(c); }
  View sec(String h,String b){LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(dp(14),dp(12),dp(14),dp(12));l.setBackground(glass(16,0xFFF6F6F8));TextView a=tv(h,11,true);a.setTextColor(0xFF777777);l.addView(a);l.addView(tv(b,13,false),lp(-2,-2,4));l.setLayoutParams(lp(-1,-2,12));return l;}
  String pickLabel(String id){return jo("picks").has(id)?"♥ "+t("Saved · edit","সেভ করা · পরিবর্তন"):"♡ "+t("Save to My Pick","My Pick-এ সেভ");}
  void saveDlg(String id,TextView b){ JSONArray fo=ja("folders"); boolean pk=jo("picks").has(id); List<String> n=new ArrayList<>(); n.add(t("No folder","ফোল্ডার ছাড়া"));
    for(int i=0;i<fo.length();i++) n.add(fo.optJSONObject(i).optString("i")+" "+fo.optJSONObject(i).optString("n")); if(pk) n.add(t("Remove from My Pick","My Pick থেকে সরান"));
    new AlertDialog.Builder(this).setTitle(t("Save to My Pick","My Pick-এ সেভ করুন")).setItems(n.toArray(new String[0]),(d,w)->{ JSONObject p=jo("picks");
      if(pk&&w==n.size()-1) p.remove(id); else set(p,id,w==0?"":fo.optJSONObject(w-1).optString("id")); put("picks",p); b.setText(pickLabel(id)); }).show(); }

  void search(){ LinearLayout c=col(); c.addView(tv(t("Search","সার্চ"),20,true));
    EditText e=new EditText(this); e.setSingleLine(); e.setTextSize(13); e.setImeOptions(EditorInfo.IME_ACTION_SEARCH); e.setBackground(glass(24,0xFFF2F2F5)); e.setPadding(dp(18),dp(12),dp(18),dp(12));
    e.setHint(t("Ask E.AI: e.g. neon glow, glitch, reveal…","E.AI-কে জিজ্ঞাসা করুন: neon glow, glitch, reveal…")); e.setText(lastQ); c.addView(e,lp(-1,-2,12)); c.addView(goals(e),lp(-1,-2,10));
    LinearLayout res=new LinearLayout(this); res.setOrientation(1); c.addView(res,lp(-1,-2,12));
    e.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int b,int d){} public void onTextChanged(CharSequence s,int a,int b,int d){} public void afterTextChanged(Editable s){lastQ=s.toString();runSearch(res,e);}});
    e.setOnEditorActionListener((v,a,ev)->{ addHist(lastQ); ((InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(e.getWindowToken(),0); return true; });
    runSearch(res,e); swap(c); }
  void addHist(String q){ q=q.trim(); if(q.length()<2)return; JSONArray o=ja("hist"),n=new JSONArray(); n.put(q); for(int i=0;i<o.length()&&n.length()<12;i++) if(!o.optString(i).equalsIgnoreCase(q)) n.put(o.optString(i)); put("hist",n); }
  int score(String[] f,String[] tk){int s=0;String n=f[2].toLowerCase(),ct=f[1].toLowerCase(),all=(f[3]+" "+f[4]+" "+f[5]+" "+f[6]).toLowerCase();
    for(String k0:tk){String k=k0;for(String[] y:SY) if(y[0].equals(k0)) k=y[1]; if(k.length()<2)continue; if(n.contains(k))s+=6; if(ct.contains(k))s+=3; if(all.contains(k))s+=1;} return s;}
  void runSearch(LinearLayout res,EditText e){ res.removeAllViews(); String q=lastQ.trim().toLowerCase();
    if(q.isEmpty()){ JSONArray h=ja("hist"); res.addView(tv(t("Recent searches","সাম্প্রতিক সার্চ"),12,true));
      if(h.length()==0) res.addView(tv(t("No searches yet. Try: glow, transition, shake","এখনও সার্চ নেই। চেষ্টা করুন: glow, transition, shake"),11,false),lp(-2,-2,6));
      for(int i=0;i<h.length();i++){ String s=h.optString(i); TextView r=tv("↺  "+s,13,false); r.setPadding(0,dp(10),0,dp(10)); r.setOnClickListener(x->{e.setText(s);e.setSelection(s.length());}); res.addView(r); }
      if(h.length()>0) res.addView(btn(t("Clear history","হিস্টরি মুছুন"),()->{put("hist",new JSONArray());runSearch(res,e);}),lp(-2,-2,8)); return; }
    String[] tk=q.split("\\s+"); final List<String[]> l=new ArrayList<>(); final Map<String,Integer> sc=new HashMap<>();
    for(String[] f:fx){int s=score(f,tk); if(s>0){l.add(f);sc.put(f[0],s);}} Collections.sort(l,(a,b)->sc.get(b[0])-sc.get(a[0]));
    if(l.isEmpty()){ res.addView(tv(t("E.AI found no match. Try words like glow, blur, glitch, transition, shake, text.","E.AI কিছু পায়নি। glow, blur, glitch, transition, shake, text-এর মতো শব্দ দিন।"),12,false)); return; }
    String[] a=l.get(0); String ai=bn?"E.AI: “"+lastQ+"” এর জন্য "+a[2]+" দিয়ে শুরু করুন। "+a[4]+" কন্ট্রোল: "+a[6]+"."+(l.size()>1?" সাথে "+l.get(1)[2]+" ব্যবহার করে দেখুন।":"")
      :"E.AI: For “"+lastQ+"”, start with "+a[2]+". "+a[3]+" Tweak: "+a[6]+"."+(l.size()>1?" Pair it with "+l.get(1)[2]+".":"");
    TextView ac=tv(ai,12,false); ac.setPadding(dp(14),dp(12),dp(14),dp(12)); ac.setBackground(glass(16,0xFFEFEFF3)); res.addView(ac,lp(-1,-2,0));
    LinearLayout box=new LinearLayout(this); box.setOrientation(1); res.addView(box,lp(-1,-2,10)); fill(box,l); }

  void picks(){ LinearLayout c=col(); c.addView(tv("My Pick",20,true)); LinearLayout cr=new LinearLayout(this); c.addView(hs(cr),lp(-1,-2,12));
    LinearLayout box=new LinearLayout(this); box.setOrientation(1); c.addView(box,lp(-1,-2,12)); pickList(cr,box); c.addView(btn(t("Export notes","নোট এক্সপোর্ট"),()->exportPicks()),lp(-2,-2,16)); swap(c); }
  void pickList(LinearLayout cr,LinearLayout box){ JSONArray fo=ja("folders"); List<String> ks=new ArrayList<>(),ls=new ArrayList<>(); ks.add("*");ls.add(t("All","সব")); ks.add("");ls.add(t("No folder","ফোল্ডার ছাড়া"));
    for(int i=0;i<fo.length();i++){ks.add(fo.optJSONObject(i).optString("id"));ls.add(fo.optJSONObject(i).optString("i")+" "+fo.optJSONObject(i).optString("n"));}
    chipRow(cr,ks.toArray(new String[0]),ls.toArray(new String[0]),pf,k->{pf=k;pickList(cr,box);});
    JSONObject p=jo("picks"); List<String[]> l=new ArrayList<>(); for(String[] f:fx) if(p.has(f[0])&&(pf.equals("*")||p.optString(f[0]).equals(pf))) l.add(f); fill(box,l);
    if(l.isEmpty()) box.addView(tv(t("Open any effect and tap ♡ Save to My Pick.","কোনো ইফেক্ট খুলে ♡ সেভ চাপুন।"),11,false),lp(-2,-2,6)); }

  void buildAside(){ aside=new FrameLayout(this); aside.setVisibility(View.GONE); scrim=new View(this); scrim.setBackgroundColor(0x55000000); scrim.setOnClickListener(v->closeAside()); aside.addView(scrim,-1,-1);
    panel=new LinearLayout(this); panel.setOrientation(1); panel.setBackgroundColor(0xF5FFFFFF); panel.setPadding(dp(18),dp(24),dp(18),dp(18)); panel.setElevation(dp(16)); aside.addView(panel,new FrameLayout.LayoutParams(dp(290),-1)); root.addView(aside,-1,-1); }
  void openAside(){ fillAside(); aside.setVisibility(View.VISIBLE); scrim.setAlpha(0); scrim.animate().alpha(1).setDuration(200); if(android.os.Build.VERSION.SDK_INT>=31) content.setRenderEffect(RenderEffect.createBlurEffect(24,24,Shader.TileMode.CLAMP)); panel.setTranslationX(-dp(290)); panel.animate().translationX(0).setDuration(250).start(); }
  void closeAside(){ if(android.os.Build.VERSION.SDK_INT>=31) content.setRenderEffect(null); scrim.animate().alpha(0).setDuration(180); panel.animate().translationX(-dp(290)).setDuration(200).withEndAction(()->aside.setVisibility(View.GONE)).start(); }
  ImageView avatar(int s){ ImageView v=new ImageView(this); File f=new File(getFilesDir(),"avatar.png"); GradientDrawable g=new GradientDrawable(); g.setShape(GradientDrawable.OVAL); g.setColor(0xFFEDEDF0); v.setBackground(g);
    if(f.exists()) v.setImageBitmap(BitmapFactory.decodeFile(f.getPath())); else {v.setImageResource(R.drawable.ic_user); v.setPadding(dp(s/4),dp(s/4),dp(s/4),dp(s/4));}
    v.setScaleType(ImageView.ScaleType.CENTER_CROP); v.setClipToOutline(true); v.setOutlineProvider(ViewOutlineProvider.BACKGROUND); v.setLayoutParams(new LinearLayout.LayoutParams(dp(s),dp(s))); return v; }
  void fillAside(){ panel.removeAllViews(); LinearLayout h=new LinearLayout(this); h.setGravity(16); h.addView(avatar(52)); LinearLayout tx=new LinearLayout(this); tx.setOrientation(1); tx.setPadding(dp(12),0,0,0);
    tx.addView(tv(sp.getString("name",t("Your name","আপনার নাম")),14,true)); TextView bio=tv(sp.getString("bio",t("Tap to edit profile","প্রোফাইল এডিট করুন")),11,false); bio.setTextColor(0xFF777777); tx.addView(bio); h.addView(tx); h.setOnClickListener(x->profileDlg()); panel.addView(h);
    panel.addView(btn("＋  "+t("New folder","নতুন ফোল্ডার"),()->folderDlg(()->fillAside())),lp(-1,-2,20));
    panel.addView(tv(t("Folders","ফোল্ডার"),12,true),lp(-2,-2,18)); LinearLayout fl=new LinearLayout(this); fl.setOrientation(1); ScrollView sv=new ScrollView(this); sv.addView(fl); panel.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
    JSONArray fo=ja("folders"); if(fo.length()==0) fl.addView(tv(t("No folders yet","এখনও কোনো ফোল্ডার নেই"),11,false),lp(-2,-2,8));
    for(int i=0;i<fo.length();i++){ JSONObject o=fo.optJSONObject(i); TextView r=tv(o.optString("i")+"  "+o.optString("n"),13,false); r.setPadding(dp(4),dp(12),dp(4),dp(12)); r.setOnClickListener(x->{closeAside();folderView(o.optString("id"));}); fl.addView(r); }
    LinearLayout bt=new LinearLayout(this); bt.setGravity(16); ImageView st=ic(R.drawable.ic_sliders); st.setOnClickListener(x->{closeAside();settings();}); st.setPadding(dp(8),dp(8),dp(8),dp(8)); bt.addView(st,new LinearLayout.LayoutParams(dp(44),dp(44)));
    ImageView us=ic(R.drawable.ic_user); us.setOnClickListener(x->profileDlg()); us.setPadding(dp(8),dp(8),dp(8),dp(8)); bt.addView(us,new LinearLayout.LayoutParams(dp(44),dp(44))); panel.addView(bt,lp(-2,-2,6)); }
  void folderDlg(Runnable done){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(dp(20),dp(12),dp(20),0); EditText n=new EditText(this); n.setHint(t("Folder name","ফোল্ডারের নাম")); n.setSingleLine(); l.addView(n);
    final int[] sel={0}; android.widget.GridLayout g=new android.widget.GridLayout(this); g.setColumnCount(7); final TextView[] cells=new TextView[EMO.length];
    for(int i=0;i<EMO.length;i++){ final int k=i; TextView c=new TextView(this); c.setText(EMO[i]); c.setTextSize(20); c.setGravity(Gravity.CENTER); c.setPadding(dp(5),dp(5),dp(5),dp(5)); if(i==0)c.setBackground(glass(10,0xFFE6E6EA));
      c.setOnClickListener(x->{ cells[sel[0]].setBackground(null); sel[0]=k; c.setBackground(glass(10,0xFFE6E6EA)); }); cells[i]=c; g.addView(c); }
    ScrollView sv=new ScrollView(this); sv.addView(g); l.addView(sv,lp(-1,dp(210),10));
    new AlertDialog.Builder(this).setTitle(t("New folder","নতুন ফোল্ডার")).setView(l).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton(t("Create","তৈরি করুন"),(d,w)->{ String nm=n.getText().toString().trim(); if(nm.isEmpty()){toast(t("Enter a name","নাম দিন"));return;}
      JSONArray a=ja("folders"); JSONObject o=new JSONObject(); set(o,"id",""+System.currentTimeMillis()); set(o,"n",nm); set(o,"i",EMO[sel[0]]); a.put(o); put("folders",a); done.run(); }).show(); }
  void folderView(String fid){ JSONObject fo=folder(fid); if(fo==null)return; onBack=()->show(tab); LinearLayout c=col(); c.addView(back(fo.optString("i")+" "+fo.optString("n")));
    JSONObject p=jo("picks"); List<String[]> l=new ArrayList<>(); for(String[] f:fx) if(p.has(f[0])&&p.optString(f[0]).equals(fid)) l.add(f); LinearLayout box=new LinearLayout(this); box.setOrientation(1); c.addView(box,lp(-1,-2,14)); fill(box,l);
    c.addView(btn(t("Delete folder","ফোল্ডার মুছুন"),()->new AlertDialog.Builder(this).setMessage(t("Delete this folder? Effects stay in My Pick.","ফোল্ডার মুছবেন? ইফেক্টগুলো My Pick-এ থাকবে।")).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton(t("Delete","মুছুন"),(d,w)->{
      JSONArray a=ja("folders"),n=new JSONArray(); for(int i=0;i<a.length();i++) if(!a.optJSONObject(i).optString("id").equals(fid)) n.put(a.optJSONObject(i)); put("folders",n);
      JSONObject pp=jo("picks"); Iterator<String> it=pp.keys(); List<String> ch=new ArrayList<>(); while(it.hasNext()){String k=it.next(); if(pp.optString(k).equals(fid)) ch.add(k);} for(String k:ch) set(pp,k,""); put("picks",pp); if(cat.equals("f:"+fid))cat="All"; goBack(); }).show()),lp(-2,-2,18)); c.addView(btn(t("Rename folder","ফোল্ডারের নাম বদল"),()->renameDlg(fid)),lp(-2,-2,10)); swap(c); }
  void profileDlg(){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(dp(20),dp(12),dp(20),0); EditText n=new EditText(this); n.setHint(t("Name","নাম")); n.setText(sp.getString("name","")); EditText b=new EditText(this); b.setHint(t("Bio","বায়ো")); b.setText(sp.getString("bio","")); l.addView(n); l.addView(b);
    l.addView(btn(t("Change photo","ছবি পরিবর্তন"),()->{Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("image/*");startActivityForResult(i,7);}),lp(-2,-2,12));
    new AlertDialog.Builder(this).setTitle(t("Edit profile","প্রোফাইল এডিট")).setView(l).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton(t("Save","সেভ"),(d,w)->{sp.edit().putString("name",n.getText().toString()).putString("bio",b.getText().toString()).apply(); if(aside.getVisibility()==View.VISIBLE)fillAside();}).show(); }
  @Override protected void onActivityResult(int rq,int rs,Intent d){ if(rq==7&&rs==RESULT_OK&&d!=null){ try(InputStream in=getContentResolver().openInputStream(d.getData())){ BitmapFactory.Options o=new BitmapFactory.Options(); o.inSampleSize=2; Bitmap b=BitmapFactory.decodeStream(in,null,o); int m=Math.min(b.getWidth(),b.getHeight());
      b=Bitmap.createScaledBitmap(Bitmap.createBitmap(b,(b.getWidth()-m)/2,(b.getHeight()-m)/2,m,m),256,256,true); try(FileOutputStream f=new FileOutputStream(new File(getFilesDir(),"avatar.png"))){b.compress(Bitmap.CompressFormat.PNG,100,f);} if(aside.getVisibility()==View.VISIBLE)fillAside(); }catch(Exception e){toast("Error");} } }

  void settings(){ onBack=()->show(tab); LinearLayout c=col(); c.addView(back(t("Settings","সেটিংস")));
    c.addView(tv(t("Language","ভাষা"),12,true),lp(-2,-2,16)); LinearLayout lr=new LinearLayout(this); LinearLayout.LayoutParams a=new LinearLayout.LayoutParams(0,-2,1); a.rightMargin=dp(8);
    lr.addView(btn("English",()->lang(false)),a); lr.addView(btn("বাংলা",()->lang(true)),new LinearLayout.LayoutParams(0,-2,1)); c.addView(lr,lp(-1,-2,8));
    Switch s=new Switch(this); s.setText(t("Banner video sound","ব্যানার ভিডিও সাউন্ড")); s.setTextSize(13); s.setChecked(sp.getBoolean("snd",true)); s.setOnCheckedChangeListener((v,on)->sp.edit().putBoolean("snd",on).apply()); c.addView(s,lp(-1,-2,20));
    c.addView(btn(t("Clear search history","সার্চ হিস্টরি মুছুন"),()->{put("hist",new JSONArray());toast("OK");}),lp(-2,-2,20));
    c.addView(btn(t("Reset ranking","র‍্যাংকিং রিসেট"),()->{put("usage",new JSONObject());toast("OK");}),lp(-2,-2,10));
    c.addView(btn(t("Delete all notes","সব নোট মুছুন"),()->new AlertDialog.Builder(this).setMessage(t("Delete every note?","সব নোট মুছবেন?")).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton("OK",(d,w)->put("notes",new JSONObject())).show()),lp(-2,-2,10));
    TextView ab=tv("AM Effects v1.0 · com.am.effects.find\n"+t("Unofficial guide, not affiliated with Alight Motion.","অনানুষ্ঠানিক গাইড; Alight Motion-এর সাথে সম্পর্কিত নয়।"),11,false); ab.setTextColor(0xFF777777); c.addView(ab,lp(-2,-2,24)); swap(c); }
  void lang(boolean b){ sp.edit().putBoolean("bn",b).apply(); recreate(); }

  // ---------- extras ----------
  String today(){return fx.get((int)((System.currentTimeMillis()/86400000L)%fx.size()))[0];}
  String learnLabel(String id){return jo("learned").has(id)?"✓ "+t("Learned","শেখা হয়েছে"):"○ "+t("Mark as learned","শেখা হয়েছে চিহ্নিত করুন");}
  void add(LinearLayout r,String s,Runnable a){TextView b=btn(s,a);LinearLayout.LayoutParams p=lp(-2,-2,0);p.rightMargin=dp(8);r.addView(b,p);}
  View tools(){ LinearLayout r=new LinearLayout(this);
    add(r,"🎲 "+t("Random","র‍্যান্ডম"),()->detail(fx.get(new Random().nextInt(fx.size()))[0]));
    add(r,"🧪 "+t("Combos","কম্বো"),()->combos()); add(r,"💡 "+t("Tips","টিপস"),()->tips());
    add(r,"↕ "+(sp.getBoolean("az",false)?"A–Z":t("Top used","বেশি ব্যবহৃত")),()->{sp.edit().putBoolean("az",!sp.getBoolean("az",false)).apply();show(0);});
    add(r,"🎓 "+jo("learned").length()+"/"+fx.size(),()->learned()); return hs(r); }
  View goals(EditText e){ LinearLayout r=new LinearLayout(this); String[][] g={{"✨ Neon","neon glow"},{"⚡ Glitch","glitch"},{"🎞 Transition","transition"},{"⌨ Text","text"},{"📳 Shake","shake"},{"🌈 Colour","color"},{"🧱 Background","background"},{"🎭 Mask","mask"}};
    for(String[] x:g) add(r,x[0],()->{e.setText(x[1]);e.setSelection(x[1].length());}); return hs(r); }
  void page(String title,String[][] items){ onBack=()->show(tab); LinearLayout c=col(); c.addView(back(title)); for(String[] it:items) c.addView(sec(it[0],it[1])); swap(c); }
  void combos(){ page(t("Combos","কম্বো"),bn?new String[][]{{"১. মসৃণ বৃত্তাকার রিভিল","Wipe Circle + Feather + Graph Easing: লোগো বা ক্যারেক্টার রিভিলে।"},{"২. গোলাকার কার্ড","Smooth Edges + Long Shadow: অ্যাপ স্ক্রিনশট বা আইকন কার্ডে।"},{"৩. নির্দিষ্ট অংশে পিক্সেল","Copy Background + Mosaic: শুধু একটি আয়তক্ষেত্রে পিক্সেলেট।"},{"৪. স্বাভাবিক আইডল শেক","Oscillate + Swing: পজিশন ও পিভট রোটেশন একসাথে।"},{"৫. পেপার পেজ ট্রানজিশন","Page Curl + Drop Shadow + উপযুক্ত ব্যাকগ্রাউন্ড।"}}
    :new String[][]{{"1. Smooth circular reveal","Wipe Circle + Feather + Graph Easing: for logo or character reveals."},{"2. Rounded graphic card","Smooth Edges + Long Shadow: clean flat cards for screenshots and icons."},{"3. Selective pixelation","Copy Background + Mosaic: pixelate only one rectangle."},{"4. Natural idle shake","Oscillate + Swing: position and pivot rotation together."},{"5. Paper page transition","Page Curl + Drop Shadow + a suitable background."}}); }
  void tips(){ page(t("Learning tips","শেখার টিপস"),bn?new String[][]{{"একবারে একটি","একই প্রজেক্টে অনেক ইফেক্ট একসাথে না দিয়ে একটি একটি করে শিখুন।"},{"ডিফল্ট দিয়ে শুরু","আগে ডিফল্ট সেটিংয়ে দেখুন, তারপর একটি করে কন্ট্রোল বদলান।"},{"তুলনা","একই লেয়ার ডুপ্লিকেট করে আগে-পরে তুলনা করুন।"},{"অ্যানিমেশন","কীফ্রেম টাইমিং ও গ্রাফ ইজিং ঠিক না হলে অ্যানিমেশন দুর্বল দেখায়।"},{"ল্যাগ হলে","লেয়ার রেজোলিউশন, ডুপ্লিকেট ও ইফেক্ট স্ট্যাক কমান; এক্সপোর্টের আগে পুরো প্রজেক্ট চালান।"},{"ভার্সন","ইফেক্টের নাম ও অপশন অ্যাপ ভার্সন অনুযায়ী আলাদা হতে পারে।"}}
    :new String[][]{{"One at a time","Learn one effect per project instead of stacking many."},{"Start with defaults","Apply the effect, see the default, then change one control at a time."},{"Compare","Duplicate the layer and compare before and after."},{"Animation","Keyframe timing and graph easing matter more than the effect itself."},{"If it lags","Lower layer resolution, duplicates and effect stack; play the whole project before export."},{"Versions","Effect names and options can differ by Alight Motion version."}}); }
  void learned(){ onBack=()->show(tab); LinearLayout c=col(); c.addView(back(t("Learning progress","শেখার অগ্রগতি"))); JSONObject l=jo("learned"); c.addView(tv(l.length()+" / "+fx.size()+" "+t("effects learned","ইফেক্ট শেখা"),14,true),lp(-2,-2,12));
    ProgressBar pb=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal); pb.setMax(fx.size()); pb.setProgress(l.length()); c.addView(pb,lp(-1,-2,8));
    LinearLayout box=new LinearLayout(this); box.setOrientation(1); c.addView(box,lp(-1,-2,12)); List<String[]> ls=new ArrayList<>(); for(String[] f:fx) if(l.has(f[0])) ls.add(f); fill(box,ls); swap(c); }
  void exportPicks(){ JSONObject p=jo("picks"),n=jo("notes"); StringBuilder sb=new StringBuilder("AM Effects — My Pick\n"); for(String[] f:fx) if(p.has(f[0])){sb.append("\n• ").append(f[2]).append(" (").append(f[1]).append(")"); String x=n.optString(f[0]); if(x.length()>0)sb.append("\n  ").append(x);}
    Intent i=new Intent(Intent.ACTION_SEND); i.setType("text/plain"); i.putExtra(Intent.EXTRA_TEXT,sb.toString()); startActivity(Intent.createChooser(i,null)); }
  void renameDlg(String fid){ EditText n=new EditText(this); n.setSingleLine(); JSONObject fo=folder(fid); n.setText(fo.optString("n")); new AlertDialog.Builder(this).setTitle(t("Rename folder","ফোল্ডারের নাম বদল")).setView(n).setNegativeButton(t("Cancel","বাতিল"),null)
    .setPositiveButton(t("Save","সেভ"),(d,w)->{ JSONArray a=ja("folders"); for(int i=0;i<a.length();i++) if(a.optJSONObject(i).optString("id").equals(fid)) set(a.optJSONObject(i),"n",n.getText().toString().trim()); put("folders",a); folderView(fid); }).show(); }
}
