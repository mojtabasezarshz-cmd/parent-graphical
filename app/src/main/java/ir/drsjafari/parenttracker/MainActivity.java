package ir.drsjafari.parenttracker;

import android.app.*;
import android.os.*;
import android.graphics.pdf.PdfDocument;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.media.SoundPool;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.FileProvider;
import android.view.*;
import android.widget.*;
import android.database.*;
import android.database.sqlite.*;
import java.io.*;
import java.text.*;
import java.util.*;

public class MainActivity extends Activity {
    static final String[] ITEMS = {
        "در خانه چهرهٔ عبوس و گرفته دارم.",
        "وقتی فرزندم در حال صحبت است، تماس چشمی مناسبی با او ندارم.",
        "وقتی فرزندم لجبازی می‌کند یا برخلاف خواسته‌ام عمل می‌کند، تن صدایم بالا می‌رود.",
        "وقتی از دست فرزندم ناراحت یا عصبانی هستم، نمی‌توانم آرام و شمرده صحبت کنم.",
        "وقتی فرزندم صحبت می‌کند، خسته، بی‌حوصله یا کسل هستم.",
        "در ارتباط با فرزندم از کلمات صمیمانه و محترمانه استفاده نمی‌کنم؛ مثل متشکرم و عزیزم.",
        "فرزندم را مورد انتقاد قرار می‌دهم.",
        "برای اینکه فرزندم را مجاب کنم تا کارهایش را انجام دهد، بر سر او منت می‌گذارم.",
        "برای اینکه فرزندم را مجاب کنم تا کارهایش را انجام دهد، گریه می‌کنم.",
        "با کنایه و تمسخر، نارضایتی‌ام را نسبت به رفتار فرزندم نشان می‌دهم.",
        "اگر با فرزندم اختلاف نظر داشته باشم، سعی می‌کنم دربارهٔ آن موضوع صحبت نکنم.",
        "هنگام گفت‌وگو بیشتر من حرف می‌زنم تا فرزندم.",
        "وقتی از فرزندم ناراضی هستم، با زبان تهدید با او صحبت می‌کنم.",
        "در ارتباط با فرزندم از برچسب‌های نامناسب استفاده می‌کنم؛ مثل شلخته یا تنبل.",
        "سعی می‌کنم با استفاده از برچسب‌های مثبت، مانع بعضی از رفتارهای او شوم.",
        "از «بکن/نکن» و «باید/نباید» استفاده می‌کنم.",
        "وقتی همسرم به منزل بازمی‌گردد، از رفتارهای فرزندم شکایت می‌کنم.",
        "وقتی فرزندم دربارهٔ موضوعی صحبت می‌کند که من خوشم نمی‌آید یا پاسخی ندارم، عمدی یا غیرعمدی موضوع صحبت را عوض می‌کنم.",
        "از افراد موفق و توانمند به‌عنوان الگو مثال می‌زنم تا در فرزندم انگیزه ایجاد کنم.",
        "برای اینکه به فرزندم عزت‌نفس بدهم یا تحسینش کنم، به او می‌گویم که از دیگران بهتر، باهوش‌تر یا توانمندتر است.",
        "فرزندم را نصیحت می‌کنم.",
        "در حضور فرزندم با همسرم جرّوبحث می‌کنیم.",
        "وقتی فرزندم اشتباه می‌کند، او را سرزنش می‌کنم؛ مثل «باز هم اشتباه کردی؟ مگه به تو نگفته بودم؟»",
        "وقتی فرزندم رفتار نامناسبی دارد، اشتباهات گذشتهٔ او را دوباره یادآوری می‌کنم.",
        "به فرزندم می‌گویم که اگر وظایفش را انجام ندهد، آیندهٔ خوبی نخواهد داشت.",
        "وقتی از رفتار فرزندم ناراحت هستم، غر می‌زنم و به هر چیزی گیر می‌دهم.",
        "فرزندم از لحاظ کلامی به من بی‌احترامی می‌کند یا با صدای بلند صحبت می‌کند.",
        "وقتی فرزندم صحبت می‌کند، کم‌حرف هستم و مشارکتی در گفت‌وگو ندارم.",
        "دربارهٔ فرزندم یا دوستانش قضاوت می‌کنم.",
        "وقتی فرزندم از نارضایتی‌هایش صحبت می‌کند، سریعاً از خودم دفاع می‌کنم و اشتباهم را توجیه می‌کنم.",
        "پشت سر هم از او سؤال می‌پرسم تا متوجه شوم چرا ناراحت، کم‌حرف یا مضطرب است.",
        "وقتی فرزندم با صدای بلند با من صحبت می‌کند یا به من بی‌احترامی می‌کند، من نیز متقابلاً همان کار را می‌کنم تا متوجه اشتباهش شود.",
        "وقتی از رفتار فرزندم ناراحت هستم، سعی می‌کنم با قهر کردن، کناره‌گیری و کم‌حرف زدن ناراحتی‌ام را نشان دهم.",
        "وقتی فرزندم سؤالی می‌پرسد، صریح و شفاف پاسخ نمی‌دهم.",
        "وقتی از رفتار فرزندم عصبانی می‌شوم، به او توهین می‌کنم و از کلمات نامناسب (فحش و ناسزا) استفاده می‌کنم.",
        "در حضور فرزندم دربارهٔ همسرم یا خانوادهٔ همسرم بدگویی می‌کنم.",
        "به‌محض اینکه فرزندم مشکل را مطرح می‌کند، به او راه‌حل ارائه می‌کنم.",
        "وقتی فرزندم صحبت می‌کند، حواسم پرت می‌شود و نمی‌توانم با دقت به تک‌تک کلماتش گوش کنم.",
        "بدون اجازهٔ فرزندم وارد اتاقش می‌شوم.",
        "وسایل شخصی فرزندم را پنهانی بررسی می‌کنم.",
        "به فرزندم حق انتخاب نمی‌دهم؛ در نوع لباس، افرادی که برای دوستی انتخاب می‌کند یا فعالیت‌های تفریحی موردعلاقه‌اش.",
        "ممکن است بر سر هر موضوعی ناگهان عصبانی یا ناراحت شوم؛ زود عصبانی می‌شوم.",
        "در برابر خواسته‌های نابجای فرزندم تسلیم می‌شوم.",
        "حال و حوصله‌ام نوسان دارد؛ گاهی خوبم و گاهی بدم و با ثبات نیستم.",
        "از فرزندم به‌خاطر رفتار نامناسبش قول می‌گیرم.",
        "به قول‌هایی که به فرزندم می‌دهم عمل نمی‌کنم.",
        "به فرزندم باج می‌دهم تا کارهایش را انجام دهد.",
        "بعضی از رفتارهای فرزندم را از پدرش (والد دیگر) پنهان می‌کنم.",
        "دیگران به من می‌گویند که انتظاراتم از فرزندم زیاد است.",
        "فعالیت‌های فرزندم را جهت‌دهی می‌کنم؛ می‌گویم اول این کار را بکن، بعد آن کار را و ...",
        "به‌صورت غیرمستقیم انتظارات یا نارضایتی‌ام را به فرزندم می‌گویم."
    };
    static final String[] THEMES = {"صمیمی و خانوادگی", "مدرن و مینیمال", "آرام و شبانه", "شاد و کودکانه", "طبیعی و کلاسیک"};
    static final int[][] PALETTES = {{0xfff8eee9,0xffa65e55,0xfff1d8ce,0xff493d3a},{0xffeef6f8,0xff287f91,0xffd5e9ed,0xff243b40},{0xff182638,0xff7ca6d4,0xff263b54,0xfff1f5fb},{0xfffff8df,0xff57945f,0xffffe8a4,0xff344a35},{0xfff4f0e5,0xff69784c,0xffe4ddc8,0xff403f32}};
    DB db; LinearLayout root; int theme=1; int[] order=new int[51]; boolean reorder=false; ToneGenerator tone; SoundPool soundPool; int tapSoundId=0; boolean tapSoundReady=false;

