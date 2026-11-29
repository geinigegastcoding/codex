import android.graphics.*;
import android.content.SharedPreferences;
import java.lang.reflect.*;
import java.io.*;
import java.util.*;

public class RenderGame {
  static Bitmap image(String path) throws Exception {
    java.awt.image.BufferedImage source=javax.imageio.ImageIO.read(new File(path));
    int w=source.getWidth(), h=source.getHeight(); int[] pixels=source.getRGB(0,0,w,h,null,0,w);
    return Bitmap.createBitmap(pixels,w,h,Bitmap.Config.ARGB_8888);
  }
  static void set(Object target, String name, Object value) throws Exception {
    Field f=target.getClass().getDeclaredField(name); f.setAccessible(true); f.set(target,value);
  }
  static void call(Object target,String name,Canvas canvas) throws Exception {
    Method m=target.getClass().getDeclaredMethod(name,Canvas.class); m.setAccessible(true); m.invoke(target,canvas);
  }
  static void result(Object target,Canvas canvas,boolean won) throws Exception {
    Method m=target.getClass().getDeclaredMethod("result",Canvas.class,boolean.class);
    m.setAccessible(true); m.invoke(target,canvas,won);
  }
  public static void main(String[] args) throws Exception {
    String studio = System.getProperty("lantern.androidStudio", "C:/Program Files/Android/Android Studio");
    String base = studio.replace('\\','/') + "/plugins/design-tools/resources/layoutlib/data";
    com.android.layoutlib.bridge.Bridge bridge = new com.android.layoutlib.bridge.Bridge();
    boolean ok = bridge.init(new HashMap<>(), new File(base + "/fonts"), base + "/win/lib64",
        base + "/icu/icudt78l.dat", base + "/hyphen-data", new String[0], new HashMap<>(),
        new com.android.ide.common.rendering.api.ILayoutLog() {});
    if(!ok) throw new IllegalStateException("Could not initialize Android Studio layoutlib");
    Field uf = sun.misc.Unsafe.class.getDeclaredField("theUnsafe"); uf.setAccessible(true);
    sun.misc.Unsafe unsafe = (sun.misc.Unsafe) uf.get(null);
    Class<?> activityClass=Class.forName("com.lanternpost.game.MainActivity");
    Class<?> viewClass=Class.forName("com.lanternpost.game.MainActivity$GameView");
    Object activity=unsafe.allocateInstance(activityClass);
    Object view=unsafe.allocateInstance(viewClass);
    set(view,"this$0",activity);
    int lights = args.length > 5 ? Integer.parseInt(args[5]) : 0;
    SharedPreferences prefs=(SharedPreferences)Proxy.newProxyInstance(RenderGame.class.getClassLoader(),
      new Class<?>[]{SharedPreferences.class}, (proxy,method,values)->{
        String n=method.getName();
        if(n.equals("getInt")) return "lights".equals(values[0]) ? lights : values[1];
        if(n.equals("getBoolean")) return values[1];
        if(n.equals("getLong")) return values[1];
        if(n.equals("getString")) return values[1];
        if(n.equals("contains")) return false;
        if(n.equals("getAll")) return Collections.emptyMap();
        return null;
      });
    set(view,"settings",prefs);
    set(view,"p",new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG));
    set(view,"random",new Random(1));
    set(view,"hits",new ArrayList<>());
    set(view,"display",Typeface.createFromFile(args[0]+"/app/src/main/assets/fraunces.ttf"));
    set(view,"body",Typeface.create("sans-serif",0));
    set(view,"bold",Typeface.create("sans-serif-medium",0));
    String village = lights < 6 ? "village-unlit.png" : lights < 20 ? "village.png" : "village-bright.png";
    set(view,"village",image(args[0]+"/app/src/main/assets/"+village));
    set(view,"villageVariant",village);
    set(view,"courier",image(args[0]+"/app/src/main/assets/courier.png"));
    set(view,"courierToken",image(args[0]+"/app/src/main/assets/courier-token.png"));
    set(view,"shadowToken",image(args[0]+"/app/src/main/assets/shadow-token.png"));
    set(view,"treeToken",image(args[0]+"/app/src/main/assets/tree-token.png"));
    set(view,"previousShadowX",new int[2]);
    set(view,"previousShadowY",new int[2]);
    set(view,"notice","");
    set(view,"gameHint","");
    set(view,"scale",1f);
    set(view,"textScale",1f);
    set(view,"viewHeight",Float.parseFloat(args[2]));
    set(view,"moveStarted",-1000L);
    set(view,"ink",Color.rgb(13,31,39));
    set(view,"cream",Color.rgb(255,241,213));
    set(view,"muted",Color.rgb(187,206,197));
    set(view,"amber",Color.rgb(244,190,104));
    set(view,"rose",Color.rgb(242,128,111));
    set(view,"outline",Color.rgb(92,129,130));
    Class<?> screenClass=Class.forName("com.lanternpost.game.MainActivity$Screen");
    @SuppressWarnings({"rawtypes","unchecked"}) Object screen=Enum.valueOf((Class)screenClass,args[1].toUpperCase());
    set(view,"screen",screen);
    Class<?> stateClass=Class.forName("com.lanternpost.game.GameState");
    int route = args.length > 4 ? Integer.parseInt(args[4]) : 3;
    Object state=stateClass.getMethod("newRoute",int.class,long.class).invoke(null,route,12345L);
    if(!args[1].equalsIgnoreCase("home")) set(view,"game",state);
    if(args[1].equalsIgnoreCase("win")) stateClass.getField("collected").setInt(state,3);
    if(args[1].equalsIgnoreCase("lose")) stateClass.getField("hearts").setInt(state,0);
    set(view,"previousX",0); set(view,"previousY",6);
    Bitmap bmp=Bitmap.createBitmap(360,Integer.parseInt(args[2]),Bitmap.Config.ARGB_8888);
    Canvas canvas=new Canvas(bmp);
    call(view,"background",canvas);
    switch(args[1].toLowerCase()) {
      case "home": call(view,"home",canvas); break;
      case "play": call(view,"play",canvas); break;
      case "help": call(view,"help",canvas); break;
      case "journal": call(view,"journal",canvas); break;
      case "settings": call(view,"settings",canvas); break;
      case "pause": call(view,"play",canvas); call(view,"overlay",canvas); call(view,"pause",canvas); break;
      case "win": result(view,canvas,true); break;
      case "lose": result(view,canvas,false); break;
      default: throw new IllegalArgumentException(args[1]);
    }
    try(FileOutputStream out=new FileOutputStream(args[3])) { bmp.compress(Bitmap.CompressFormat.PNG,100,out); }
    System.out.println("Rendered actual GameView drawing methods: "+args[1]);
  }
}
