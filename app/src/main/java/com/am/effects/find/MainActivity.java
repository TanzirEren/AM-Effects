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
  static final String[] CE={"Color","Glow","Blur","Glitch","Transition","Motion","Background","Text","Mask","Distortion","3D","Pattern","Stylize"};
  static final String[] CB={"রং","গ্লো","ব্লার","গ্লিচ","ট্রানজিশন","মোশন","ব্যাকগ্রাউন্ড","টেক্সট","মাস্ক","বিকৃতি","থ্রিডি","প্যাটার্ন","স্টাইলাইজ"};
  static final String[][] SY={{"neon","glow"},{"shake","oscillate"},{"reveal","wipe"},{"break","shatter"},{"pixel","mosaic"},{"green","chroma"},{"typing","text"},{"colour","hue"},{"color","hue"},{"zoom","blur"},{"swipe","motion"},{"flip","page"},{"রং","hue"},{"গ্লো","glow"},{"ব্লার","blur"},{"গ্লিচ","glitch"},{"ট্রানজিশন","transition"}};
  static final String[] EMO="📁 ⭐ 🎬 🎨 ✨ 🔥 💡 🌈 🎯 🎵 🧩 🚀 💎 🌙 ☀️ ⚡ 🎞️ 🖌️ 🪄 🔮 🧪 📌 🏷️ 💫 🌊 🍀 🎭 🧿 📷 🎧 🕹️ 🌸 🦋 🧊 🪐 👑 🎪 🧲 🔔 📎 🗂️ 💥 🌀 🎇 🖤 🤍 💜 💙 🧡 💚".split(" ");
  SharedPreferences sp; boolean bn; List<String[]> fx=new ArrayList<>();
  FrameLayout root,content,aside; LinearLayout navBar,panel,listBox,chipRow; View scrim;
  int cBg,cTx,cCard,cAc,cMute,cLine,cNav,cPanel,dlg; boolean dark; String cat="All",lastQ="",pf="*"; int tab=0; Runnable onBack;

  @Override protected void onCreate(Bundle b){
    sp=getSharedPreferences("am",0); dark=sp.getBoolean("dark",false); setTheme(dark?R.style.AppDark:R.style.AppLight); super.onCreate(b); pal(); bn=sp.getBoolean("bn",false); load();
    getWindow().setStatusBarColor(cBg); getWindow().setNavigationBarColor(cBg);
    getWindow().getDecorView().setSystemUiVisibility(dark?0:(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR|View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR));
    root=new FrameLayout(this); root.setBackgroundColor(cBg); root.setFitsSystemWindows(true);
    content=new FrameLayout(this); root.addView(content,-1,-1);
    navBar=new LinearLayout(this); navBar.setGravity(Gravity.CENTER_VERTICAL); navBar.setPadding(dp(8),dp(8),dp(8),dp(8)); navBar.setBackground(glass(32,cNav)); navBar.setElevation(dp(12));
    FrameLayout.LayoutParams np=new FrameLayout.LayoutParams(-1,dp(66),Gravity.BOTTOM); np.setMargins(dp(28),0,dp(28),dp(18)); root.addView(navBar,np);
    buildAside(); setContentView(root); show(sp.getInt("start",0));
  }
  void load(){ try(BufferedReader r=new BufferedReader(new InputStreamReader(getAssets().open("effects.txt"),"UTF-8"))){ String l; while((l=r.readLine())!=null){ String[] p=l.split("\\|"); if(p.length>=7) fx.add(p);} }catch(Exception e){} }

  int dp(int v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
  String t(String e,String b){return bn?b:e;}
  String cn(String c){for(int i=0;i<CE.length;i++) if(CE[i].equals(c)) return bn?CB[i]:c; return c;}
  TextView tv(String s,int size,boolean bold){TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(cTx);if(bold)v.setTypeface(Typeface.DEFAULT_BOLD);return v;}
  GradientDrawable glass(int r,int fill){GradientDrawable g=new GradientDrawable();g.setColor(fill);g.setCornerRadius(dp(r));g.setStroke(dp(1),cLine);return g;}
  LinearLayout.LayoutParams lp(int w,int h,int top){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h);p.topMargin=dp(top);return p;}
  JSONObject jo(String k){try{return new JSONObject(sp.getString(k,"{}"));}catch(Exception e){return new JSONObject();}}
  JSONArray ja(String k){try{return new JSONArray(sp.getString(k,"[]"));}catch(Exception e){return new JSONArray();}}
  void put(String k,Object o){sp.edit().putString(k,o.toString()).apply();}
  void set(JSONObject o,String k,Object v){try{o.put(k,v);}catch(Exception e){}}
  String[] find(String id){for(String[] f:fx) if(f[0].equals(id)) return f; return null;}
  LinearLayout col(){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(dp(18),dp(14),dp(18),dp(110));return c;}
  void swap(View c){ ScrollView s=new ScrollView(this); s.setVerticalScrollBarEnabled(false); s.addView(c);
    content.removeAllViews(); s.setAlpha(0); s.setTranslationY(dp(14)); content.addView(s,-1,-1); s.animate().alpha(1).translationY(0).setDuration(sp.getBoolean("anim",true)?240:0).start(); }
  void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
  ImageView ic(int res){ImageView v=new ImageView(this);v.setImageResource(res);v.setColorFilter(cTx);return v;}
  TextView btn(String s,Runnable r){TextView v=tv("",12,true);icon(v,s,cTx);v.setGravity(Gravity.CENTER);v.setPadding(dp(16),dp(11),dp(16),dp(11));v.setBackground(glass(20,cCard));v.setOnClickListener(x->r.run());return v;}
  View back(String title){LinearLayout r=new LinearLayout(this);r.setGravity(16);ImageView a=fic(50);a.setPadding(0,dp(4),dp(14),dp(4));a.setOnClickListener(x->goBack());r.addView(a,new LinearLayout.LayoutParams(dp(40),dp(32)));r.addView(tvi(title,16,true));return r;}
  void goBack(){ if(onBack!=null){Runnable r=onBack;onBack=null;r.run();} else show(tab);}
  @Override public void onBackPressed(){ if(aside.getVisibility()==0) closeAside(); else if(onBack!=null) goBack(); else super.onBackPressed(); }
  void show(int i){ onBack=null; tab=i; if(i==0)home(); else if(i==1)search(); else picks();
    buildNav(i); }
  void chipRow(LinearLayout r,String[] keys,String[] labels,String cur,java.util.function.Consumer<String> cb){
    r.removeAllViews();
    for(int i=0;i<keys.length;i++){ final String k=keys[i]; TextView c=tv("",11,true); boolean on=k.equals(cur); int fg=on?0xFF06110A:cTx; c.setTextColor(fg); icon(c,labels[i],fg);
      c.setBackground(glass(18,on?cAc:cCard)); c.setPadding(dp(14),dp(8),dp(14),dp(8)); c.setOnClickListener(x->cb.accept(k));
      LinearLayout.LayoutParams p=lp(-2,-2,0); p.rightMargin=dp(8); r.addView(c,p);} }
  HorizontalScrollView hs(LinearLayout r){HorizontalScrollView h=new HorizontalScrollView(this);h.setHorizontalScrollBarEnabled(false);h.addView(r);return h;}
  JSONObject folder(String id){JSONArray a=ja("folders");for(int i=0;i<a.length();i++) if(a.optJSONObject(i).optString("id").equals(id)) return a.optJSONObject(i); return null;}

  View row(String[] f){ boolean pk=jo("picks").has(f[0]); LinearLayout r=new LinearLayout(this); r.setOrientation(1); r.setPadding(dp(14),dp(12),dp(14),dp(12)); r.setBackground(glass(16,cCard));
    TextView nm=tv(f[2],14,true); nm.setCompoundDrawables(vic(ci(f[1]),dp(16),cAc),null,pk?vic(56,dp(14),cAc):null,null); nm.setCompoundDrawablePadding(dp(8)); r.addView(nm);
    TextView d=tv(cn(f[1])+" · "+(bn?f[4]:f[3]),11,false); d.setTextColor(cMute); d.setMaxLines(2); d.setEllipsize(TextUtils.TruncateAt.END); r.addView(d,lp(-2,-2,3));
    String n=jo("notes").optString(f[0]); if(n.length()>0){TextView nn=tv(n,10,false);nn.setTextColor(cMute);nn.setMaxLines(1);nn.setEllipsize(TextUtils.TruncateAt.END);r.addView(nn,lp(-2,-2,3));}
    JSONArray im=imgs(f[0]); if(im.length()>0) r.addView(thumb(im.optString(0),300,110),lp(-1,dp(110),8)); r.setOnClickListener(v->detail(f[0])); return r; }
  void fill(LinearLayout box,List<String[]> l){ box.removeAllViews(); int i=0; for(String[] f:l){ View v=row(f); v.setAlpha(0); v.animate().alpha(1).setStartDelay(Math.min(i,10)*25).setDuration(220).start(); box.addView(v,lp(-1,-2,i==0?0:8)); i++; }
    if(l.isEmpty()) box.addView(tv(t("Nothing here yet.","এখানে এখনও কিছু নেই।"),12,false)); }

  void home(){ LinearLayout c=col(); LinearLayout top=new LinearLayout(this); top.setGravity(16);
    LinearLayout m=new LinearLayout(this); m.setOrientation(1); m.setPadding(0,dp(8),dp(16),dp(8)); int[] w={22,14,18}; for(int x:w){View bar=new View(this);bar.setBackground(glass(2,cTx));m.addView(bar,lp(dp(x),dp(2),3));} m.setOnClickListener(x->openAside());
    top.addView(m); TextView ti=tv("AM Effects",20,true); ti.setTextColor(cAc); ti.setTypeface(Typeface.create("sans-serif-black",Typeface.BOLD_ITALIC)); ti.setLetterSpacing(.06f); top.addView(ti); c.addView(top);
    chipRow=new LinearLayout(this); c.addView(hs(chipRow),lp(-1,-2,12)); c.addView(tools(),lp(-1,-2,10));
    FrameLayout bf=new FrameLayout(this); bf.setBackgroundColor(cCard); bf.setClipToOutline(true);
    bf.setOutlineProvider(new ViewOutlineProvider(){public void getOutline(View v,Outline o){o.setRoundRect(0,0,v.getWidth(),v.getHeight(),dp(18));}});
    VideoView vv=new VideoView(this); bf.addView(vv,new FrameLayout.LayoutParams(-1,-1,Gravity.CENTER));
    vv.setVideoURI(Uri.parse("android.resource://"+getPackageName()+"/"+R.raw.banner));
    vv.setOnPreparedListener(p->{p.setLooping(true);float v=sp.getBoolean("snd",true)?1f:0f;p.setVolume(v,v);int vw=p.getVideoWidth(),vh=p.getVideoHeight();bf.post(()->{if(vw>0&&vh>0){float sc=Math.max((float)bf.getWidth()/vw,(float)bf.getHeight()/vh);vv.setLayoutParams(new FrameLayout.LayoutParams((int)(vw*sc)+2,(int)(vh*sc)+2,Gravity.CENTER));}});vv.start();});
    if(sp.getBoolean("banner",true)) c.addView(bf,lp(-1,dp(190),12));
    JSONArray rc=ja("recent"); if(sp.getBoolean("eod",true)){c.addView(tv(t("Effect of the day","আজকের ইফেক্ট"),13,true),lp(-2,-2,16)); c.addView(row(find(today())),lp(-1,-2,6));} if(sp.getBoolean("rec",true)&&rc.length()>0){c.addView(tv(t("Recently viewed","সম্প্রতি দেখা"),13,true),lp(-2,-2,16)); for(int i=0;i<Math.min(3,rc.length());i++){String[] g=find(rc.optString(i)); if(g!=null)c.addView(row(g),lp(-1,-2,6));}}
    c.addView(tv(t("Recommended for you","আপনার জন্য সাজেশন"),13,true),lp(-2,-2,16));
    listBox=new LinearLayout(this); listBox.setOrientation(1); c.addView(listBox,lp(-1,-2,8)); refresh(); swap(c); }
  void refresh(){
    JSONArray fo=ja("folders"); List<String> ks=new ArrayList<>(),ls=new ArrayList<>(); ks.add("All"); ls.add(t("All","সব"));
    for(int i=0;i<CE.length;i++){ks.add(CE[i]);ls.add(lab(ci(CE[i]),bn?CB[i]:CE[i]));}
    for(int i=0;i<fo.length();i++){JSONObject o=fo.optJSONObject(i);ks.add("f:"+o.optString("id"));ls.add(lab(fidx(o.optString("i")),o.optString("n")));}
    ks.add("+"); ls.add(lab(51,""));
    chipRow(chipRow,ks.toArray(new String[0]),ls.toArray(new String[0]),cat,k->{ if(k.equals("+")){folderDlg(()->refresh());} else {cat=k;refresh();} });
    JSONObject u=jo("usage"),pk=jo("picks"); List<String[]> l=new ArrayList<>();
    for(String[] f:fx){ if(cat.equals("All")||cat.equals(f[1])||(cat.startsWith("f:")&&pk.has(f[0])&&pk.optString(f[0]).equals(cat.substring(2)))) l.add(f); }
    if(sp.getBoolean("az",false)) Collections.sort(l,(a,b2)->a[2].compareToIgnoreCase(b2[2])); else Collections.sort(l,(a,b2)->u.optInt(b2[0])-u.optInt(a[0])); fill(listBox,l); }
  void use(String id){JSONObject u=jo("usage");set(u,id,u.optInt(id)+1);put("usage",u); JSONArray o=ja("recent"),n=new JSONArray(); n.put(id); for(int i=0;i<o.length()&&n.length()<6;i++) if(!o.optString(i).equals(id)) n.put(o.optString(i)); put("recent",n);}

  void detail(String id){ String[] f=find(id); use(id); onBack=()->show(tab); LinearLayout c=col(); c.addView(back(f[2]));
    TextView ch=tv(cn(f[1]),11,true); ch.setBackground(glass(14,cCard)); ch.setPadding(dp(12),dp(5),dp(12),dp(5)); c.addView(ch,lp(-2,-2,12));
    c.addView(sec(t("What it does","এটি কী করে"),bn?f[4]:f[3])); c.addView(sec(t("Where to use","কোথায় ব্যবহার করবেন"),f[5]));
    c.addView(sec(t("Key controls","গুরুত্বপূর্ণ কন্ট্রোল"),f[6])); if(f.length>7) c.addView(btn(lab(41,t("Open official guide","অফিসিয়াল গাইড খুলুন")),()->startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://guide.alightmotion.com/effects/"+f[7])))),lp(-2,-2,10));
    c.addView(tv(t("Your note (auto-saved)","আপনার নোট (অটো সেভ)"),12,true),lp(-2,-2,16));
    EditText e=new EditText(this); e.setTextSize(12); e.setMinLines(3); e.setGravity(Gravity.TOP); e.setBackground(glass(14,cCard)); e.setPadding(dp(14),dp(12),dp(14),dp(12)); e.setText(jo("notes").optString(id)); e.setHint(t("Write your tips…","আপনার টিপস লিখুন…"));
    e.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int b,int d){} public void onTextChanged(CharSequence s,int a,int b,int d){} public void afterTextChanged(Editable s){JSONObject n=jo("notes");set(n,id,s.toString());put("notes",n);}});
    c.addView(e,lp(-1,-2,8)); c.addView(tv(t("Photos","ছবি"),12,true),lp(-2,-2,14)); c.addView(imgStrip(id,()->detail(id)),lp(-1,-2,8)); c.addView(tv(t("Before / After","আগে / পরে"),12,true),lp(-2,-2,16)); c.addView(compare(id,()->detail(id)),lp(-1,-2,4));
    LinearLayout acts=new LinearLayout(this); final TextView[] sv=new TextView[1];
    sv[0]=btn(pickLabel(id),()->saveDlg(id,sv[0])); acts.addView(sv[0],new LinearLayout.LayoutParams(0,-2,1));
    TextView cp=btn(t("Copy name","নাম কপি"),()->{((android.content.ClipboardManager)getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("fx",f[2]));toast(t("Copied","কপি হয়েছে"));});
    LinearLayout.LayoutParams p1=new LinearLayout.LayoutParams(0,-2,1); p1.leftMargin=dp(8); acts.addView(cp,p1);
    TextView sh=btn(t("Share","শেয়ার"),()->{Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,"Alight Motion: "+f[2]+" — "+f[3]);startActivity(Intent.createChooser(i,null));});
    LinearLayout.LayoutParams p2=new LinearLayout.LayoutParams(0,-2,1); p2.leftMargin=dp(8); acts.addView(sh,p2);
    c.addView(acts,lp(-1,-2,12)); final TextView[] lb=new TextView[1]; lb[0]=btn(learnLabel(id),()->{JSONObject l=jo("learned"); if(l.has(id))l.remove(id); else set(l,id,1); put("learned",l); setLab(lb[0],learnLabel(id));}); c.addView(lb[0],lp(-1,-2,8));
    c.addView(tv(t("Related effects","সম্পর্কিত ইফেক্ট"),12,true),lp(-2,-2,18)); LinearLayout rl=new LinearLayout(this); rl.setOrientation(1); int n=0;
    for(String[] g:fx) if(g[1].equals(f[1])&&!g[0].equals(id)&&n++<3){ rl.addView(row(g),lp(-1,-2,8)); } c.addView(rl,lp(-1,-2,4)); swap(c); }
  View sec(String h,String b){LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(dp(14),dp(12),dp(14),dp(12));l.setBackground(glass(16,cCard));TextView a=tv(h,11,true);a.setTextColor(cMute);l.addView(a);l.addView(tv(b,13,false),lp(-2,-2,4));l.setLayoutParams(lp(-1,-2,12));return l;}
  String pickLabel(String id){boolean p=jo("picks").has(id);return lab(p?56:38,p?t("Saved · edit","সেভ করা · পরিবর্তন"):t("Save to My Pick","My Pick-এ সেভ"));}
  void saveDlg(String id,TextView b){ JSONArray fo=ja("folders"); boolean pk=jo("picks").has(id); List<String> n=new ArrayList<>(); n.add(t("No folder","ফোল্ডার ছাড়া"));
    for(int i=0;i<fo.length();i++) n.add(fo.optJSONObject(i).optString("n")); if(pk) n.add(t("Remove from My Pick","My Pick থেকে সরান"));
    new AlertDialog.Builder(this,dlg).setTitle(t("Save to My Pick","My Pick-এ সেভ করুন")).setItems(n.toArray(new String[0]),(d,w)->{ JSONObject p=jo("picks");
      if(pk&&w==n.size()-1) p.remove(id); else set(p,id,w==0?"":fo.optJSONObject(w-1).optString("id")); put("picks",p); setLab(b,pickLabel(id)); }).show(); }

  void search(){ LinearLayout c=col(); c.addView(tv(t("Search","সার্চ"),20,true));
    EditText e=new EditText(this); e.setSingleLine(); e.setTextSize(13); e.setImeOptions(EditorInfo.IME_ACTION_SEARCH); e.setBackground(glass(24,cCard)); e.setPadding(dp(18),dp(12),dp(18),dp(12));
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
      for(int i=0;i<h.length();i++){ String s=h.optString(i); TextView r=tvi(lab(54,s),13,false); r.setPadding(0,dp(10),0,dp(10)); r.setOnClickListener(x->{e.setText(s);e.setSelection(s.length());}); res.addView(r); }
      if(h.length()>0) res.addView(btn(t("Clear history","হিস্টরি মুছুন"),()->{put("hist",new JSONArray());runSearch(res,e);}),lp(-2,-2,8)); return; }
    String[] tk=q.split("\\s+"); final List<String[]> l=new ArrayList<>(); final Map<String,Integer> sc=new HashMap<>();
    for(String[] f:fx){int s=score(f,tk); if(s>0){l.add(f);sc.put(f[0],s);}} Collections.sort(l,(a,b)->sc.get(b[0])-sc.get(a[0]));
    if(l.isEmpty()){ res.addView(tv(t("E.AI found no match. Try words like glow, blur, glitch, transition, shake, text.","E.AI কিছু পায়নি। glow, blur, glitch, transition, shake, text-এর মতো শব্দ দিন।"),12,false)); return; }
    String[] a=l.get(0); String ai=bn?"E.AI: “"+lastQ+"” এর জন্য "+a[2]+" দিয়ে শুরু করুন। "+a[4]+" কন্ট্রোল: "+a[6]+"."+(l.size()>1?" সাথে "+l.get(1)[2]+" ব্যবহার করে দেখুন।":"")
      :"E.AI: For “"+lastQ+"”, start with "+a[2]+". "+a[3]+" Tweak: "+a[6]+"."+(l.size()>1?" Pair it with "+l.get(1)[2]+".":"");
    TextView ac=tv(ai,12,false); ac.setPadding(dp(14),dp(12),dp(14),dp(12)); ac.setBackground(glass(16,cCard)); res.addView(ac,lp(-1,-2,0));
    LinearLayout box=new LinearLayout(this); box.setOrientation(1); res.addView(box,lp(-1,-2,10)); fill(box,l); }

  void picks(){ LinearLayout c=col(); c.addView(tv("My Pick",20,true)); LinearLayout cr=new LinearLayout(this); c.addView(hs(cr),lp(-1,-2,12));
    LinearLayout box=new LinearLayout(this); box.setOrientation(1); c.addView(box,lp(-1,-2,12)); pickList(cr,box); c.addView(btn(t("Export notes","নোট এক্সপোর্ট"),()->exportPicks()),lp(-2,-2,16)); swap(c); }
  void pickList(LinearLayout cr,LinearLayout box){ JSONArray fo=ja("folders"); List<String> ks=new ArrayList<>(),ls=new ArrayList<>(); ks.add("*");ls.add(t("All","সব")); ks.add("");ls.add(t("No folder","ফোল্ডার ছাড়া"));
    for(int i=0;i<fo.length();i++){ks.add(fo.optJSONObject(i).optString("id"));ls.add(lab(fidx(fo.optJSONObject(i).optString("i")),fo.optJSONObject(i).optString("n")));}
    chipRow(cr,ks.toArray(new String[0]),ls.toArray(new String[0]),pf,k->{pf=k;pickList(cr,box);});
    JSONObject p=jo("picks"); List<String[]> l=new ArrayList<>(); for(String[] f:fx) if(p.has(f[0])&&(pf.equals("*")||p.optString(f[0]).equals(pf))) l.add(f); fill(box,l);
    if(l.isEmpty()) box.addView(tv(t("Open any effect and tap ♡ Save to My Pick.","কোনো ইফেক্ট খুলে ♡ সেভ চাপুন।"),11,false),lp(-2,-2,6)); }

  void buildAside(){ aside=new FrameLayout(this); aside.setElevation(dp(40)); aside.setVisibility(View.GONE); scrim=new View(this); scrim.setBackgroundColor(0x55000000); scrim.setOnClickListener(v->closeAside()); aside.addView(scrim,-1,-1);
    panel=new LinearLayout(this); panel.setOrientation(1); panel.setBackgroundColor(cPanel); panel.setPadding(dp(18),dp(24),dp(18),dp(18)); panel.setElevation(dp(16)); aside.addView(panel,new FrameLayout.LayoutParams(dp(290),-1)); root.addView(aside,-1,-1); }
  void openAside(){ fillAside(); aside.setVisibility(View.VISIBLE); scrim.setAlpha(0); scrim.animate().alpha(1).setDuration(200); if(android.os.Build.VERSION.SDK_INT>=31) content.setRenderEffect(RenderEffect.createBlurEffect(24,24,Shader.TileMode.CLAMP)); panel.setTranslationX(-dp(290)); panel.animate().translationX(0).setDuration(250).start(); }
  void closeAside(){ if(android.os.Build.VERSION.SDK_INT>=31) content.setRenderEffect(null); scrim.animate().alpha(0).setDuration(180); panel.animate().translationX(-dp(290)).setDuration(200).withEndAction(()->aside.setVisibility(View.GONE)).start(); }
  ImageView avatar(int s){ ImageView v=new ImageView(this); File f=new File(getFilesDir(),"avatar.png"); GradientDrawable g=new GradientDrawable(); g.setShape(GradientDrawable.OVAL); g.setColor(cCard); v.setBackground(g);
    if(f.exists()) v.setImageBitmap(BitmapFactory.decodeFile(f.getPath())); else {v.setImageResource(R.drawable.ic_user); v.setPadding(dp(s/4),dp(s/4),dp(s/4),dp(s/4));}
    v.setScaleType(ImageView.ScaleType.CENTER_CROP); v.setClipToOutline(true); v.setOutlineProvider(ViewOutlineProvider.BACKGROUND); v.setLayoutParams(new LinearLayout.LayoutParams(dp(s),dp(s))); return v; }
  void fillAside(){ panel.removeAllViews(); LinearLayout h=new LinearLayout(this); h.setGravity(16); h.addView(avatar(52)); LinearLayout tx=new LinearLayout(this); tx.setOrientation(1); tx.setPadding(dp(12),0,0,0);
    tx.addView(tv(sp.getString("name",t("Your name","আপনার নাম")),14,true)); TextView bio=tv(sp.getString("bio",t("Tap to edit profile","প্রোফাইল এডিট করুন")),11,false); bio.setTextColor(cMute); tx.addView(bio); h.addView(tx); h.setOnClickListener(x->profileDlg()); panel.addView(h);
    panel.addView(btn(lab(51,t("New folder","নতুন ফোল্ডার")),()->folderDlg(()->fillAside())),lp(-1,-2,20));
    panel.addView(tv(t("Folders","ফোল্ডার"),12,true),lp(-2,-2,18)); LinearLayout fl=new LinearLayout(this); fl.setOrientation(1); ScrollView sv=new ScrollView(this); sv.addView(fl); panel.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
    JSONArray fo=ja("folders"); if(fo.length()==0) fl.addView(tv(t("No folders yet","এখনও কোনো ফোল্ডার নেই"),11,false),lp(-2,-2,8));
    for(int i=0;i<fo.length();i++){ JSONObject o=fo.optJSONObject(i); TextView r=tvi(lab(fidx(o.optString("i")),o.optString("n")),13,false); r.setPadding(dp(4),dp(12),dp(4),dp(12)); r.setOnClickListener(x->{closeAside();folderView(o.optString("id"));}); fl.addView(r); }
    LinearLayout bt=new LinearLayout(this); bt.setGravity(16); ImageView st=ic(R.drawable.ic_sliders); st.setOnClickListener(x->{closeAside();settings();}); st.setPadding(dp(8),dp(8),dp(8),dp(8)); bt.addView(st,new LinearLayout.LayoutParams(dp(44),dp(44)));
    ImageView us=ic(R.drawable.ic_user); us.setOnClickListener(x->profileDlg()); us.setPadding(dp(8),dp(8),dp(8),dp(8)); bt.addView(us,new LinearLayout.LayoutParams(dp(44),dp(44))); panel.addView(bt,lp(-2,-2,6)); }
  void folderDlg(Runnable done){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(dp(22),dp(20),dp(22),0);
    l.addView(tv(t("New folder","নতুন ফোল্ডার"),18,true)); l.addView(tv(t("Name it and pick an icon","নাম দিন ও আইকন বাছুন"),11,false),lp(-2,-2,2));
    EditText n=new EditText(this); n.setHint(t("Folder name","ফোল্ডারের নাম")); n.setSingleLine(); n.setTextSize(13); n.setBackground(glass(16,cCard)); n.setPadding(dp(16),dp(12),dp(16),dp(12)); l.addView(n,lp(-1,-2,16));
    final int[] sel={0}; android.widget.GridLayout g=new android.widget.GridLayout(this); g.setColumnCount(7); final ImageView[] cells=new ImageView[50];
    for(int i=0;i<50;i++){ final int k=i; ImageView c=fic(i); c.setPadding(dp(9),dp(9),dp(9),dp(9)); c.setBackground(i==0?glass(14,cAc):null); c.setColorFilter(i==0?0xFF06110A:cTx);
      c.setOnClickListener(x->{ cells[sel[0]].setBackground(null); cells[sel[0]].setColorFilter(cTx); sel[0]=k; c.setBackground(glass(14,cAc)); c.setColorFilter(0xFF06110A); }); cells[i]=c; g.addView(c,new ViewGroup.LayoutParams(dp(40),dp(40))); }
    ScrollView sv=new ScrollView(this); sv.addView(g); l.addView(sv,lp(-1,dp(230),14));
    new AlertDialog.Builder(this,dlg).setView(l).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton(t("Create","তৈরি করুন"),(d,w)->{ String nm=n.getText().toString().trim(); if(nm.isEmpty()){toast(t("Enter a name","নাম দিন"));return;}
      JSONArray a=ja("folders"); JSONObject o=new JSONObject(); set(o,"id",""+System.currentTimeMillis()); set(o,"n",nm); set(o,"i",""+sel[0]); a.put(o); put("folders",a); done.run(); }).show(); }
  void folderView(String fid){ JSONObject fo=folder(fid); if(fo==null)return; onBack=()->show(tab); LinearLayout c=col(); c.addView(back(lab(fidx(fo.optString("i")),fo.optString("n"))));
    JSONObject p=jo("picks"); List<String[]> l=new ArrayList<>(); for(String[] f:fx) if(p.has(f[0])&&p.optString(f[0]).equals(fid)) l.add(f); LinearLayout box=new LinearLayout(this); box.setOrientation(1); c.addView(box,lp(-1,-2,14)); fill(box,l);
    c.addView(btn(t("Delete folder","ফোল্ডার মুছুন"),()->new AlertDialog.Builder(this,dlg).setMessage(t("Delete this folder? Effects stay in My Pick.","ফোল্ডার মুছবেন? ইফেক্টগুলো My Pick-এ থাকবে।")).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton(t("Delete","মুছুন"),(d,w)->{
      JSONArray a=ja("folders"),n=new JSONArray(); for(int i=0;i<a.length();i++) if(!a.optJSONObject(i).optString("id").equals(fid)) n.put(a.optJSONObject(i)); put("folders",n);
      JSONObject pp=jo("picks"); Iterator<String> it=pp.keys(); List<String> ch=new ArrayList<>(); while(it.hasNext()){String k=it.next(); if(pp.optString(k).equals(fid)) ch.add(k);} for(String k:ch) set(pp,k,""); put("picks",pp); if(cat.equals("f:"+fid))cat="All"; goBack(); }).show()),lp(-2,-2,18)); c.addView(btn(t("Rename folder","ফোল্ডারের নাম বদল"),()->renameDlg(fid)),lp(-2,-2,10)); swap(c); }
  void profileDlg(){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setGravity(Gravity.CENTER_HORIZONTAL); l.setPadding(dp(22),dp(20),dp(22),0);
    l.addView(tv(t("Edit profile","প্রোফাইল এডিট"),18,true)); ImageView av=avatar(76); l.addView(av,lp(dp(76),dp(76),14)); av.setOnClickListener(x->pickPhoto());
    l.addView(btn(lab(45,t("Change photo","ছবি পরিবর্তন")),()->pickPhoto()),lp(-2,-2,10));
    EditText n=new EditText(this); n.setHint(t("Name","নাম")); n.setText(sp.getString("name","")); n.setSingleLine(); n.setTextSize(13); n.setBackground(glass(16,cCard)); n.setPadding(dp(16),dp(12),dp(16),dp(12)); l.addView(n,lp(-1,-2,14));
    EditText b=new EditText(this); b.setHint(t("Bio","বায়ো")); b.setText(sp.getString("bio","")); b.setTextSize(13); b.setBackground(glass(16,cCard)); b.setPadding(dp(16),dp(12),dp(16),dp(12)); l.addView(b,lp(-1,-2,10));
    new AlertDialog.Builder(this,dlg).setView(l).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton(t("Save","সেভ"),(d,w)->{sp.edit().putString("name",n.getText().toString()).putString("bio",b.getText().toString()).apply(); if(aside.getVisibility()==View.VISIBLE)fillAside();}).show(); }
  void pickPhoto(){Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("image/*");startActivityForResult(i,7);}
  @Override protected void onActivityResult(int rq,int rs,Intent d){ if(rs==RESULT_OK&&d!=null){ if(rq==11){gotImgs(d);return;} if(rq==21){doBackup(d.getData());return;} if(rq==22){doRestore(d.getData());return;} } if(rq==7&&rs==RESULT_OK&&d!=null){ try(InputStream in=getContentResolver().openInputStream(d.getData())){ BitmapFactory.Options o=new BitmapFactory.Options(); o.inSampleSize=2; Bitmap b=BitmapFactory.decodeStream(in,null,o); int m=Math.min(b.getWidth(),b.getHeight());
      b=Bitmap.createScaledBitmap(Bitmap.createBitmap(b,(b.getWidth()-m)/2,(b.getHeight()-m)/2,m,m),256,256,true); try(FileOutputStream f=new FileOutputStream(new File(getFilesDir(),"avatar.png"))){b.compress(Bitmap.CompressFormat.PNG,100,f);} if(aside.getVisibility()==View.VISIBLE)fillAside(); }catch(Exception e){toast("Error");} } }

  void settings(){ onBack=()->show(tab); LinearLayout c=col(); c.addView(back(t("Settings","সেটিংস")));
    hd(c,t("Appearance","অ্যাপিয়ারেন্স")); seg(c,t("Theme","থিম"),new String[]{t("Light green","লাইট গ্রিন"),t("Dark green","ডার্ক গ্রিন")},dark?1:0,k->{sp.edit().putBoolean("dark",k==1).apply();recreate();});
    seg(c,t("Language","ভাষা"),new String[]{"English","বাংলা"},bn?1:0,k->lang(k==1)); sw(c,t("Smooth animations","স্মুথ অ্যানিমেশন"),"anim",true);
    hd(c,t("Home","হোম")); sw(c,t("Show banner video","ব্যানার ভিডিও দেখান"),"banner",true); sw(c,t("Banner video sound","ব্যানার ভিডিও সাউন্ড"),"snd",true);
    sw(c,t("Show Effect of the day","আজকের ইফেক্ট দেখান"),"eod",true); sw(c,t("Show recently viewed","সম্প্রতি দেখা দেখান"),"rec",true); sw(c,t("Sort A–Z by default","ডিফল্টে A–Z সাজান"),"az",false);
    seg(c,t("Open app on","অ্যাপ খুলবে"),new String[]{t("Home","হোম"),t("Search","সার্চ"),"My Pick"},sp.getInt("start",0),k->{sp.edit().putInt("start",k).apply();settings();});
    hd(c,t("Data","ডেটা")); c.addView(btn(lab(55,t("Backup to file","ফাইলে ব্যাকআপ")),()->backup()),lp(-2,-2,10)); c.addView(btn(lab(54,t("Restore from file","ফাইল থেকে রিস্টোর")),()->restore()),lp(-2,-2,10)); c.addView(btn(t("Clear search history","সার্চ হিস্টরি মুছুন"),()->{put("hist",new JSONArray());toast("OK");}),lp(-2,-2,10));
    c.addView(btn(t("Reset ranking","র‍্যাংকিং রিসেট"),()->{put("usage",new JSONObject());put("recent",new JSONArray());toast("OK");}),lp(-2,-2,10));
    c.addView(btn(t("Reset learned progress","শেখার অগ্রগতি রিসেট"),()->ask(t("Reset learned progress?","অগ্রগতি রিসেট করবেন?"),()->put("learned",new JSONObject()))),lp(-2,-2,10));
    c.addView(btn(t("Delete all notes","সব নোট মুছুন"),()->ask(t("Delete every note?","সব নোট মুছবেন?"),()->put("notes",new JSONObject()))),lp(-2,-2,10));
    c.addView(btn(t("Reset everything","সবকিছু রিসেট"),()->ask(t("Erase all app data (folders, picks, notes, settings)?","সব ডেটা মুছবেন (ফোল্ডার, পিক, নোট, সেটিংস)?"),()->{sp.edit().clear().apply();recreate();})),lp(-2,-2,10));
    hd(c,t("About","সম্পর্কে")); TextView ab=tv("AM Effects v2.1.0 · com.am.effects.find\n"+t("Unofficial guide, not affiliated with Alight Motion.","অনানুষ্ঠানিক গাইড; Alight Motion-এর সাথে সম্পর্কিত নয়।"),11,false); ab.setTextColor(cMute); c.addView(ab,lp(-2,-2,8)); swap(c); }
  void hd(LinearLayout c,String s){TextView h=tv(s.toUpperCase(),11,true);h.setTextColor(cAc);h.setLetterSpacing(.1f);c.addView(h,lp(-2,-2,26));}
  void ask(String m,Runnable ok){new AlertDialog.Builder(this,dlg).setMessage(m).setNegativeButton(t("Cancel","বাতিল"),null).setPositiveButton("OK",(d,w)->ok.run()).show();}
  void seg(LinearLayout c,String label,String[] o,int cur,java.util.function.IntConsumer cb){ c.addView(tv(label,12,false),lp(-2,-2,14)); LinearLayout r=new LinearLayout(this);
    for(int i=0;i<o.length;i++){final int k=i; boolean on=i==cur; TextView b=tv(o[i],12,true); b.setGravity(Gravity.CENTER); b.setPadding(dp(8),dp(11),dp(8),dp(11)); b.setTextColor(on?0xFF06110A:cTx); b.setBackground(glass(20,on?cAc:cCard)); b.setOnClickListener(x->cb.accept(k)); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1); p.rightMargin=dp(8); r.addView(b,p);} c.addView(r,lp(-1,-2,8)); }
  void sw(LinearLayout c,String label,String key,boolean def){ Switch s=new Switch(this); s.setText(label); s.setTextSize(13); s.setTextColor(cTx); s.setChecked(sp.getBoolean(key,def)); s.setOnCheckedChangeListener((v,on)->sp.edit().putBoolean(key,on).apply()); c.addView(s,lp(-1,-2,14)); }
  void lang(boolean b){ sp.edit().putBoolean("bn",b).apply(); recreate(); }

  // ---------- extras ----------
  String today(){return fx.get((int)((System.currentTimeMillis()/86400000L)%fx.size()))[0];}
  String learnLabel(String id){return jo("learned").has(id)?lab(52,t("Learned","শেখা হয়েছে")):lab(53,t("Mark as learned","শেখা হয়েছে চিহ্নিত করুন"));}
  void add(LinearLayout r,String s,Runnable a){TextView b=btn(s,a);LinearLayout.LayoutParams p=lp(-2,-2,0);p.rightMargin=dp(8);r.addView(b,p);}
  View tools(){ LinearLayout r=new LinearLayout(this);
    add(r,lab(47,t("Random","র‍্যান্ডম")),()->detail(fx.get(new Random().nextInt(fx.size()))[0]));
    add(r,lab(19,t("Combos","কম্বো")),()->combos()); add(r,lab(6,t("Tips","টিপস")),()->tips());
    add(r,lab(55,sp.getBoolean("az",false)?"A–Z":t("Top used","বেশি ব্যবহৃত")),()->{sp.edit().putBoolean("az",!sp.getBoolean("az",false)).apply();show(0);});
    add(r,lab(48,jo("learned").length()+"/"+fx.size()),()->learned()); add(r,lab(35,t("Stacks","স্ট্যাক")),()->stacks()); add(r,lab(25,t("Quick-find","কুইক-ফাইন্ড")),()->quick()); add(r,lab(8,t("Challenges","চ্যালেঞ্জ")),()->challenges()); return hs(r); }
  View goals(EditText e){ LinearLayout r=new LinearLayout(this); String[][] g={{lab(4,"Neon"),"neon glow"},{lab(15,"Glitch"),"glitch"},{lab(43,"Transition"),"transition"},{lab(42,"Text"),"text"},{lab(44,"Shake"),"shake"},{lab(3,"Colour"),"color"},{lab(35,"Background"),"background"},{lab(24,"Mask"),"mask"}};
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
  void renameDlg(String fid){ EditText n=new EditText(this); n.setSingleLine(); JSONObject fo=folder(fid); n.setText(fo.optString("n")); new AlertDialog.Builder(this,dlg).setTitle(t("Rename folder","ফোল্ডারের নাম বদল")).setView(n).setNegativeButton(t("Cancel","বাতিল"),null)
    .setPositiveButton(t("Save","সেভ"),(d,w)->{ JSONArray a=ja("folders"); for(int i=0;i<a.length();i++) if(a.optJSONObject(i).optString("id").equals(fid)) set(a.optJSONObject(i),"n",n.getText().toString().trim()); put("folders",a); folderView(fid); }).show(); }

  // ---------- theme & icon helpers ----------
  void pal(){ if(dark){cBg=0xFF0A0F0C;cTx=0xFFEAF5EE;cCard=0xFF141C17;cAc=0xFF7BE3A8;cMute=0xFF8FA89A;cLine=0x3378E3A8;cNav=0xF0141C17;cPanel=0xF50C120F;dlg=R.style.DlgDark;}
    else {cBg=cBg;cTx=0xFF12261A;cCard=0xFFF0F8F3;cAc=0xFF5FD08F;cMute=0xFF5F7A69;cLine=0x332E9E5B;cNav=0xF2FFFFFF;cPanel=0xF8FFFFFF;dlg=R.style.Dlg;} }
  String lab(int i,String s){return "\u0001"+i+"\u0001"+s;}
  int fidx(String s){try{return Integer.parseInt(s);}catch(Exception e){return 0;}}
  int ci(String c){switch(c){case "Color":return 3;case "Glow":return 4;case "Blur":return 49;case "Glitch":return 15;case "Transition":return 43;case "Motion":return 44;case "Background":return 35;case "Text":return 42;case "Mask":return 24;case "Distortion":return 22;case "Pattern":return 46;case "Stylize":return 45;default:return 30;}}
  Drawable vic(int i,int px,int color){Drawable d=getDrawable(getResources().getIdentifier("fi_"+i,"drawable",getPackageName())).mutate();d.setTint(color);d.setBounds(0,0,px,px);return d;}
  void icon(TextView v,String l,int color){ if(l.startsWith("\u0001")){int e=l.indexOf('\u0001',1);int i=Integer.parseInt(l.substring(1,e));String tx=l.substring(e+1);v.setText(tx);v.setCompoundDrawables(vic(i,dp(14),color),null,null,null);v.setCompoundDrawablePadding(tx.isEmpty()?0:dp(6));} else v.setText(l); }
  void setLab(TextView v,String l){v.setCompoundDrawables(null,null,null,null);icon(v,l,cTx);}
  TextView tvi(String l,int size,boolean bold){TextView v=tv("",size,bold);icon(v,l,cTx);return v;}
  ImageView fic(int i){return ic(getResources().getIdentifier("fi_"+i,"drawable",getPackageName()));}
  void buildNav(int cur){ android.transition.TransitionManager.beginDelayedTransition(navBar); navBar.removeAllViews(); int[] ics={R.drawable.ic_home,R.drawable.ic_search,R.drawable.ic_heart}; String[] lb={t("Home","হোম"),t("Search","সার্চ"),"My Pick"};
    for(int i=0;i<3;i++){ final int k=i; boolean on=i==cur; LinearLayout b=new LinearLayout(this); b.setGravity(Gravity.CENTER); if(on)b.setBackground(glass(26,cAc)); ImageView v=new ImageView(this); v.setImageResource(ics[i]); v.setColorFilter(on?0xFF06110A:cTx); b.addView(v,new LinearLayout.LayoutParams(dp(22),dp(22)));
      if(on){TextView l=tv(lb[i],12,true);l.setTextColor(0xFF06110A);l.setPadding(dp(8),0,0,0);b.addView(l);} b.setOnClickListener(x->show(k)); navBar.addView(b,new LinearLayout.LayoutParams(0,-1,on?2f:1f)); } }

  // ================= v2 =================
  String pendKey; Runnable pendDone; boolean pendMulti; Set<String> qt=new HashSet<>();
  static final String[][] CH={{"wc,fe","Reveal a logo with a soft circular wipe","লোগো নরম গোলাকার উইপে রিভিল করুন"},{"rgb,gml","Make a beat-synced glitch title","বিটের সাথে মেলানো গ্লিচ টাইটেল বানান"},{"lg,lsh","Build neon text with glow and a long shadow","গ্লো ও লং শ্যাডো দিয়ে নিয়ন টেক্সট বানান"},{"os,sw","Create a natural idle shake for a character","ক্যারেক্টারের জন্য স্বাভাবিক আইডল শেক বানান"},{"pc,mb","Make a page-turn transition between two photos","দুটি ছবির মাঝে পেজ-টার্ন ট্রানজিশন বানান"},{"tp,gf","Type a quote over an animated gradient","অ্যানিমেটেড গ্রেডিয়েন্টের ওপর কোট টাইপ করুন"},{"sh,mb","Shatter a title with impact blur","ইমপ্যাক্ট ব্লারসহ টাইটেল ভেঙে ফেলুন"},{"hue,bc","Recolor one clip in three moods","একটি ক্লিপ তিন মুডে রিকালার করুন"},{"ck,gb","Replace a green screen and blur the new background","গ্রিন স্ক্রিন বদলে নতুন ব্যাকগ্রাউন্ড ব্লার করুন"},{"gr,gf","Make a moving tech grid background","চলমান টেক গ্রিড ব্যাকগ্রাউন্ড বানান"}};
  void round(View v,int r){v.setClipToOutline(true);v.setOutlineProvider(new ViewOutlineProvider(){public void getOutline(View x,Outline o){o.setRoundRect(0,0,x.getWidth(),x.getHeight(),dp(r));}});}
  LinearLayout.LayoutParams rm(){LinearLayout.LayoutParams p=lp(-2,-2,0);p.rightMargin=dp(8);return p;}
  File imgDir(){File d=new File(getFilesDir(),"img");d.mkdirs();return d;}
  JSONArray imgs(String k){JSONArray a=jo("imgs").optJSONArray(k);return a==null?new JSONArray():a;}
  void setImgs(String k,JSONArray a){JSONObject o=jo("imgs");set(o,k,a);put("imgs",o);}
  Bitmap bmp(String n,int max){BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;String p=new File(imgDir(),n).getPath();BitmapFactory.decodeFile(p,o);int s=1;while(o.outWidth/s>max*2||o.outHeight/s>max*2)s*=2;o.inJustDecodeBounds=false;o.inSampleSize=s;return BitmapFactory.decodeFile(p,o);}
  ImageView thumb(String n,int w,int h){ImageView v=new ImageView(this);v.setImageBitmap(bmp(n,Math.max(w,h)));v.setScaleType(ImageView.ScaleType.CENTER_CROP);v.setBackground(glass(18,cCard));round(v,18);v.setAlpha(0f);v.animate().alpha(1f).setDuration(250).start();return v;}
  void pickImgs(String key,boolean multi,Runnable done){pendKey=key;pendDone=done;pendMulti=multi;Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("image/*");if(multi)i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE,true);startActivityForResult(i,11);}
  void gotImgs(Intent d){ List<Uri> us=new ArrayList<>(); if(d.getClipData()!=null){for(int i=0;i<d.getClipData().getItemCount();i++)us.add(d.getClipData().getItemAt(i).getUri());} else if(d.getData()!=null) us.add(d.getData());
    JSONArray a=pendMulti?imgs(pendKey):new JSONArray();
    for(Uri u:us){ try{ BitmapFactory.Options o=new BitmapFactory.Options(); o.inJustDecodeBounds=true; try(InputStream in=getContentResolver().openInputStream(u)){BitmapFactory.decodeStream(in,null,o);}
      int sc=1; while(o.outWidth/sc>2000) sc*=2; o=new BitmapFactory.Options(); o.inSampleSize=sc; Bitmap b; try(InputStream in=getContentResolver().openInputStream(u)){b=BitmapFactory.decodeStream(in,null,o);}
      String n="i"+System.currentTimeMillis()+"_"+a.length()+".jpg"; try(FileOutputStream fo=new FileOutputStream(new File(imgDir(),n))){b.compress(Bitmap.CompressFormat.JPEG,88,fo);} a.put(n); }catch(Exception e){toast("Error"); } }
    setImgs(pendKey,a); if(pendDone!=null) pendDone.run(); }
  View imgStrip(String key,Runnable refresh){ LinearLayout r=new LinearLayout(this); JSONArray a=imgs(key);
    for(int i=0;i<a.length();i++){ final int k=i; ImageView v=thumb(a.optString(i),96,96); v.setOnClickListener(x->viewer(key,k,refresh)); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(dp(96),dp(96)); p.rightMargin=dp(8); r.addView(v,p); }
    ImageView plus=fic(51); plus.setPadding(dp(32),dp(32),dp(32),dp(32)); plus.setBackground(glass(18,cCard)); plus.setOnClickListener(x->pickImgs(key,true,refresh)); r.addView(plus,new LinearLayout.LayoutParams(dp(96),dp(96))); return hs(r); }
  void viewer(String key,int start,Runnable refresh){ if(imgs(key).length()==0)return; Dialog d=new Dialog(this,android.R.style.Theme_Black_NoTitleBar_Fullscreen); final int[] cur={start};
    FrameLayout f=new FrameLayout(this); f.setBackgroundColor(0xFF000000); ImageView iv=new ImageView(this); iv.setScaleType(ImageView.ScaleType.FIT_CENTER); f.addView(iv,-1,-1);
    TextView cnt=tv("",12,true); cnt.setTextColor(0xFFFFFFFF); FrameLayout.LayoutParams cp=new FrameLayout.LayoutParams(-2,-2,Gravity.TOP|Gravity.CENTER_HORIZONTAL); cp.topMargin=dp(36); f.addView(cnt,cp);
    Runnable upd=()->{JSONArray b=imgs(key); iv.setScaleX(1f); iv.setScaleY(1f); iv.setImageBitmap(bmp(b.optString(cur[0]),1600)); cnt.setText((cur[0]+1)+" / "+b.length());};
    ScaleGestureDetector sg=new ScaleGestureDetector(this,new ScaleGestureDetector.SimpleOnScaleGestureListener(){public boolean onScale(ScaleGestureDetector g){float z=Math.max(1f,Math.min(4f,iv.getScaleX()*g.getScaleFactor()));iv.setScaleX(z);iv.setScaleY(z);return true;}});
    GestureDetector gd=new GestureDetector(this,new GestureDetector.SimpleOnGestureListener(){public boolean onFling(MotionEvent e1,MotionEvent e2,float vx,float vy){ if(iv.getScaleX()>1.05f)return false; int n=imgs(key).length(); if(vx<-600&&cur[0]<n-1){cur[0]++;upd.run();return true;} if(vx>600&&cur[0]>0){cur[0]--;upd.run();return true;} return false;} public boolean onDoubleTap(MotionEvent e){iv.setScaleX(1f);iv.setScaleY(1f);return true;}});
    f.setOnTouchListener((v,e)->{sg.onTouchEvent(e);gd.onTouchEvent(e);return true;});
    LinearLayout bt=new LinearLayout(this); TextView del=tv(t("Delete","মুছুন"),13,true); del.setTextColor(0xFFFFFFFF); del.setPadding(dp(24),dp(14),dp(24),dp(14)); TextView cl=tv(t("Close","বন্ধ"),13,true); cl.setTextColor(0xFFFFFFFF); cl.setPadding(dp(24),dp(14),dp(24),dp(14));
    del.setOnClickListener(x->{ JSONArray b=imgs(key),n=new JSONArray(); for(int i=0;i<b.length();i++) if(i!=cur[0]) n.put(b.optString(i)); new File(imgDir(),b.optString(cur[0])).delete(); setImgs(key,n); if(n.length()==0){d.dismiss();return;} cur[0]=Math.min(cur[0],n.length()-1); upd.run(); });
    cl.setOnClickListener(x->d.dismiss()); bt.addView(del); bt.addView(cl); f.addView(bt,new FrameLayout.LayoutParams(-2,-2,Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL));
    d.setContentView(f); d.setOnDismissListener(x->refresh.run()); d.show(); upd.run(); }
  View compare(String id,Runnable refresh){ LinearLayout box=new LinearLayout(this); box.setOrientation(1); String k0="ba:"+id+":0",k1="ba:"+id+":1"; JSONArray b0=imgs(k0),b1=imgs(k1);
    if(b0.length()>0&&b1.length()>0){ FrameLayout f=new FrameLayout(this); round(f,18); ImageView af=new ImageView(this),bf=new ImageView(this); af.setScaleType(ImageView.ScaleType.CENTER_CROP); bf.setScaleType(ImageView.ScaleType.CENTER_CROP); af.setImageBitmap(bmp(b1.optString(0),900)); bf.setImageBitmap(bmp(b0.optString(0),900)); f.addView(af,-1,-1); f.addView(bf,-1,-1);
      View ln=new View(this); ln.setBackgroundColor(cAc); f.addView(ln,new FrameLayout.LayoutParams(dp(3),-1)); TextView l0=tv(t("Before","আগে"),11,true),l1=tv(t("After","পরে"),11,true); l0.setTextColor(0xFFFFFFFF); l1.setTextColor(0xFFFFFFFF); l0.setPadding(dp(10),0,0,dp(8)); l1.setPadding(0,0,dp(10),dp(8));
      f.addView(l0,new FrameLayout.LayoutParams(-2,-2,Gravity.BOTTOM|Gravity.START)); f.addView(l1,new FrameLayout.LayoutParams(-2,-2,Gravity.BOTTOM|Gravity.END));
      f.setOnTouchListener((v,e)->{ v.getParent().requestDisallowInterceptTouchEvent(true); int x=Math.max(0,Math.min((int)e.getX(),v.getWidth())); bf.setClipBounds(new Rect(0,0,x,v.getHeight())); ln.setTranslationX(x-dp(1)); return true; });
      f.post(()->{ int w=f.getWidth(); bf.setClipBounds(new Rect(0,0,w/2,f.getHeight())); ln.setTranslationX(w/2f); }); box.addView(f,lp(-1,dp(220),4)); }
    LinearLayout r=new LinearLayout(this); r.addView(btn(lab(45,t("Set before","আগের ছবি")),()->pickImgs(k0,false,refresh)),rm()); r.addView(btn(lab(45,t("Set after","পরের ছবি")),()->pickImgs(k1,false,refresh)),rm()); box.addView(hs(r),lp(-1,-2,8)); return box; }

  // ---- stacks ----
  void upStack(String id,java.util.function.Consumer<JSONObject> fn){JSONArray a=ja("stacks");for(int i=0;i<a.length();i++){JSONObject o=a.optJSONObject(i);if(o.optString("id").equals(id))fn.accept(o);}put("stacks",a);}
  void stacks(){ onBack=()->show(tab); LinearLayout c=col(); c.addView(back(t("Effect stacks","ইফেক্ট স্ট্যাক")));
    c.addView(tv(t("Chain 2–5 effects into a named recipe with notes and images.","২–৫টি ইফেক্ট সাজিয়ে নোট ও ছবিসহ রেসিপি বানান।"),12,false),lp(-2,-2,6));
    c.addView(btn(lab(51,t("New stack","নতুন স্ট্যাক")),()->{JSONArray a=ja("stacks");JSONObject o=new JSONObject();String id=""+System.currentTimeMillis();set(o,"id",id);set(o,"n",t("My stack","আমার স্ট্যাক"));set(o,"fx",new JSONArray());a.put(o);put("stacks",a);stackEdit(id);}),lp(-2,-2,12));
    JSONArray a=ja("stacks"); for(int i=0;i<a.length();i++){ JSONObject o=a.optJSONObject(i); JSONArray fa=o.optJSONArray("fx"); StringBuilder sb=new StringBuilder(); for(int k=0;k<fa.length();k++){String[] g=find(fa.optString(k)); if(g!=null){if(sb.length()>0)sb.append(" → "); sb.append(g[2]);}}
      View v=sec(o.optString("n"),sb.length()>0?sb.toString():t("Empty","খালি")); String id=o.optString("id"); v.setOnClickListener(x->stackEdit(id)); c.addView(v); }
    swap(c); }
  void stackEdit(String id){ onBack=()->stacks(); JSONObject so=null; JSONArray all=ja("stacks"); for(int i=0;i<all.length();i++) if(all.optJSONObject(i).optString("id").equals(id)) so=all.optJSONObject(i); if(so==null){stacks();return;}
    LinearLayout c=col(); c.addView(back(t("Edit stack","স্ট্যাক এডিট")));
    EditText nm=new EditText(this); nm.setSingleLine(); nm.setTextSize(14); nm.setBackground(glass(16,cCard)); nm.setPadding(dp(16),dp(12),dp(16),dp(12)); nm.setText(so.optString("n"));
    nm.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence q,int a,int b,int d){} public void onTextChanged(CharSequence q,int a,int b,int d){} public void afterTextChanged(Editable q){upStack(id,o->set(o,"n",q.toString()));}}); c.addView(nm,lp(-1,-2,12));
    JSONArray fa=so.optJSONArray("fx"); c.addView(tv(t("Order (top runs first)","ক্রম (উপরেরটি আগে)"),12,true),lp(-2,-2,14));
    for(int i=0;i<fa.length();i++){ final int k=i; String[] g=find(fa.optString(i)); if(g==null)continue; LinearLayout r=new LinearLayout(this); r.setGravity(16); r.setPadding(dp(14),dp(6),dp(8),dp(6)); r.setBackground(glass(16,cCard));
      TextView n=tv((i+1)+". "+g[2],13,true); n.setOnClickListener(x->detail(g[0])); r.addView(n,new LinearLayout.LayoutParams(0,-2,1));
      TextView up=btn("▲",()->mv(id,k,k-1)),dn=btn("▼",()->mv(id,k,k+1)),rmv=btn("✕",()->rmFx(id,k)); r.addView(up,rm()); r.addView(dn,rm()); r.addView(rmv); c.addView(r,lp(-1,-2,8)); }
    if(fa.length()<5) c.addView(btn(lab(51,t("Add effect","ইফেক্ট যোগ")),()->{ String[] names=new String[fx.size()]; for(int i=0;i<names.length;i++)names[i]=fx.get(i)[2];
      new AlertDialog.Builder(this,dlg).setItems(names,(d,w)->{upStack(id,o->o.optJSONArray("fx").put(fx.get(w)[0]));stackEdit(id);}).show(); }),lp(-2,-2,12));
    c.addView(tv(t("Notes","নোট"),12,true),lp(-2,-2,16)); EditText nt=new EditText(this); nt.setTextSize(12); nt.setMinLines(3); nt.setGravity(Gravity.TOP); nt.setBackground(glass(14,cCard)); nt.setPadding(dp(14),dp(12),dp(14),dp(12)); nt.setText(so.optString("note"));
    nt.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence q,int a,int b,int d){} public void onTextChanged(CharSequence q,int a,int b,int d){} public void afterTextChanged(Editable q){upStack(id,o->set(o,"note",q.toString()));}}); c.addView(nt,lp(-1,-2,8));
    c.addView(tv(t("Photos","ছবি"),12,true),lp(-2,-2,14)); c.addView(imgStrip("stack:"+id,()->stackEdit(id)),lp(-1,-2,8));
    c.addView(btn(t("Delete stack","স্ট্যাক মুছুন"),()->ask(t("Delete this stack?","স্ট্যাক মুছবেন?"),()->{JSONArray a=ja("stacks"),n=new JSONArray();for(int i=0;i<a.length();i++)if(!a.optJSONObject(i).optString("id").equals(id))n.put(a.optJSONObject(i));put("stacks",n);stacks();})),lp(-2,-2,18)); swap(c); }
  void mv(String id,int i,int j){ upStack(id,o->{JSONArray a=o.optJSONArray("fx"); if(j<0||j>=a.length())return; try{String x=a.optString(i);a.put(i,a.optString(j));a.put(j,x);}catch(Exception e){}}); stackEdit(id); }
  void rmFx(String id,int i){ upStack(id,o->{JSONArray a=o.optJSONArray("fx"),n=new JSONArray();for(int k=0;k<a.length();k++)if(k!=i)n.put(a.optString(k));set(o,"fx",n);}); stackEdit(id); }

  // ---- quick-find ----
  void quick(){ onBack=()->show(tab); LinearLayout c=col(); c.addView(back(t("Quick-find","কুইক-ফাইন্ড")));
    c.addView(tv(t("Pick a frame from your edit, tag what you want, and E.AI suggests effects.","আপনার এডিটের একটি ফ্রেম বাছুন, কী চান ট্যাগ করুন; E.AI ইফেক্ট সাজেস্ট করবে।"),12,false),lp(-2,-2,6));
    JSONArray im=imgs("qf"); if(im.length()>0) c.addView(thumb(im.optString(0),400,180),lp(-1,dp(180),12));
    c.addView(btn(lab(45,t("Pick frame","ফ্রেম বাছুন")),()->pickImgs("qf",false,()->quick())),lp(-2,-2,10));
    String[] tg={"glow","shake","glitch","blur","transition","text","color","background","mask","distortion","motion","3d"};
    for(int k=0;k<2;k++){ LinearLayout r=new LinearLayout(this); for(int j=k*6;j<k*6+6;j++){ String g=tg[j]; boolean on=qt.contains(g); TextView b=tv(g,11,true); b.setTextColor(on?0xFF06110A:cTx); b.setBackground(glass(18,on?cAc:cCard)); b.setPadding(dp(14),dp(8),dp(14),dp(8)); b.setOnClickListener(x->{if(!qt.remove(g))qt.add(g);quick();}); r.addView(b,rm()); } c.addView(hs(r),lp(-1,-2,10)); }
    if(!qt.isEmpty()){ String[] tk=qt.toArray(new String[0]); final List<String[]> l=new ArrayList<>(); final Map<String,Integer> sc=new HashMap<>(); for(String[] f:fx){int v=score(f,tk); if(v>0){l.add(f);sc.put(f[0],v);}} Collections.sort(l,(a,b)->sc.get(b[0])-sc.get(a[0]));
      if(l.size()>6) l.subList(6,l.size()).clear();
      if(!l.isEmpty()){ String tags=TextUtils.join(", ",tk); String[] a0=l.get(0); String ai=bn?"E.AI: ["+tags+"] এর জন্য "+a0[2]+" দিয়ে শুরু করুন"+(l.size()>1?", তারপর "+l.get(1)[2]:"")+"। কন্ট্রোল: "+a0[6]+"।":"E.AI: For ["+tags+"], start with "+a0[2]+(l.size()>1?", then "+l.get(1)[2]:"")+". Tweak: "+a0[6]+".";
        TextView ac=tv(ai,12,false); ac.setPadding(dp(14),dp(12),dp(14),dp(12)); ac.setBackground(glass(16,cCard)); c.addView(ac,lp(-1,-2,14)); LinearLayout box=new LinearLayout(this); box.setOrientation(1); c.addView(box,lp(-1,-2,10)); fill(box,l); } }
    swap(c); }

  // ---- challenges ----
  void challenges(){ onBack=()->show(tab); LinearLayout c=col(); c.addView(back(t("Challenges","চ্যালেঞ্জ"))); int n=jo("chdone").length();
    String[] bd={"—","Starter","Starter","Explorer","Explorer","Explorer","Pro","Pro","Pro","Pro","Master"};
    c.addView(sec(t("Streak & badge","স্ট্রিক ও ব্যাজ"),sp.getInt("streak",0)+" "+t("day streak","দিনের স্ট্রিক")+"  ·  "+n+"/"+CH.length+" "+t("done","সম্পন্ন")+"  ·  "+bd[Math.min(n,10)]));
    int td=(int)((System.currentTimeMillis()/86400000L)%CH.length); c.addView(tv(t("Today's challenge","আজকের চ্যালেঞ্জ"),13,true),lp(-2,-2,16)); c.addView(chCard(td),lp(-1,-2,8));
    c.addView(tv(t("All challenges","সব চ্যালেঞ্জ"),13,true),lp(-2,-2,18)); for(int i=0;i<CH.length;i++) if(i!=td) c.addView(chCard(i),lp(-1,-2,8)); swap(c); }
  View chCard(int i){ String[] h=CH[i]; boolean ok=jo("chdone").has(""+i); LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(dp(14),dp(12),dp(14),dp(12)); l.setBackground(glass(16,cCard));
    l.addView(tvi(lab(ok?52:8,bn?h[2]:h[1]),13,true)); LinearLayout r=new LinearLayout(this); for(String id:h[0].split(",")){String[] f=find(id); if(f!=null) r.addView(btn(f[2],()->detail(id)),rm());} l.addView(hs(r),lp(-1,-2,8));
    if(ok){ JSONArray a=imgs("ch:"+i); if(a.length()>0) l.addView(thumb(a.optString(0),400,120),lp(-1,dp(120),8)); }
    else l.addView(btn(lab(45,t("Attach screenshot & complete","স্ক্রিনশট দিয়ে সম্পন্ন করুন")),()->pickImgs("ch:"+i,false,()->complete(i))),lp(-2,-2,8)); return l; }
  void complete(int i){ if(imgs("ch:"+i).length()==0) return; JSONObject d=jo("chdone"); set(d,""+i,1); put("chdone",d); JSONObject l=jo("learned"); for(String id:CH[i][0].split(",")) set(l,id,1); put("learned",l);
    int td=(int)(System.currentTimeMillis()/86400000L),last=sp.getInt("lastday",-1); if(last!=td) sp.edit().putInt("streak",last==td-1?sp.getInt("streak",0)+1:1).putInt("lastday",td).apply();
    toast(t("Challenge complete!","চ্যালেঞ্জ সম্পন্ন!")); challenges(); }

  // ---- backup / restore ----
  void backup(){Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.setType("application/zip");i.putExtra(Intent.EXTRA_TITLE,"AMEffects-backup.zip");startActivityForResult(i,21);}
  void restore(){Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("*/*");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,22);}
  void copy(InputStream in,OutputStream out)throws IOException{byte[] b=new byte[8192];int n;while((n=in.read(b))>0)out.write(b,0,n);}
  void doBackup(Uri u){ try(java.util.zip.ZipOutputStream z=new java.util.zip.ZipOutputStream(getContentResolver().openOutputStream(u))){ JSONObject p=new JSONObject(); for(Map.Entry<String,?> e:sp.getAll().entrySet()) set(p,e.getKey(),e.getValue());
      z.putNextEntry(new java.util.zip.ZipEntry("prefs.json")); z.write(p.toString().getBytes("UTF-8")); z.closeEntry();
      File[] fs=imgDir().listFiles(); if(fs!=null) for(File f:fs){ z.putNextEntry(new java.util.zip.ZipEntry("img/"+f.getName())); try(FileInputStream in=new FileInputStream(f)){copy(in,z);} z.closeEntry(); }
      File av=new File(getFilesDir(),"avatar.png"); if(av.exists()){ z.putNextEntry(new java.util.zip.ZipEntry("avatar.png")); try(FileInputStream in=new FileInputStream(av)){copy(in,z);} z.closeEntry(); }
      toast(t("Backup saved","ব্যাকআপ সেভ হয়েছে")); }catch(Exception e){toast("Error");} }
  void doRestore(Uri u){ try(java.util.zip.ZipInputStream z=new java.util.zip.ZipInputStream(getContentResolver().openInputStream(u))){ java.util.zip.ZipEntry e; JSONObject p=null;
      while((e=z.getNextEntry())!=null){ ByteArrayOutputStream b=new ByteArrayOutputStream(); copy(z,b); String n=e.getName();
        if(n.equals("prefs.json")){ p=new JSONObject(b.toString("UTF-8")); }
        else if(n.startsWith("img/")){ try(FileOutputStream fo=new FileOutputStream(new File(imgDir(),new File(n).getName()))){fo.write(b.toByteArray());} }
        else if(n.equals("avatar.png")){ try(FileOutputStream fo=new FileOutputStream(new File(getFilesDir(),"avatar.png"))){fo.write(b.toByteArray());} } }
      if(p!=null){ SharedPreferences.Editor ed=sp.edit().clear(); Iterator<String> it=p.keys(); while(it.hasNext()){ String k=it.next(); Object v=p.get(k); if(v instanceof Boolean) ed.putBoolean(k,(Boolean)v); else if(v instanceof Number) ed.putInt(k,((Number)v).intValue()); else ed.putString(k,v.toString()); } ed.apply(); }
      toast(t("Restored","রিস্টোর হয়েছে")); recreate(); }catch(Exception e){toast("Error");} }
}