    @Override public void onCreate(Bundle b){super.onCreate(b); db=new DB(this); theme=getPreferences(0).getInt("theme",1); for(int i=0;i<51;i++)order[i]=i; loadOrder(); try{tone=new ToneGenerator(AudioManager.STREAM_SYSTEM,25);}catch(Exception ignored){} try{soundPool=new SoundPool.Builder().setMaxStreams(4).build();soundPool.setOnLoadCompleteListener((pool,id,status)->{if(status==0)tapSoundReady=true;});tapSoundId=soundPool.load(this,R.raw.tap_soft,1);}catch(Exception ignored){} applySystemTheme(); home();}
    @Override protected void onDestroy(){if(soundPool!=null){soundPool.release();soundPool=null;}if(tone!=null){tone.release();tone=null;}super.onDestroy();}
    void playClick(){try{if(soundPool!=null&&tapSoundReady&&tapSoundId!=0)soundPool.play(tapSoundId,0.32f,0.32f,1,0,1f);else if(tone!=null)tone.startTone(ToneGenerator.TONE_PROP_BEEP,55);}catch(Exception ignored){}}
    int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
    int themeArt(){switch(theme){case 0:return R.drawable.theme_family;case 1:return R.drawable.theme_modern;case 2:return R.drawable.theme_night;case 3:return R.drawable.theme_playful;default:return R.drawable.theme_nature;}}
    int themeArt(int i){switch(i){case 0:return R.drawable.theme_family;case 1:return R.drawable.theme_modern;case 2:return R.drawable.theme_night;case 3:return R.drawable.theme_playful;default:return R.drawable.theme_nature;}}
    void applySystemTheme(){try{getWindow().setStatusBarColor(bg());getWindow().setNavigationBarColor(bg());if(android.os.Build.VERSION.SDK_INT>=23){int flags=theme==2?0:View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;getWindow().getDecorView().setSystemUiVisibility(flags);}if(android.os.Build.VERSION.SDK_INT>=26){int flags=theme==2?0:View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility()|flags);}}catch(Exception ignored){}}
    void addBanner(LinearLayout p,int res,int height){FrameLayout frame=new FrameLayout(this);frame.setBackground(shape(card(),dp(24)));frame.setClipToOutline(true);ImageView image=new ImageView(this);image.setImageResource(res);image.setScaleType(ImageView.ScaleType.CENTER_CROP);image.setContentDescription("تصویر گرافیکی تم انتخاب‌شده");frame.addView(image,new FrameLayout.LayoutParams(-1,-1));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(height));lp.setMargins(0,dp(8),0,dp(14));p.addView(frame,lp);}
    void addThemePreview(LinearLayout p,int index){LinearLayout item=new LinearLayout(this);item.setOrientation(1);item.setPadding(dp(9),dp(9),dp(9),dp(9));item.setBackground(shape(PALETTES[index][2],dp(22)));item.setElevation(dp(3));ImageView image=new ImageView(this);image.setImageResource(themeArt(index));image.setScaleType(ImageView.ScaleType.CENTER_CROP);image.setContentDescription("پیش‌نمایش تم "+THEMES[index]);image.setBackground(shape(bg(),dp(16)));image.setClipToOutline(true);item.addView(image,new LinearLayout.LayoutParams(-1,dp(104)));TextView label=txt(THEMES[index]+(theme==index?"   ✓":""),16,true);label.setTextColor(index==2?0xfff4f6ff:PALETTES[index][3]);label.setGravity(Gravity.CENTER);item.addView(label,new LinearLayout.LayoutParams(-1,dp(52)));item.setOnClickListener(v->{playClick();theme=index;getPreferences(0).edit().putInt("theme",theme).apply();applySystemTheme();settings();});LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,dp(6),0,dp(10));p.addView(item,lp);}
    int bg(){return PALETTES[theme][0];} int accent(){return PALETTES[theme][1];} int card(){return PALETTES[theme][2];} int ink(){return PALETTES[theme][3];}
    GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
    TextView txt(String s,int size,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(ink());t.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);t.setTextDirection(View.TEXT_DIRECTION_RTL);t.setTypeface(android.graphics.Typeface.create("sans-serif",bold?1:0));t.setPadding(16,12,16,12);return t;}
    Button btn(String s,Runnable r){Button b=new Button(this);b.setText(s);b.setTextSize(15);b.setTextColor(ink());b.setAllCaps(false);GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,new int[]{card(),bg()});g.setCornerRadius(dp(22));g.setStroke(dp(1),accent()&0x55ffffff);b.setBackground(g);b.setPadding(dp(12),dp(10),dp(12),dp(10));b.setElevation(dp(3));b.setOnClickListener(v->{playClick();r.run();});return b;}
    void base(String title){root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(18),dp(12),dp(18),dp(18));GradientDrawable backdrop=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{bg(),card()});root.setBackground(backdrop);ScrollView sc=new ScrollView(this);sc.setFillViewport(false);LinearLayout page=new LinearLayout(this);page.setOrientation(1);page.setPadding(0,0,0,dp(22));TextView h=txt(title,23,true);h.setGravity(Gravity.CENTER);h.setPadding(dp(12),dp(12),dp(12),dp(14));page.addView(h);sc.addView(page);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);root.setTag(page);}
    LinearLayout page(){return (LinearLayout)root.getTag();}
    void home(){base("همراه والدگری");LinearLayout p=page();addBanner(p,themeArt(),176);TextView welcome=txt("با آگاهی بیشتر، ارتباطی آرام‌تر بسازیم",18,true);welcome.setGravity(Gravity.CENTER);welcome.setBackground(shape(card(),dp(18)));p.addView(welcome);TextView credit=txt("طراحی توسط دکتر سیدمجتبی جعفری",13,false);credit.setGravity(Gravity.CENTER);p.addView(credit);p.addView(space());p.addView(btn("✦   وارد کردن موارد",()->itemsPage()));p.addView(space());p.addView(btn("▥   گرفتن خروجی و گزارش‌ها",()->reportPage()));p.addView(space());p.addView(btn("♡   درخواست مشاوره با متخصص روان‌شناسی",()->new AlertDialog.Builder(this).setTitle("درخواست مشاوره").setMessage("لطفاً با این شماره تماس بگیرید:\n09354375877").setPositiveButton("باشه",null).show()));p.addView(space());p.addView(btn("⚙   تنظیمات و انتخاب تم",()->settings()));}
    View space(){View v=new View(this);v.setLayoutParams(new LinearLayout.LayoutParams(1,12));return v;}
    void showIntro(){if(getPreferences(0).getBoolean("hide_intro",false))return; LinearLayout box=new LinearLayout(this);box.setOrientation(1);TextView a=txt("والدین گرامی، تمامی موارد زیر جزء نبایدهای رفتاری هستند. تلاش کنید تا جای ممکن اتفاق نیفتند. به‌هرحال اگر اتفاق افتاد، به‌ازای هر مرتبه یک تیک در خانهٔ جلوی آن بزنید. اگر در یک روز سه بار هم اتفاق افتاد، ۳ علامت بزنید.",16,false);box.addView(a);TextView b=txt("هیچ انسانی بی‌عیب و خطا نیست؛ پس بدون نگرانی از قضاوت شدن به موارد زیر پاسخ دهید.",19,true);box.addView(b);CheckBox c=new CheckBox(this);c.setText("دیگر نمایش نده");box.addView(c);new AlertDialog.Builder(this).setTitle("راهنمای ثبت رفتارها").setView(box).setPositiveButton("متوجه شدم",(d,w)->{if(c.isChecked())getPreferences(0).edit().putBoolean("hide_intro",true).apply();}).show();}
    void itemsPage(){base("ثبت رفتارها");showIntro();LinearLayout p=page();addBanner(p,themeArt(),112);TextView total=txt("تعداد کل ثبت‌های امروز:  "+db.todayTotal(),16,true);total.setBackground(shape(card(),dp(18)));total.setElevation(dp(2));p.addView(total);p.addView(btn(reorder?"پایان جابه‌جایی":"✎ جابه‌جایی ترتیب موارد",()->{reorder=!reorder;itemsPage();}));for(int pos=0;pos<51;pos++){final int position=pos;final int ix=order[pos];LinearLayout row=new LinearLayout(this);row.setOrientation(0);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(4,4,4,4);row.setBackground(shape(card(),dp(16)));row.setElevation(dp(1));TextView q=txt("؟",18,true);q.setGravity(Gravity.CENTER);q.setBackground(shape(bg(),30));q.setOnClickListener(v->{playClick();explain(ix);});row.addView(q,new LinearLayout.LayoutParams(44,48));TextView label=txt((ix+1)+". "+ITEMS[ix],14,true);label.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);row.addView(label,new LinearLayout.LayoutParams(0,-2,1));if(reorder){LinearLayout moves=new LinearLayout(this);moves.setOrientation(1);Button up=small("↑");Button down=small("↓");up.setOnClickListener(v->{playClick();move(position,-1);});down.setOnClickListener(v->{playClick();move(position,1);});moves.addView(up);moves.addView(down);row.addView(moves);}else{TextView count=txt("+",22,true);count.setGravity(Gravity.CENTER);count.setOnClickListener(v->{playClick();record(ix);});row.addView(count,new LinearLayout.LayoutParams(dp(48),dp(48)));row.setOnClickListener(v->{playClick();record(ix);});}LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,dp(7),0,dp(7));p.addView(row,lp);}p.addView(space());p.addView(btn("بازگشت به صفحهٔ اصلی",()->home()));}
    Button small(String s){Button b=new Button(this);b.setText(s);b.setTextSize(12);b.setMinHeight(dp(30));b.setMinimumHeight(dp(30));b.setPadding(0,0,0,0);b.setOnClickListener(v->playClick());return b;}
    void move(int pos,int delta){int n=pos+delta;if(n<0||n>=51)return;int t=order[pos];order[pos]=order[n];order[n]=t;saveOrder();itemsPage();}
    void saveOrder(){StringBuilder s=new StringBuilder();for(int i:order)s.append(i).append(',');getPreferences(0).edit().putString("order",s.toString()).apply();}
    void loadOrder(){String s=getPreferences(0).getString("order","");if(!s.isEmpty()){try{String[] a=s.split(",");if(a.length==51)for(int i=0;i<51;i++)order[i]=Integer.parseInt(a[i]);}catch(Exception ignored){}}}
    void explain(int i){String[] notes={"حالت چهرهٔ والد بخشی از پیام غیرکلامی رابطه است. تداوم چهرهٔ گرفته ممکن است برای کودک نشانهٔ نارضایتی یا فاصله تلقی شود؛ خستگی و شرایط روزمره را هم در نظر بگیرید."};String note="این رفتار را در بافت رابطه، شدت و میزان تکرارش بررسی کنید. تکرار آن ممکن است بر احساس امنیت، اعتماد و کیفیت گفت‌وگوی والد و فرزند اثر بگذارد. هدف این فهرست سرزنش والد نیست؛ بلکه کمک به مشاهدهٔ الگوها و انتخاب واکنش آگاهانه‌تر است.";if(i==18)note="الگوهای الهام‌بخش می‌توانند انگیزه ایجاد کنند؛ اما مقایسهٔ مداوم کودک با دیگران یا انتظار شبیه شدن به آن‌ها ممکن است احساس ناکافی بودن ایجاد کند. بهتر است بر پیشرفت و توانایی‌های خود کودک تمرکز شود.";if(i==26)note="بی‌احترامی یا بلند صحبت کردن کودک را نباید خودبه‌خود تقصیر والد دانست. مهم است ضمن حفظ مرز محترمانه، علت و موقعیت این رفتار نیز بررسی شود.";if(i==46)note="تشویق و پاداش هدفمند با باج دادن تفاوت دارد. پاداش روشن و از پیش تعیین‌شده می‌تواند بخشی از تربیت باشد؛ اما امتیاز دادنِ فوری برای متوقف کردن هر رفتار دشوار ممکن است به الگویی فرساینده تبدیل شود.";new AlertDialog.Builder(this).setTitle("توضیح روان‌شناختی مورد "+(i+1)).setMessage(note).setPositiveButton("متوجه شدم",null).show();}
    void record(int ix){LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(dp(18),dp(12),dp(18),dp(8));TextView hint=txt("تعداد دفعاتی که این رفتار اتفاق افتاده است",14,false);hint.setGravity(Gravity.CENTER);box.addView(hint);LinearLayout controls=new LinearLayout(this);controls.setGravity(Gravity.CENTER);controls.setOrientation(0);Button minus=new Button(this);minus.setText("−");minus.setTextSize(25);minus.setTextColor(ink());minus.setBackground(shape(card(),dp(16)));EditText e=new EditText(this);e.setInputType(2);e.setSingleLine(true);e.setText("1");e.setSelectAllOnFocus(true);e.setTextSize(24);e.setGravity(Gravity.CENTER);e.setTextColor(ink());e.setBackground(shape(bg(),dp(14)));LinearLayout.LayoutParams ep=new LinearLayout.LayoutParams(0,dp(58),1);ep.setMargins(dp(12),0,dp(12),0);Button plus=new Button(this);plus.setText("+");plus.setTextSize(25);plus.setTextColor(ink());plus.setBackground(shape(card(),dp(16)));controls.addView(minus,new LinearLayout.LayoutParams(dp(58),dp(58)));controls.addView(e,ep);controls.addView(plus,new LinearLayout.LayoutParams(dp(58),dp(58)));box.addView(controls);minus.setOnClickListener(v->{playClick();try{int n=Integer.parseInt(e.getText().toString());e.setText(String.valueOf(Math.max(1,n-1)));}catch(Exception ex){e.setText("1");}});plus.setOnClickListener(v->{playClick();try{int n=Integer.parseInt(e.getText().toString());e.setText(String.valueOf(Math.min(10000,n+1)));}catch(Exception ex){e.setText("1");}});AlertDialog dialog=new AlertDialog.Builder(this).setTitle("ثبت تعداد دفعات\n"+ITEMS[ix]).setView(box).setPositiveButton("ثبت",null).setNegativeButton("انصراف",null).create();dialog.setOnShowListener(v->dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(w->{try{int n=Integer.parseInt(e.getText().toString().trim());if(n>0&&n<=10000){db.add(ix,n,System.currentTimeMillis());playClick();dialog.dismiss();itemsPage();}else toast("عدد باید بین ۱ تا ۱۰۰۰۰ باشد.");}catch(Exception ex){toast("لطفاً یک عدد معتبر وارد کنید.");}}));dialog.show();}
    void settings(){base("تنظیمات");LinearLayout p=page();TextView intro=txt("پنج فضای گرافیکی مستقل برای سلیقه‌های متفاوت",15,true);intro.setGravity(Gravity.CENTER);p.addView(intro);for(int i=0;i<5;i++)addThemePreview(p,i);p.addView(space());p.addView(btn("نمایش دوبارهٔ راهنمای ثبت",()->{getPreferences(0).edit().putBoolean("hide_intro",false).apply();new AlertDialog.Builder(this).setMessage("راهنما در ورود بعدی به بخش ثبت موارد نمایش داده می‌شود.").setPositiveButton("باشه",null).show();}));p.addView(btn("بازگشت",()->home()));}
    void reportPage(){base("گزارش‌گیری");LinearLayout p=page();final Calendar from=Calendar.getInstance(),to=Calendar.getInstance();TextView f=txt("از تاریخ: "+fmt(from.getTimeInMillis()),16,true),t=txt("تا تاریخ: "+fmt(to.getTimeInMillis()),16,true);p.addView(btn("انتخاب تاریخ شروع",()->pick(from,f,"از تاریخ: ")));p.addView(f);p.addView(btn("انتخاب تاریخ پایان",()->pick(to,t,"تا تاریخ: ")));p.addView(t);p.addView(space());p.addView(btn("ساخت گزارش PDF",()->makeReport(from.getTimeInMillis(),to.getTimeInMillis(),false)));p.addView(space());p.addView(btn("ساخت گزارش JPG",()->makeReport(from.getTimeInMillis(),to.getTimeInMillis(),true)));p.addView(btn("بازگشت",()->home()));}
    void pick(Calendar c,TextView v,String prefix){new DatePickerDialog(this,(view,y,m,d)->{c.set(y,m,d,0,0,0);c.set(Calendar.MILLISECOND,0);v.setText(prefix+fmt(c.getTimeInMillis()));},c.get(Calendar.YEAR),c.get(Calendar.MONTH),c.get(Calendar.DAY_OF_MONTH)).show();}
    String fmt(long ms){return new SimpleDateFormat("yyyy/MM/dd",Locale.getDefault()).format(new Date(ms));}
    void makeReport(long a,long b,boolean jpg){Calendar start=Calendar.getInstance();start.setTimeInMillis(a);start.set(Calendar.HOUR_OF_DAY,0);start.set(Calendar.MINUTE,0);start.set(Calendar.SECOND,0);start.set(Calendar.MILLISECOND,0);a=start.getTimeInMillis();Calendar end=Calendar.getInstance();end.setTimeInMillis(b);end.set(Calendar.HOUR_OF_DAY,23);end.set(Calendar.MINUTE,59);end.set(Calendar.SECOND,59);ArrayList<DB.Entry> rows=db.report(a,end.getTimeInMillis());HashMap<Integer,Integer> sums=new HashMap<>();for(DB.Entry e:rows)sums.put(e.item,sums.getOrDefault(e.item,0)+e.count);ArrayList<DB.Entry> filtered=new ArrayList<>();for(DB.Entry e:rows)if(sums.getOrDefault(e.item,0)>1)filtered.add(e);if(filtered.isEmpty()){toast("در این بازه موردی با مجموع بیشتر از یک بار ثبت نشده است.");return;}try{LinearLayout report=new LinearLayout(this);report.setOrientation(1);report.setPadding(32,28,32,28);report.setBackgroundColor(0xffffffff);TextView title=txt("گزارش ثبت رفتارها",22,true);report.addView(title);report.addView(txt("بازه: "+fmt(a)+" تا "+fmt(end.getTimeInMillis()),14,false));report.addView(txt("جمع‌بندی موارد (فقط مجموع بیشتر از ۱)",17,true));for(int i=0;i<51;i++)if(sums.getOrDefault(i,0)>1)report.addView(txt((i+1)+". "+ITEMS[i]+" — مجموع: "+sums.get(i),14,false));report.addView(txt("ریز ثبت‌ها به ترتیب زمان",17,true));for(DB.Entry e:filtered)report.addView(txt(new SimpleDateFormat("yyyy/MM/dd  HH:mm",Locale.getDefault()).format(new Date(e.time))+"  |  مورد "+(e.item+1)+" | "+e.count+" بار",13,false));int width=1000;report.measure(View.MeasureSpec.makeMeasureSpec(width,View.MeasureSpec.EXACTLY),View.MeasureSpec.makeMeasureSpec(0,View.MeasureSpec.UNSPECIFIED));report.layout(0,0,width,report.getMeasuredHeight());Bitmap bmp=Bitmap.createBitmap(width,report.getMeasuredHeight(),Bitmap.Config.ARGB_8888);Canvas canvas=new Canvas(bmp);report.draw(canvas);File dir=new File(getExternalFilesDir(null),"reports");dir.mkdirs();String name="report_"+System.currentTimeMillis();File out=new File(dir,name+(jpg?".jpg":".pdf"));if(jpg){FileOutputStream os=new FileOutputStream(out);bmp.compress(Bitmap.CompressFormat.JPEG,94,os);os.close();}else{PdfDocument pdf=new PdfDocument();int pageH=1400;int pages=(int)Math.ceil(bmp.getHeight()/(double)pageH);for(int i=0;i<pages;i++){PdfDocument.PageInfo info=new PdfDocument.PageInfo.Builder(width,pageH,i+1).create();PdfDocument.Page pg=pdf.startPage(info);pg.getCanvas().drawBitmap(bmp,0,-i*pageH,null);pdf.finishPage(pg);}FileOutputStream os=new FileOutputStream(out);pdf.writeTo(os);os.close();pdf.close();}bmp.recycle();offerFileActions(out,jpg?"image/jpeg":"application/pdf");}catch(Exception e){toast("ساخت گزارش با خطا روبه‌رو شد: "+e.getMessage());}}
    void offerFileActions(File f,String mime){new AlertDialog.Builder(this).setTitle("گزارش آماده شد").setMessage("گزارش ساخته شد. چه کاری انجام می‌دهید؟").setPositiveButton("ذخیره در گوشی",(d,w)->saveDocument(f,mime)).setNegativeButton("ارسال در پیام‌رسان‌ها",(d,w)->share(f,mime)).setNeutralButton("بعداً",null).show();}
    void saveDocument(File source,String mime){Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType(mime);i.putExtra(Intent.EXTRA_TITLE,source.getName());try{startActivityForResult(i,741);}catch(Exception e){toast("امکان باز کردن محل ذخیره وجود ندارد.");}pendingFile=source;}
    File pendingFile;
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){super.onActivityResult(requestCode,resultCode,data);if(requestCode==741&&resultCode==RESULT_OK&&data!=null&&pendingFile!=null){try{java.io.InputStream in=new FileInputStream(pendingFile);java.io.OutputStream out=getContentResolver().openOutputStream(data.getData());byte[] buf=new byte[8192];int n;while((n=in.read(buf))>0)out.write(buf,0,n);in.close();out.close();toast("گزارش ذخیره شد.");}catch(Exception e){toast("ذخیرهٔ فایل انجام نشد.");}pendingFile=null;}}
    void share(File f,String mime){Uri uri=FileProvider.getUriForFile(this,getPackageName()+".provider",f);Intent send=new Intent(Intent.ACTION_SEND);send.setType(mime);send.putExtra(Intent.EXTRA_STREAM,uri);send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);startActivity(Intent.createChooser(send,"ارسال گزارش"));}
    void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}

    static class DB extends SQLiteOpenHelper {
        DB(Context c){super(c,"parent_behavior.db",null,1);}
        public void onCreate(SQLiteDatabase d){d.execSQL("CREATE TABLE logs(id INTEGER PRIMARY KEY AUTOINCREMENT,item INTEGER NOT NULL,count INTEGER NOT NULL,ts INTEGER NOT NULL)");}
        public void onUpgrade(SQLiteDatabase d,int o,int n){}
        void add(int i,int c,long t){getWritableDatabase().execSQL("INSERT INTO logs(item,count,ts) VALUES(?,?,?)",new Object[]{i,c,t});}
        int todayTotal(){Calendar c=Calendar.getInstance();c.set(Calendar.HOUR_OF_DAY,0);c.set(Calendar.MINUTE,0);c.set(Calendar.SECOND,0);c.set(Calendar.MILLISECOND,0);Cursor x=getReadableDatabase().rawQuery("SELECT COALESCE(SUM(count),0) FROM logs WHERE ts>=?",new String[]{String.valueOf(c.getTimeInMillis())});int n=0;if(x.moveToFirst())n=x.getInt(0);x.close();return n;}
        ArrayList<Entry> report(long a,long b){ArrayList<Entry> r=new ArrayList<>();Cursor c=getReadableDatabase().rawQuery("SELECT item,count,ts FROM logs WHERE ts>=? AND ts<=? ORDER BY ts ASC,id ASC",new String[]{String.valueOf(a),String.valueOf(b)});while(c.moveToNext())r.add(new Entry(c.getInt(0),c.getInt(1),c.getLong(2)));c.close();return r;}
        static class Entry{int item,count;long time;Entry(int i,int c,long t){item=i;count=c;time=t;}}
    }
}
